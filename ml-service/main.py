
from fastapi import FastAPI

app = FastAPI(
    title="AI Based Personal Finance Manager",
    description="Machine Learning API for Personal Finance Management",
    version="1.0.0"
)

@app.get("/")
def home():
    return {
        "message": "AI Based Personal Finance Manager ML Service is running!"
    }

@app.get("/health")
def health():
    return {
        "status": "healthy"
    }
