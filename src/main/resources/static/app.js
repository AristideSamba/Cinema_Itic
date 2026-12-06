document.addEventListener("DOMContentLoaded", function () {
    const page = document.body.dataset.page;
    const dateEl = document.getElementById("date-jour");

    if (dateEl) {
        const aujourdHui = new Date().toLocaleDateString("fr-FR");
        dateEl.textContent = "Aujourd'hui : " + aujourdHui;
    }

    if (page === "film") {
        chargerFilms();
        configurerFormulaireFilm();
        configurerRechercheFilm();
    }

    if (page === "salle") {
        chargerSalles();
        configurerFormulaireSalle();
    }

    if (page === "seance") {
        chargerOptionsSeance();
        chargerSeances();
        configurerFormulaireSeance();
    }
});

function montrerMessage(texte, type) {
    const msg = document.getElementById("message");
    if (!msg) {
        return;
    }
    msg.textContent = texte;
    msg.className = type || "";
}

function chargerFilms() {
    fetch("/api/films")
        .then(function (reponse) {
            if (!reponse.ok) {
                throw new Error("Erreur chargement films");
            }
            return reponse.json();
        })
        .then(function (films) {
            afficherFilms(films);
        })
        .catch(function (erreur) {
            console.error(erreur);
            montrerMessage("Impossible de charger les films.", "erreur");
        });
}

function chargerRealisateurDansCellule(filmId, cellule) {
    fetch("/api/castings?filmId=" + filmId)
        .then(function (res) {
            if (!res.ok) {
                throw new Error("Erreur chargement casting");
            }
            return res.json();
        })
        .then(function (castings) {
            const real = castings.find(function (c) {
                return c.role === "REALISATEUR";
            });
            if (real && real.nomPersonnage) {
                cellule.textContent = real.nomPersonnage;
            }
        })
        .catch(function (err) {
            console.error(err);
        });
}

function enregistrerRealisateurCasting(filmId, nomRealisateur) {
    if (!nomRealisateur) {
        return Promise.resolve();
    }

    const data = {
        filmId : filmId,
        nomPersonnage: nomRealisateur,
        role: "REALISATEUR"
    };

    return fetch("/api/castings", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(data)
    }).then(function (res) {
        if (!res.ok) {
            return res.text().then(function (txt) {
                throw new Error(txt || "Erreur ajout casting");
            });
        }
        return res.json();
    });
}

function afficherFilms(films) {
    const zone = document.getElementById("liste-films");
    if (!zone) {
        return;
    }

    zone.innerHTML = "";

    if (!films || films.length === 0) {
        zone.innerHTML = '<tr><td colspan="6">Aucun film enregistré.</td></tr>';
        return;
    }

    films.forEach(function (film) {
        const ligne = document.createElement("tr");

        const tdTitre = document.createElement("td");
        tdTitre.textContent = film.titre || "";

        const tdRealisateur = document.createElement("td");
        tdRealisateur.textContent = "-";
        if (film.id) {
            chargerRealisateurDansCellule(film.id, tdRealisateur);
        }

        const tdGenre = document.createElement("td");
        tdGenre.textContent = film.genre || "-";

        const tdDuree = document.createElement("td");
        tdDuree.textContent = film.duree ? film.duree + " min" : "-";

        const tdSortie = document.createElement("td");
        const dateBrute = film.dateDeSortie || film.dateSortie || film.sortie;
        tdSortie.textContent = dateBrute ? new Date(dateBrute).getFullYear() : "-";

        const tdActions = document.createElement("td");

        const btnModifier = document.createElement("button");
        btnModifier.type = "button";
        btnModifier.textContent = "Modifier";
        btnModifier.addEventListener("click", function () {
            remplirFormulaireFilm(film, tdRealisateur.textContent);
        });

        const btnSupprimer = document.createElement("button");
        btnSupprimer.type = "button";
        btnSupprimer.textContent = "Supprimer";
        btnSupprimer.addEventListener("click", function () {
            supprimerFilm(film.id);
        });

        tdActions.appendChild(btnModifier);
        tdActions.appendChild(btnSupprimer);

        ligne.appendChild(tdTitre);
        ligne.appendChild(tdRealisateur);
        ligne.appendChild(tdGenre);
        ligne.appendChild(tdDuree);
        ligne.appendChild(tdSortie);
        ligne.appendChild(tdActions);

        zone.appendChild(ligne);
    });
}

