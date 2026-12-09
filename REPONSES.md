\# NOM ETUDIANT : KOULSOUMI SADOU, ITT3-RC

\# Réponses — Exercice final : API hébergée



\## Partie A — Exploration de l'API



| Méthode | URL | Corps envoyé (JSON) | Code HTTP reçu | Réponse (JSON) |

| --- | --- | --- | --- | --- |

| GET | /api/sante | Aucun | 200 | `{"statut": "ok"}` |

| GET | /api/modele | Aucun | 200 | `{"algorithme": "Naive Bayes", "exactitude": 0.9874, "precision\_spam": 0.9927, "rappel\_spam": 0.9128, "f1\_spam": 0.951, "nb\_entrainement": 4459, "nb\_test": 1115, "date\_entrainement": "2026-11-11 19:17"}` |

| POST | /api/analyser | `{"texte": "bonjour application"}` | 200 | `{"spam": false, "label": "ham", "probabilite\_spam": 0.1341}` |

| POST | /api/analyser (texte vide) | `{"texte": ""}` | ? | ? |



\### Classes Android correspondantes

\* \*\*Interface Retrofit :\*\* `ApiService`

\* \*\*Classe réponse `/api/analyser` :\*\* `ReponseAnalyse`



