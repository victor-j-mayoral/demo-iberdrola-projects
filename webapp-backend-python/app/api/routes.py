from fastapi import APIRouter, Depends, HTTPException

from sqlalchemy.orm import Session

from app.db.postgres_database import get_db
from app.services import user_service
from app.schemas.UserOut import UserOut


router = APIRouter(prefix="/demo-iberdrola")

@router.get("/health")
def health_check():
    return {"status": "ok"}


@router.get("/api/users", response_model=list[UserOut])
def get_users(db: Session = Depends(get_db)):
    """Return all Users."""
    return user_service.get_users(db)


@router.get("/api/users/{user_id}", response_model=UserOut)
def get_user_by_id(user_id: int, db: Session = Depends(get_db)):
    """Return one User by its ID."""
    user = user_service.get_user_by_id(db, user_id)

    if user is None:
        raise HTTPException(status_code=404, detail="User not found")

    return user