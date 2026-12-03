# SpamGuard

Detection de SMS spam avec un modele Naive Bayes (exactitude : 98,74 %%) et une API FastAPI.

## Entrainement du modele
`python ml/train.py`

## Lancer l'API FastAPI
`uvicorn api.main:app --host 0.0.0.0 --port 8000 --reload`
Documentation interactive : `http://127.0.0.1:8000/docs`
