# REPONSES — SpamGuard (Partie Finale)

**Etudiante :** Koulsoum Sadou
**Depot :** https://github.com/sadoukoulsoum-crypto/SpamGuard

## Partie A — Routes et reperage Android

| Methode | URL | Corps JSON | Code HTTP | Reponse JSON |
| :--- | :--- | :--- | :--- | :--- |
| GET | `/api/sante` | *(aucun)* | `200` | `{"statut": "ok"}` |
| GET | `/api/modele` | *(aucun)* | `200` | Infos et metriques du modele Naive Bayes |
| POST | `/api/analyser` | `{"texte": "message test"}` | `200` | Resultat d'analyse (spam / non spam) |
| POST | `/api/analyser` (vide) | `{"texte": ""}` | `422` | Erreur de validation FastAPI |

- **Interface Java decrivant les appels :** `network/ApiService.java`
- **Classe Java de reponse `/api/analyser` :** `model/ResultatAnalyse.java`

## Partie B — `BASE_URL` et `/` final

Retrofit exige un `/` final sur `baseUrl` ; sans `/` final (ex. `https://spamguard.sikapal.org`), une `IllegalArgumentException` est levee.

## Partie D — Erreurs reseau (5 cas)

| # | Situation | Methode | Exception / Code | Explication en une phrase |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Mode avion | `onFailure` | `UnknownHostException` | Aucune connexion reseau n'est active pour resoudre le domaine. |
| 2 | Faute de frappe domaine | `onFailure` | `UnknownHostException` | Le DNS ne trouve aucune adresse IP pour ce nom de domaine. |
| 3 | `http://` au lieu de `https://` | `onFailure` | `UnknownServiceException` | Le trafic HTTP non chiffre est bloque par defaut par la securite Android. |
| 4 | Chemin errone (`api/sant`) | `onResponse` | `404` | Le serveur repond mais la route demandee n'existe pas. |
| 5 | Texte uniquement espaces | `onResponse` | `422` | Le serveur recoit la requete mais rejette le texte vide a la validation. |

## Questions de comprehension

1. **Separation des couches (MVVM/Retrofit) :** seule `BASE_URL` change dans le client reseau ; modeles, ViewModel et vues restent inchanges.
2. **`10.0.2.2` :** adresse speciale de l'emulateur vers le `localhost` du PC, inutilisable telle quelle sur un telephone physique.
3. **`onFailure` vs `onResponse` :** `onFailure` indique qu'aucune reponse HTTP n'a abouti (reseau/DNS/SSL), alors que `onResponse` indique qu'une reponse HTTP (meme `404` ou `422`) a ete recue.
4. **`network_security_config.xml` :** inutile avec `https://` sur l'API hebergee, car Android autorise nativement HTTPS.
