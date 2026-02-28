from fastapi import FastAPI
from pydantic import BaseModel
import random

app = FastAPI()

# -------- Request Model --------
class AnalyzeRequest(BaseModel):
    title: str
    description: str

# -------- Fake ML Logic --------
def analyze_text(text):
    toxic_words = ["hate", "stupid", "idiot"]
    score = 0.0

    for word in toxic_words:
        if word in text.lower():
            score += 0.4

    score += random.uniform(0.0, 0.2)

    return round(min(score, 1.0), 2)

# -------- Health Check --------
@app.get("/")
def health():
    return {"status": "ML service running"}

# -------- ANALYZE ENDPOINT --------
@app.post("/analyze")
def analyze(request: AnalyzeRequest):
    text = request.title + " " + request.description
    toxicity_score = analyze_text(text)

    return {
        "toxicityScore": toxicity_score,
        "overallRisk": toxicity_score  # for now same
    }


