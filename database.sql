CREATE DATABASE ems;

\c ems;

CREATE TABLE employee (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    department VARCHAR(100),
    salary DOUBLE PRECISION
);