#!/bin/bash

./mvnw clean package
podman compose -f docker-compose.yml up --build