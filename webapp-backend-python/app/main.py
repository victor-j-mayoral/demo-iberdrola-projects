from fastapi import FastAPI
from app.api.routes import router

app = FastAPI(title="demo-iberdrola REST API")
app.include_router(router)