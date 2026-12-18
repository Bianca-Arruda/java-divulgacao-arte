DROP TABLE IF EXISTS ObrasMostradas;
DROP TABLE IF EXISTS ObrasArtePinturas;
DROP TABLE IF EXISTS ObrasArteEsculturas;
DROP TABLE IF EXISTS ObrasArte;
DROP TABLE IF EXISTS Patrocinadores;
DROP TABLE IF EXISTS MostrasArtísticas;

CREATE TABLE ObrasArte (
    Título VARCHAR(100) NOT NULL PRIMARY KEY,
    Ano INT NOT NULL,
    Autor VARCHAR(50) NOT NULL,
    Modernista BIT(1) NOT NULL,
    Uf INT NOT NULL) ;

CREATE TABLE ObrasArtePinturas (
    Técnica INT NOT NULL,
    Suporte INT NOT NULL,
    ObraArteId VARCHAR(100) NOT NULL,
    FOREIGN KEY (ObraArteId) REFERENCES ObrasArte(Título));
 
CREATE TABLE ObrasArteEsculturas (
    Material INT NOT NULL,
    Peso Double,
    ObraArteId VARCHAR(100) NOT NULL,
    FOREIGN KEY (ObraArteId) REFERENCES ObrasArte(Título));

CREATE TABLE Patrocinadores (
    Nome VARCHAR(50) NOT NULL PRIMARY KEY,
    TipoPatrocinador INT NOT NULL,
    Valor Double NOT NULL);

 CREATE TABLE MostrasArtísticas (
    Sequencial INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    VáriosArtistas BIT(1) NOT NULL,
    VáriosTiposObras BIT(1) NOT NULL);
 
CREATE TABLE ObrasMostradas (
    Sequencial INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    MostraArtísticaId INT NOT NULL,
    ObraArteId VARCHAR(100) NOT NULL,
    FOREIGN KEY (MostraArtísticaId) REFERENCES MostrasArtísticas(Sequencial),
    FOREIGN KEY (ObraArteId) REFERENCES ObrasArte(Título));
