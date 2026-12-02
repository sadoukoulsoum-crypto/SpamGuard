from pathlib import Path
import joblib
from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI(title="SpamGuard API")

BASE_DIR = Path(__file__).resolve().parent.parent
MODEL_DIR = BASE_DIR / "ml" / "modele"

# Adapte le nom du fichier si besoin après avoir vérifié `dir ml\modele`
MODEL_PATH = MODEL_DIR / "model.joblib"
model = joblib.load(MODEL_PATH) if MODEL_PATH.exists() else None


class MessageRequest(BaseModel):
    texte: str


@app.post("/predict")
def predict(req: MessageRequest):
    if model is None:
        return {"erreur": "Modèle introuvable dans ml/modele"}
    proba_spam = float(model.predict_proba([req.texte])[0][1])
    label = "spam" if proba_spam >= 0.5 else "ham"
    return {"label": label, "probabilite_spam": round(proba_spam, 4)}