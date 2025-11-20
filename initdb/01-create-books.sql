CREATE TABLE IF NOT EXISTS books (
    id SERIAL PRIMARY KEY,
    title VARCHAR(512) NOT NULL,
    author VARCHAR(255) NOT NULL
    );

INSERT INTO books (title, author) VALUES
    ('Le Petit Prince', 'Antoine de Saint-Exupéry'),
    ('La Peste', 'Albert Camus'),
    ('Germinal', 'Émile Zola'),
    ('Les Misérables', 'Victor Hugo');
