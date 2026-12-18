#!/bin/bash

./mvnw clean package
docker compose up --build --force-recreate