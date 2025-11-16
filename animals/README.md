## Getting Started
Запрос для создания таблицы в БД
-/--------------------------------------------
CREATE TABLE animals (
    id SERIAL PRIMARY KEY,
    animal_type VARCHAR(50) NOT NULL,
    name VARCHAR(100) NOT NULL,
    color VARCHAR(50),
    weight INTEGER,
    age INTEGER
);