function remplirFormulaireFilm(film, realisateurActuel) {
    const idInput = document.getElementById("film-id");
    const titreInput = document.getElementById("titre");
    const realisateurInput = document.getElementById("realisateur");
    const genreInput = document.getElementById("genre");
    const dureeInput = document.getElementById("duree");
    const sortieInput = document.getElementById("sortie");
    const formTitre = document.getElementById("film-form-titre");

    if (idInput) idInput.value = film.id || "";
    if (titreInput) titreInput.value = film.titre || "";
    if (realisateurInput) {
        realisateurInput.value = realisateurActuel && realisateurActuel !== "-" ? realisateurActuel : "";
    }
    if (genreInput) genreInput.value = film.genre || "";
    if (dureeInput) dureeInput.value = film.duree || "";
    if (sortieInput) {
        const dateVal = film.dateDeSortie || film.dateSortie || film.sortie || "";
        sortieInput.value = dateVal ? new Date(dateVal).getFullYear() : "";
    }
    if (formTitre) formTitre.textContent = "Modifier le film";
}

function configurerFormulaireFilm() {
    const form = document.getElementById("film-form");
    if (!form) {
        return;
    }

    form.addEventListener("reset", function () {
        const idInput = document.getElementById("film-id");
        const formTitre = document.getElementById("film-form-titre");
        if (idInput) idInput.value = "";
        if (formTitre) formTitre.textContent = "Ajouter un film";
    });

    form.addEventListener("submit", function (e) {
        e.preventDefault();

        const id = document.getElementById("film-id").value;
        const titre = document.getElementById("titre").value.trim();
        const realisateurEl = document.getElementById("realisateur");
        const genreEl = document.getElementById("genre");
        const duree = Number(document.getElementById("duree").value);
        const sortieEl = document.getElementById("sortie");

        const realisateurNom = realisateurEl ? realisateurEl.value.trim() : "";

        const filmData = {
            titre: titre,
            genre: genreEl ? genreEl.value : "",
            duree: duree,
            dateDeSortie: sortieEl && sortieEl.value ? sortieEl.value + "-01-01" : null
        };

        let url = "/api/films";
        let methode = "POST";

        if (id) {
            url = "/api/films/" + id;
            methode = "PUT";
        }

        fetch(url, {
            method: methode,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(filmData)
        })
            .then(function (reponse) {
                if (!reponse.ok) {
                    return reponse.text().then(function (txt) {
                        throw new Error(txt || "Erreur enregistrement film");
                    });
                }
                return reponse.json();
            })
            .then(function (filmSauvegarde) {
                const filmId = filmSauvegarde.id || id;
                return enregistrerRealisateurCasting(filmId, realisateurNom).catch(function () {});
            })
            .then(function () {
                form.reset();
                montrerMessage("Film enregistré.", "ok");
                chargerFilms();
            })
            .catch(function (erreur) {
                console.error(erreur);
                montrerMessage(erreur.message, "erreur");
            });
    });
}

function supprimerFilm(id) {
    fetch("/api/films/" + id, {
        method: "DELETE"
    })
        .then(function (reponse) {
            if (!reponse.ok) {
                return reponse.text().then(function (txt) {
                    throw new Error(txt || "Impossible de supprimer le film");
                });
            }
            montrerMessage("Film supprimé.", "ok");
            chargerFilms();
        })
        .catch(function (erreur) {
            console.error(erreur);
            montrerMessage(erreur.message, "erreur");
        });
}

