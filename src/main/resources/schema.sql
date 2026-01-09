CREATE TABLE IF NOT EXISTS public.compagnie_aerienne (
    id BIGSERIAL PRIMARY KEY,
    nom VARCHAR(255) NOT NULL CHECK (char_length(nom) > 0),
    code VARCHAR(10) NOT NULL,
    pays VARCHAR(100) NOT NULL,
    actif BOOLEAN NOT NULL DEFAULT TRUE
);
