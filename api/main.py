import json
from pathlib import Path
import joblib
from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel

app = FastAPI(title="SpamGuard API")

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_methods=["*"],
    allow_headers=["*"],
)

BASE_DIR = Path(__file__).resolve().parent.parent
MODEL_DIR = BASE_DIR / "ml" / "modele"

# Recherche automatique du modèle et de metrics.json
MODEL_CANDIDATES = [
    MODEL_DIR / "model.joblib",
    MODEL_DIR / "spam_model.joblib",
    BASE_DIR / "ml" / "spam_model.joblib",
]
METRICS_CANDIDATES = [
    MODEL_DIR / "metrics.json",
    BASE_DIR / "ml" / "metrics.json",
]

MODEL_PATH = next((p for p in MODEL_CANDIDATES if p.exists()), MODEL_CANDIDATES[0])
METRICS_PATH = next((p for p in METRICS_CANDIDATES if p.exists()), METRICS_CANDIDATES[0])

model = joblib.load(MODEL_PATH) if MODEL_PATH.exists() else None


class MessageRequest(BaseModel):
    texte: str


def evaluer_texte(texte: str) -> dict:
    if model is None:
        raise HTTPException(status_code=503, detail="Modele introuvable dans ml/modele")
    proba_spam = float(model.predict_proba([texte])[0][1])
    est_spam = proba_spam >= 0.5
    label = "spam" if est_spam else "ham"
    return {
        "spam": est_spam,
        "label": label,
        "probabilite_spam": round(proba_spam, 4),
    }


@app.get("/api/sante")
def sante():
    return {"statut": "ok"}


@app.get("/api/modele")
def infos_modele():
    if not METRICS_PATH.exists():
        raise HTTPException(status_code=404, detail="Fichier metrics.json introuvable")
    with open(METRICS_PATH, "r", encoding="utf-8") as f:
        return json.load(f)


@app.post("/api/analyser")
def analyser(req: MessageRequest):
    return evaluer_texte(req.texte)


@app.post("/predict")
def predict(req: MessageRequest):
    return evaluer_texte(req.texte)