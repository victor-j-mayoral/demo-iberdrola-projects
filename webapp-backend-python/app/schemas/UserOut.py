from pydantic import BaseModel, ConfigDict

class UserOut(BaseModel):
    user_id: int
    name: str
    email: str
    password_hash: str
    address: str | None = None
    phone_number: str | None = None
    keycloak_subject: str | None = None

    model_config = ConfigDict(from_attributes=True)