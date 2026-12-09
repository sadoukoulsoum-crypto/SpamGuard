from pathlib import Path
import pandas as pd
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics import accuracy_score, classification_report
from sklearn.model_selection import train_test_split
from sklearn.naive_bayes import MultinomialNB
from sklearn.pipeline import Pipeline

data_path = Path(__file__).resolve().parent.parent / "data" / "SMSSpamCollection"
df = pd.read_csv(data_path, sep="\t", names=["label", "message"])

print("Aperçu des données :")
print(df.head())
print("\nRépartition des classes :")
print(df["label"].value_counts())

X_train, X_test, y_train, y_test = train_test_split(
    df["message"], df["label"], test_size=0.2, random_state=42, stratify=df["label"]
)

model = Pipeline([
    ("tfidf", TfidfVectorizer(lowercase=True, stop_words="english")),
    ("clf", MultinomialNB()),
])
model.fit(X_train, y_train)

y_pred = model.predict(X_test)
print(f"\nPrécision (Accuracy) : {accuracy_score(y_test, y_pred):.4f}")
print("\nRapport de classification :")
print(classification_report(y_test, y_pred))

exemples = [
    "URGENT! You won a free ticket. Reply WIN now!",
    "Salut, on se retrouve a 17h devant la bibliotheque ?",
]
print("\nPrédictions sur exemples :")
for msg, pred in zip(exemples, model.predict(exemples)):
    print(f"[{pred.upper()}] {msg}")