function configurerRechercheFilm() {
    const rechercheInput = document.getElementById("recherche-film");
    if (!rechercheInput) {
        return;
    }

    rechercheInput.addEventListener("input", function () {
        const val = rechercheInput.value.trim();
        if (!val) {
            chargerFilms();
            return;
        }
        fetch("/api/films/recherche?titre=" + encodeURIComponent(val))
            .then(function (res) {
                if (!res.ok) {
                    throw new Error("Erreur recherche");
                }
                return res.json();
            })
            .then(function (films) {
                afficherFilms(films);
            })
            .catch(function (err) {
                console.error(err);
            });
    });
}

function chargerSalles() {
    fetch("/api/salles")
        .then(function (reponse) {
            if (!reponse.ok) {
                throw new Error("Erreur chargement salles");
            }
            return reponse.json();
        })
        .then(function (salles) {
            afficherSalles(salles);
        })
        .catch(function (erreur) {
            console.error(erreur);
            montrerMessage("Impossible de charger les salles.", "erreur");
        });
}

function afficherSalles(salles) {
    const tbody =
        document.getElementById("salles-body") ||
        document.getElementById("salles-tbody") ||
        document.getElementById("liste-salles");

    if (!tbody) {
        return;
    }

    tbody.innerHTML = "";

    if (!Array.isArray(salles) || salles.length === 0) {
        const tr = document.createElement("tr");
        const td = document.createElement("td");
        td.className = "vide";
        td.colSpan = 4;
        td.textContent = "Aucune salle enregistrée.";
        tr.appendChild(td);
        tbody.appendChild(tr);
        return;
    }

    salles.forEach(function (salle) {
        const tr = document.createElement("tr");

        const tdNom = document.createElement("td");
        tdNom.textContent = salle.nom || "-";

        const tdNum = document.createElement("td");
        tdNum.textContent = salle.numeroSalle != null ? salle.numeroSalle : "-";

        const tdCapacite = document.createElement("td");
        tdCapacite.textContent = salle.capacite != null ? salle.capacite + " places" : "-";

        const tdEquip = document.createElement("td");
        tdEquip.textContent = salle.equipement || "-";

        const tdActions = document.createElement("td");
        const btnSuppr = document.createElement("button");
        btnSuppr.type = "button";
        btnSuppr.textContent = "Supprimer";
        btnSuppr.addEventListener("click", function () {
            if (typeof supprimerSalle === "function") {
                supprimerSalle(salle.id);
            }
        });
        tdActions.appendChild(btnSuppr);

        tr.appendChild(tdNom);
        tr.appendChild(tdNum);
        tr.appendChild(tdCapacite);
        tr.appendChild(tdEquip);
        tr.appendChild(tdActions);

        tbody.appendChild(tr);
    });
}

function configurerFormulaireSalle() {
    const form = document.getElementById("salle-form");
    if (!form) {
        return;
    }

    form.addEventListener("submit", function (e) {
        e.preventDefault();

        const nomEl = document.getElementById("salle-nom");
        const numEl = document.getElementById("salle-numero");
        const capEl = document.getElementById("salle-capacite");
        const equipEl = document.getElementById("salle-equipement");

        const nomVal = nomEl ? nomEl.value.trim() : "";
        const numVal = numEl ? Number(numEl.value) : 0;

        if (!nomVal) {
            montrerMessage("Le nom de la salle est obligatoire.", "erreur");
            return;
        }

        if (!numVal || numVal <= 0) {
            montrerMessage("Le numéro de salle doit être supérieur à 0.", "erreur");
            return;
        }

        const salleData = {
            nom: nomVal,
            numeroSalle: numVal,
            capacite: capEl ? Number(capEl.value) : 0,
            equipement: equipEl && equipEl.value ? equipEl.value : null
        };

        fetch("/api/salles", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(salleData)
        })
            .then(function (reponse) {
                if (!reponse.ok) {
                    return reponse.text().then(function (txt) {
                        throw new Error(txt || "Erreur ajout salle");
                    });
                }
                return reponse.json();
            })
            .then(function () {
                form.reset();
                montrerMessage("Salle ajoutée.", "ok");
                chargerSalles();
            })
            .catch(function (erreur) {
                console.error(erreur);
                montrerMessage(erreur.message, "erreur");
            });
    });
}

