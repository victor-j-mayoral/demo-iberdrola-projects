from pydantic import BaseModel, ConfigDict

class UserOut(BaseModel):
    user_id: int
    name: str
    email: str
    password_hash: str
    address: str
    phone_number: str


    model_config = ConfigDict(from_attributes=True)