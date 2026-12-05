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
    }
});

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
        tdSortie.textContent = film.dateSortie || "-";

        const tdActions = document.createElement("td");
        const btnSupprimer = document.createElement("button");
        btnSupprimer.type = "button";
        btnSupprimer.textContent = "Supprimer";
        btnSupprimer.addEventListener("click", function () {
            supprimerFilm(film.id);
        });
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

function configurerFormulaireFilm() {
    const form = document.getElementById("film-form");
    if (!form) {
        return;
    }

    form.addEventListener("submit", function (e) {
        e.preventDefault();

        const titre = document.getElementById("titre").value.trim();
        const duree = Number(document.getElementById("duree").value);

        const nouveauFilm = {
            titre: titre,
            duree: duree
        };

        fetch("/api/films", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(nouveauFilm)
        })
            .then(function (reponse) {
                if (!reponse.ok) {
                    throw new Error("Erreur lors de l'ajout du film");
                }
                return reponse.json();
            })
            .then(function () {
                form.reset();
                chargerFilms();
            })
            .catch(function (erreur) {
                console.error(erreur);
            });
    });
    function supprimerFilm(id) {
        fetch("/api/films/" + id, {
            method: "DELETE"
        }).then(function() {
            chargerFilms();
        });
    }

    function modifierFilm(id, film) {
        fetch("/api/films/" + id, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(film)
        }).then(function() {
            chargerFilms();
        });
    }

    function rechercherFilms(titre) {
        fetch("/api/films/recherche?titre=" + titre)
            .then(function(res) {
                return res.json();
            })
            .then(function(films) {
                afficherFilms(films);
            });
    }


}