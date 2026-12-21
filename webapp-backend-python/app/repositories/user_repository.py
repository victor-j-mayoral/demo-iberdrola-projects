from sqlalchemy.orm import Session

from app.models.User import User


def get_users(db: Session) -> list[User]:
    """Fetch all users from PostgreSQL."""
    return db.query(User).order_by(User.user_id).all()


def get_user_by_id(db: Session, user_id: int) -> User | None:
    """Fetch a user by primary key, or return None."""
    return db.get(User, user_id)