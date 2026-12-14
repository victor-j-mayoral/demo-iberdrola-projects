from fastapi import APIRouter, Depends, HTTPException

from sqlalchemy import select
from sqlalchemy.orm import Session

from app.db.postgres_database import get_db
from app.models import User
from app.schemas import UserOut


router = APIRouter()

@router.get("/health")
def health_check():
    return {"status": "ok"}


@router.get("/api/users", response_model=list[UserOut])
def get_users(db: Session = Depends(get_db)):
    """Return all Users."""

    return db.scalars(select(User)).all()


@router.get("/api/users/{user_id}", response_model=UserOut)
def get_user(user_id: int, db: Session = Depends(get_db)):
    """Return one User by its ID."""
    user = db.scalar(select(User).where(User.user_id == user_id))

    if user is None:
        raise HTTPException(status_code=404, detail="User not found")

    return user