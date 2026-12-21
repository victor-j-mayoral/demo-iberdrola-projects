from fastapi import FastAPI
from app.api.routes import router

app = FastAPI(title="Demo Iberdrola REST API")
app.include_router(router)