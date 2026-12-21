from sqlalchemy import String
from sqlalchemy.orm import Mapped, mapped_column

from app.db.postgres_database import Base


class User(Base):
    __tablename__ = "users"

    user_id: Mapped[int] = mapped_column("user_id", primary_key=True)
    name: Mapped[str] = mapped_column(String(100))
    email: Mapped[str] = mapped_column(String(255), unique=True, index=True)
    password_hash: Mapped[str] = mapped_column("password_hash", String())
    address: Mapped[str] = mapped_column(String(200))
    phone_number: Mapped[str] = mapped_column("phone_number", String(15))
    keycloak_subject: Mapped[str] = mapped_column("keycloak_subject", String(36))