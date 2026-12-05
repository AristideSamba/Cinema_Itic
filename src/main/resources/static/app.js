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
        tdRealisateur.textContent = film.realisateur || "-";

        const tdGenre = document.createElement("td");
        tdGenre.textContent = film.genre || "-";

        const tdDuree = document.createElement("td");
        tdDuree.textContent = film.duree ? film.duree + " min" : "-";

        const tdSortie = document.createElement("td");
        tdSortie.textContent = film.dateSortie || film.sortie || "-";

        const tdActions = document.createElement("td");

        const btnModifier = document.createElement("button");
        btnModifier.type = "button";
        btnModifier.textContent = "Modifier";
        btnModifier.addEventListener("click", function () {
            remplirFormulaireFilm(film);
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

function remplirFormulaireFilm(film) {
    const idInput = document.getElementById("film-id");
    const titreInput = document.getElementById("titre");
    const realisateurInput = document.getElementById("realisateur");
    const genreInput = document.getElementById("genre");
    const dureeInput = document.getElementById("duree");
    const sortieInput = document.getElementById("sortie");
    const formTitre = document.getElementById("film-form-titre");

    if (idInput) idInput.value = film.id || "";
    if (titreInput) titreInput.value = film.titre || "";
    if (realisateurInput) realisateurInput.value = film.realisateur || "";
    if (genreInput) genreInput.value = film.genre || "";
    if (dureeInput) dureeInput.value = film.duree || "";
    if (sortieInput) sortieInput.value = film.dateSortie || film.sortie || "";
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

        const filmData = {
            titre: titre,
            realisateur: realisateurEl ? realisateurEl.value.trim() : "",
            genre: genreEl ? genreEl.value : "",
            duree: duree,
            dateSortie: sortieEl && sortieEl.value ? sortieEl.value : null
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
    const zone = document.getElementById("liste-salles");
    if (!zone) {
        return;
    }

    zone.innerHTML = "";

    if (!salles || salles.length === 0) {
        zone.innerHTML = '<tr><td colspan="4">Aucune salle enregistrée.</td></tr>';
        return;
    }

    salles.forEach(function (salle) {
        const ligne = document.createElement("tr");

        const tdNum = document.createElement("td");
        tdNum.textContent = salle.numeroSalle || salle.numero || salle.nom || "-";

        const tdCap = document.createElement("td");
        tdCap.textContent = salle.capacite ? salle.capacite + " places" : "-";

        const tdEquip = document.createElement("td");
        tdEquip.textContent = salle.equipement || "-";

        const tdActions = document.createElement("td");
        const btnSupprimer = document.createElement("button");
        btnSupprimer.type = "button";
        btnSupprimer.textContent = "Supprimer";
        btnSupprimer.addEventListener("click", function () {
            supprimerSalle(salle.id);
        });
        tdActions.appendChild(btnSupprimer);

        ligne.appendChild(tdNum);
        ligne.appendChild(tdCap);
        ligne.appendChild(tdEquip);
        ligne.appendChild(tdActions);

        zone.appendChild(ligne);
    });
}

function configurerFormulaireSalle() {
    const form = document.getElementById("salle-form");
    if (!form) {
        return;
    }

    form.addEventListener("submit", function (e) {
        e.preventDefault();

        const numEl = document.getElementById("numero-salle") || document.getElementById("nom-salle");
        const capEl = document.getElementById("capacite");
        const equipEl = document.getElementById("equipement");

        const salleData = {
            numeroSalle: numEl ? numEl.value.trim() : "",
            capacite: capEl ? Number(capEl.value) : 0,
            equipement: equipEl ? equipEl.value : ""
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
                    opt.textContent = s.numeroSalle || s.numero || s.nom || ("Salle " + s.id);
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
    const zone = document.getElementById("liste-seances");
    if (!zone) {
        return;
    }

    zone.innerHTML = "";

    if (!seances || seances.length === 0) {
        zone.innerHTML = '<tr><td colspan="5">Aucune séance programmée.</td></tr>';
        return;
    }

    seances.forEach(function (seance) {
        const ligne = document.createElement("tr");

        const tdFilm = document.createElement("td");
        tdFilm.textContent = seance.filmTitre || (seance.film && seance.film.titre) || seance.filmId || "-";

        const tdSalle = document.createElement("td");
        tdSalle.textContent = seance.salleNumero || (seance.salle && seance.salle.numeroSalle) || seance.salleId || "-";

        const tdDebut = document.createElement("td");
        tdDebut.textContent = seance.dateHeureDebut || seance.debut || "-";

        const tdTarif = document.createElement("td");
        tdTarif.textContent = seance.tarif != null ? seance.tarif + " €" : "-";

        const tdActions = document.createElement("td");
        const btnSupprimer = document.createElement("button");
        btnSupprimer.type = "button";
        btnSupprimer.textContent = "Supprimer";
        btnSupprimer.addEventListener("click", function () {
            supprimerSeance(seance.id);
        });
        tdActions.appendChild(btnSupprimer);

        ligne.appendChild(tdFilm);
        ligne.appendChild(tdSalle);
        ligne.appendChild(tdDebut);
        ligne.appendChild(tdTarif);
        ligne.appendChild(tdActions);

        zone.appendChild(ligne);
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
        const debutEl = document.getElementById("date-debut") || document.getElementById("dateHeureDebut");
        const tarifEl = document.getElementById("tarif");

        let debutVal = debutEl ? debutEl.value : "";
        if (debutVal && debutVal.length === 16) {
            debutVal = debutVal + ":00";
        }

        const seanceData = {
            filmId: filmEl ? Number(filmEl.value) : null,
            salleId: salleEl ? Number(salleEl.value) : null,
            dateHeureDebut: debutVal,
            tarif: tarifEl && tarifEl.value ? Number(tarifEl.value) : null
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