function supprimerSalle(id) {
    fetch("/api/salles/" + id, {
        method: "DELETE"
    })
        .then(function (reponse) {
            if (!reponse.ok) {
                return reponse.text().then(function (txt) {
                    throw new Error(txt || "Impossible de supprimer la salle");
                });
            }
            montrerMessage("Salle supprimée.", "ok");
            chargerSalles();
        })
        .catch(function (erreur) {
            console.error(erreur);
            montrerMessage(erreur.message, "erreur");
        });
}

function chargerOptionsSeance() {
    const selectFilm = document.getElementById("seance-film") || document.getElementById("filmId");
    const selectSalle = document.getElementById("seance-salle") || document.getElementById("salleId");

    if (selectFilm) {
        fetch("/api/films")
            .then(function (r) {
                return r.json();
            })
            .then(function (films) {
                selectFilm.innerHTML = '<option value="">-- Choisir un film --</option>';
                films.forEach(function (f) {
                    const opt = document.createElement("option");
                    opt.value = f.id;
                    opt.textContent = f.titre;
                    selectFilm.appendChild(opt);
                });
            })
            .catch(function (err) {
                console.error(err);
            });
    }

    if (selectSalle) {
        fetch("/api/salles")
            .then(function (r) {
                return r.json();
            })
            .then(function (salles) {
                selectSalle.innerHTML = '<option value="">-- Choisir une salle --</option>';
                salles.forEach(function (s) {
                    const opt = document.createElement("option");
                    opt.value = s.id;
                    const nomSalle = s.nom || ("Salle " + (s.numeroSalle || s.id));
                    const equip = s.equipement ? " (" + s.equipement + ")" : "";
                    opt.textContent = nomSalle + equip;

                    selectSalle.appendChild(opt);
                });
            })
            .catch(function (err) {
                console.error(err);
            });
    }
}

function chargerSeances() {
    fetch("/api/seances")
        .then(function (reponse) {
            if (!reponse.ok) {
                throw new Error("Erreur chargement séances");
            }
            return reponse.json();
        })
        .then(function (seances) {
            afficherSeances(seances);
        })
        .catch(function (erreur) {
            console.error(erreur);
            montrerMessage("Impossible de charger les séances.", "erreur");
        });
}

