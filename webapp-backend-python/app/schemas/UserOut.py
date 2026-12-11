from pydantic import BaseModel, ConfigDict

class UserOut(BaseModel):
    userId: int
    name: str
    email: str
    passwordHash: str
    address: str
    phoneNumber: str


    model_config = ConfigDict(from_attributes=True)