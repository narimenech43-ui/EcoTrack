CREATE TABLE waste_types(id BIGSERIAL PRIMARY KEY,name VARCHAR(100) NOT NULL UNIQUE,description VARCHAR(300),recyclable BOOLEAN NOT NULL DEFAULT FALSE);
INSERT INTO waste_types(name,description,recyclable) VALUES ('Plastique','Bouteilles et emballages',TRUE),('Papier-carton','Papier et carton',TRUE),('Organique','Déchets biodégradables',TRUE);
