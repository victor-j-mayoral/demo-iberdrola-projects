-- Create the schemas inside the database selected by POSTGRES_DB.
CREATE SCHEMA IF NOT EXISTS demo_iberdrola AUTHORIZATION postgres;
CREATE SCHEMA IF NOT EXISTS keycloak AUTHORIZATION postgres;

ALTER ROLE postgres IN DATABASE postgres
    SET search_path TO demo_iberdrola, keycloak, public;