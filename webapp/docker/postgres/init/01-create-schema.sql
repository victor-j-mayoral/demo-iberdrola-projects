-- Create the schema inside the database selected by POSTGRES_DB.
CREATE SCHEMA IF NOT EXISTS demo_iberdrola AUTHORIZATION postgres;

ALTER ROLE postgres IN DATABASE postgres
    SET search_path TO demo_iberdrola, public;