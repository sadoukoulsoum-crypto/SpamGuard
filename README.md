# SpamGuard

Détection de SMS frauduleux : modèle scikit-learn + API FastAPI + application Android (TP Sup'Ptic, Licence 3).

## 1. Entraîner le modèle

```bash
python -m venv .venv
.venv\Scripts\activate          # Linux/macOS : source .venv/bin/activate
pip install -r requirements.txt
python ml/train.py
```

## 2. Lancer l'API

Depuis la racine du dépôt :

```bash
uvicorn api.main:app --host 0.0.0.0 --port 8000 --reload
```

Documentation interactive : http://127.0.0.1:8000/docs

## 3. Lancer l'application Android

Ouvrir le dossier `android/` dans Android Studio, démarrer un émulateur, puis **Run**.
L'émulateur joint l'API du PC par `http://10.0.2.2:8000/`. Sur un téléphone réel (même Wi-Fi), remplacer cette adresse par l'IP du PC dans `RetrofitClient.java`.

## Résultats obtenus (jeu de test)

| Modèle | Exactitude | Précision spam | Rappel spam | F1 spam |
|---|---|---|---|---|
| Naive Bayes | 98,74 % | ... | ... | ... |
| Régression logistique | ... | ... | ... | ... |

## Captures

| Analyse (arnaque) | Analyse (fiable) | Historique | Modèle |
|---|---|---|---|
| ![](captures/spam.jpeg) | ![](captures/fiable.jpeg) | ![](captures/historique.jpeg) | ![](captures/modele.jpeg) |

## Données

Almeida, T. & Hidalgo, J. (2011). *SMS Spam Collection* [Dataset]. UCI Machine Learning Repository.
https://doi.org/10.24432/C5CC84 — licence CC BY 4.0.

Le modèle est entraîné sur des SMS en anglais : il reconnaît mal les arnaques rédigées en français.

## Organisation du travail (branches)

- `feature/ml-training`, `feature/api-endpoints`, `feature/tests-docs` : modèle, API, documentation (étudiant A)
- `feature/android-network` : Retrofit, Repository, ViewModel (étudiant B)
- `feature/android-analyse` : écran d'analyse (étudiant B)
- `feature/android-historique` : écran Historique (étudiant A)
- `feature/android-modele` : écran « À propos du modèle » (étudiant B)

## Auteurs

- KOILSOUMI SADOU (étudiant A) : modèle ML, API FastAPI, écran Historique
- ABBO ALKAMILA SALAMATOU (étudiant B) : réseau Retrofit, écran d'analyse, écran « À propos du modèle »

Classe : ITT3 RC & IR, SUP'PTIC Cameroun
Cours : Développement des services et applications mobiles
Enseignant : M. CHWOFOH SIKAPA Lucien
