# Build Angular
# Use a Node.js version supported by your Angular version.
FROM node:26-alpine AS build

WORKDIR /app

COPY package*.json ./
RUN npm ci

COPY . .
RUN npm run build -- --configuration production

# Serve the compiled application
FROM nginx:alpine

COPY nginx.conf /etc/nginx/conf.d/default.conf

# Replace "my-angular-app" with your actual output directory.
COPY --from=build /app/dist/webapp-frontend/browser /usr/share/nginx/html

EXPOSE 80