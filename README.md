# SpamGuard


Detection de SMS spam avec un modele Naive Bayes (exactitude : 98,74 %%) et une API FastAPI.

## Entrainement du modele
`python ml/train.py`

## Lancer l'API FastAPI
`uvicorn api.main:app --host 0.0.0.0 --port 8000 --reload`
Documentation interactive : `http://127.0.0.1:8000/docs`

Détection de SMS frauduleux : modèle de Machine Learning, API FastAPI et application Android.

## Équipe

| Rôle | Étudiant | Responsabilités |
|---|---|---|
| Étudiant A | KOILSOUMI SADOU | Modèle ML, API FastAPI, écran Historique |
| Étudiant B | ABBO ALKAMILA SALAMATOU | Réseau Retrofit, écran d'analyse, écran « À propos du modèle » |

Classe : ITT3 RC & IR SUP'PTIC Cameroun
Cours : Développement des services et applications mobiles
Enseignant : M. CHWOFOH SIKAPA Lucien



- `feature/android-network` : Retrofit, Repository, ViewModels
- `feature/android-analyse` : écran d'analyse
- `feature/android-modele` : écran « À propos du modèle »

L'application consomme l'API FastAPI définie dans le contrat d'API du TP (partie A).

