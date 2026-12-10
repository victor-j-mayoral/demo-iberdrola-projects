docker build --no-cache -t demo-iberdrola-angular-frontend:latest .

docker run -d --name demo-iberdrola-angular-frontend -p 8082:80 demo-iberdrola-angular-frontend:latest