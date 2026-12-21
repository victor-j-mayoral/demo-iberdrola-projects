
docker build --no-cache -t demo-iberdrola-backend-python:0.0.1 .

docker rm -f demo-iberdrola-backend-python 2>/dev/null || true
docker run -d --name demo-iberdrola-backend-python -p 8000:8000 --env-file .env demo-iberdrola-backend-python:0.0.1