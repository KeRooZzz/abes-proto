CREATE TABLE IF NOT EXISTS books (
  id SERIAL PRIMARY KEY,
  title VARCHAR(512) NOT NULL
);

INSERT INTO books (title) VALUES
('Le Petit Prince'),
('La Peste'),
('Germinal'),
('Les Misérables');