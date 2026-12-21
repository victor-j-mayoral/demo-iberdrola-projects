from fastapi import FastAPI

from app.api.routes import router
from fastapi.middleware.cors import CORSMiddleware


app = FastAPI(title="Demo Iberdrola REST API")

app.include_router(router)

app.add_middleware(
    CORSMiddleware,
    allow_origins=["http://localhost:8082"],  # Angular frontend address
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)