function afficherSeances(seances) {
    const tbody = document.getElementById("seances-body");
    if (!tbody) {
        return;
    }

    tbody.innerHTML = "";

    if (!Array.isArray(seances) || seances.length === 0) {
        const tr = document.createElement("tr");
        const td = document.createElement("td");
        td.className = "vide";
        td.colSpan = 6;
        td.textContent = "Aucune séance programmée.";
        tr.appendChild(td);
        tbody.appendChild(tr);
        return;
    }

    seances.forEach(function (s) {
        const tr = document.createElement("tr");

        const titreFilm =
            (s.film && (s.film.titre || s.film.nom)) ||
            s.filmTitre ||
            (s.filmId ? "Film #" + s.filmId : "-");

        const nomSalle =
            (s.salle && (s.salle.nom || ("Salle " + s.salle.numeroSalle))) ||
            s.salleNom ||
            (s.salleId ? "Salle #" + s.salleId : "-");

        const dateRaw = s.dateHeureDebut || s.dateDebut || s.debut || null;
        const dateAffichee = dateRaw
            ? new Date(dateRaw).toLocaleString("fr-FR", {
                dateStyle: "short",
                timeStyle: "short"
            })
            : "-";

        const tarifVal = s.tarif != null ? Number(s.tarif).toFixed(2) + " €" : "-";

        const placesVal =
            s.placesRestantes != null
                ? s.placesRestantes
                : (s.placesDisponibles != null ? s.placesDisponibles : "-");

        const tdFilm = document.createElement("td");
        tdFilm.textContent = titreFilm;

        const tdSalle = document.createElement("td");

        tdSalle.textContent = nomSalle;
        const equipementVal =
            (s.salle && s.salle.equipement) ||
            s.salleEquipement ||
            "-";

        const tdEquipement = document.createElement("td");
        tdEquipement.textContent = equipementVal;

        const tdDate = document.createElement("td");
        tdDate.textContent = dateAffichee;

        const tdTarif = document.createElement("td");
        tdTarif.textContent = tarifVal;

        const tdPlaces = document.createElement("td");
        tdPlaces.textContent = placesVal;

        const tdActions = document.createElement("td");
        const btnSuppr = document.createElement("button");
        btnSuppr.type = "button";
        btnSuppr.textContent = "Supprimer";
        btnSuppr.addEventListener("click", function () {
            if (typeof supprimerSeance === "function") {
                supprimerSeance(s.id);
            }
        });
        tdActions.appendChild(btnSuppr);

        tr.appendChild(tdFilm);
        tr.appendChild(tdSalle);
        tr.appendChild(tdEquipement)
        tr.appendChild(tdDate);
        tr.appendChild(tdTarif);
        tr.appendChild(tdPlaces);
        tr.appendChild(tdActions);

        tbody.appendChild(tr);
    });
}

function configurerFormulaireSeance() {
    const form = document.getElementById("seance-form");
    if (!form) {
        return;
    }

    form.addEventListener("submit", function (e) {
        e.preventDefault();

        const filmEl = document.getElementById("seance-film") || document.getElementById("filmId");
        const salleEl = document.getElementById("seance-salle") || document.getElementById("salleId");
        const debutEl = document.getElementById("seance-date") || document.getElementById("date-debut") || document.getElementById("dateHeureDebut");
        const tarifEl = document.getElementById("seance-prix") || document.getElementById("tarif") || document.getElementById("seance-tarif");

        let debutVal = debutEl ? debutEl.value.trim() : "";
        if (!debutVal) {
            montrerMessage("La date et l'heure de début sont obligatoires.", "erreur");
            return;
        }
        if (debutVal.length === 16) {
            debutVal = debutVal + ":00";
        }

        const tarifVal = tarifEl && tarifEl.value !== "" ? Number(tarifEl.value) : 0;
        if (isNaN(tarifVal) || tarifVal <= 0) {
            montrerMessage("Le tarif doit être supérieur à 0.", "erreur");
            return;
        }

        const filmIdVal = filmEl && filmEl.value !== "" ? Number(filmEl.value) : null;
        const salleIdVal = salleEl && salleEl.value !== "" ? Number(salleEl.value) : null;

        const seanceData = {
            filmId: filmIdVal,
            salleId: salleIdVal,
            dateHeureDebut: debutVal,
            tarif: tarifVal
        };

        fetch("/api/seances", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(seanceData)
        })
            .then(function (reponse) {
                if (!reponse.ok) {
                    return reponse.text().then(function (txt) {
                        throw new Error(txt || "Erreur création séance");
                    });
                }
                return reponse.json();
            })
            .then(function () {
                form.reset();
                montrerMessage("Séance ajoutée.", "ok");
                chargerSeances();
            })
            .catch(function (erreur) {
                console.error(erreur);
                montrerMessage(erreur.message, "erreur");
            });
    });
}

function supprimerSeance(id) {
    fetch("/api/seances/" + id, {
        method: "DELETE"
    })
        .then(function (reponse) {
            if (!reponse.ok) {
                return reponse.text().then(function (txt) {
                    throw new Error(txt || "Impossible de supprimer la séance");
                });
            }
            montrerMessage("Séance supprimée.", "ok");
            chargerSeances();
        })
        .catch(function (erreur) {
            console.error(erreur);
            montrerMessage(erreur.message, "erreur");
        });
}