from sqlalchemy.orm import Session

from app.models.user import User
from app.repositories import user_repository


def get_users(db: Session) -> list[User]:
    return user_repository.get_users(db)


def get_user_by_id(db: Session, user_id: int) -> User | None:
    return user_repository.get_user_by_id(db, user_id)