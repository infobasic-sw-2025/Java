-- Da eseguire nel database negozio. Si può rilanciare: riporta i dati allo stato iniziale.
DROP TABLE IF EXISTS vendite;
DROP TABLE IF EXISTS prodotti;

CREATE TABLE prodotti (
    id          SERIAL PRIMARY KEY,
    nome        VARCHAR(100) NOT NULL UNIQUE,
    descrizione VARCHAR(255),
    categoria   VARCHAR(50) NOT NULL,
    prezzo      NUMERIC(10, 2) NOT NULL CHECK (prezzo > 0),
    quantita    INTEGER NOT NULL CHECK (quantita >= 0)
);

CREATE TABLE vendite (
    id          SERIAL PRIMARY KEY,
    prodotto_id INTEGER NOT NULL REFERENCES prodotti (id),
    quantita    INTEGER NOT NULL CHECK (quantita > 0),
    data        DATE NOT NULL
);

INSERT INTO prodotti (nome, descrizione, categoria, prezzo, quantita) VALUES
    ('Tastiera', 'Tastiera meccanica USB, layout italiano', 'Periferiche', 29.99, 50),
    ('Mouse', 'Mouse ottico wireless, 1600 DPI', 'Periferiche', 19.99, 120),
    ('Monitor', 'Monitor 27 pollici QHD, HDMI e DisplayPort', 'Video', 249.99, 30),
    ('Cuffie', 'Cuffie over-ear con cavo jack 3.5 mm', 'Audio', 49.99, 80),
    ('Webcam', 'Webcam Full HD con microfono integrato', 'Video', 39.99, 60),
    ('SSD', 'SSD NVMe M.2 da 1 TB', 'Archiviazione', 89.99, 15),
    ('Cavo d''antenna', 'Cavo coassiale da 3 metri', 'Cavi e adattatori', 7.50, 200),
    ('Stampante', 'Stampante laser monocromatica, Wi-Fi', 'Stampa', 129.00, 8),
    ('Tappetino per mouse', 'Tappetino in tessuto, 30 x 25 cm', 'Periferiche', 9.90, 75),
    ('Microfono', 'Microfono USB a condensatore con treppiede', 'Audio', 59.00, 12),
    ('Router', 'Router Wi-Fi 6 dual band, 4 porte LAN', 'Rete', 74.90, 25),
    ('Hub USB', 'Hub USB-C con 4 porte USB 3.0', 'Cavi e adattatori', 24.50, 0);

INSERT INTO vendite (prodotto_id, quantita, data) VALUES
    (1, 2, '2026-12-18'),
    (2, 3, '2026-12-18'),
    (6, 1, '2026-12-19'),
    (4, 1, '2026-12-21'),
    (2, 1, '2026-12-22'),
    (9, 2, '2026-12-22'),
    (3, 1, '2026-12-23'),
    (5, 1, '2026-12-23');
