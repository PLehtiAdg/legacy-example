DROP TABLE IF EXISTS bestand;
DROP TABLE IF EXISTS artikel;
DROP TABLE IF EXISTS filiale;
DROP TABLE IF EXISTS benutzer;

CREATE TABLE filiale (
    id          BIGINT       NOT NULL PRIMARY KEY,
    filial_nr   INT          NOT NULL,
    name        VARCHAR(100) NOT NULL,
    strasse     VARCHAR(100),
    plz         VARCHAR(5),
    ort         VARCHAR(100),
    telefon     VARCHAR(30)
);

CREATE TABLE artikel (
    id               BIGINT        NOT NULL PRIMARY KEY,
    pzn              VARCHAR(8)    NOT NULL,
    name             VARCHAR(200)  NOT NULL,
    wirkstoff        VARCHAR(200),
    staerke          VARCHAR(50),
    darreichungsform VARCHAR(100),
    packungsgroesse  VARCHAR(50),
    normgroesse      VARCHAR(5),
    hersteller       VARCHAR(200),
    abgabestatus     VARCHAR(20),
    avp              DECIMAL(10, 2),
    kuehlartikel     BOOLEAN DEFAULT FALSE,
    CONSTRAINT uk_artikel_pzn UNIQUE (pzn)
);

CREATE TABLE bestand (
    id            BIGINT    NOT NULL AUTO_INCREMENT PRIMARY KEY,
    artikel_id    BIGINT    NOT NULL,
    filiale_id    BIGINT    NOT NULL,
    menge         INT       NOT NULL,
    reserviert    INT       NOT NULL DEFAULT 0,
    aktualisiert  TIMESTAMP,
    CONSTRAINT fk_bestand_artikel FOREIGN KEY (artikel_id) REFERENCES artikel (id),
    CONSTRAINT fk_bestand_filiale FOREIGN KEY (filiale_id) REFERENCES filiale (id)
);

CREATE TABLE benutzer (
    id            BIGINT       NOT NULL PRIMARY KEY,
    benutzername  VARCHAR(50)  NOT NULL,
    passwort      VARCHAR(64)  NOT NULL,
    name          VARCHAR(100),
    rolle         VARCHAR(20),
    aktiv         BOOLEAN DEFAULT TRUE,
    CONSTRAINT uk_benutzer_name UNIQUE (benutzername)
);
