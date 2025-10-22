CREATE TABLE IF NOT EXISTS Angajati (
	id_angajat SERIAL PRIMARY KEY,
	nume VARCHAR(50) NOT NULL, 
	prenume VARCHAR(50) NOT NULL, 
	username VARCHAR(50) NOT NULL UNIQUE,
	parola VARCHAR(100) NOT NULL,
	is_admin BOOLEAN NOT NULL,
	is_activ BOOLEAN NOT NULL,
	cnp NUMERIC(13) NOT NULL UNIQUE,
	sex CHAR(1) NOT NULL CHECK (sex IN ('m', 'f')),
	oras VARCHAR(50),
	strada VARCHAR(50),
	numar VARCHAR(5),
	telefon VARCHAR(10),
	CHECK (telefon ~ '^[0-9]+$'),
	data_nasterii DATE,
	data_angajarii DATE
);

CREATE TABLE IF NOT EXISTS Clienti (
    id_client SERIAL PRIMARY KEY,
	cod_client VARCHAR(20) UNIQUE,
    nume VARCHAR(50) NOT NULL,
    prenume VARCHAR(50) NOT NULL,                
    telefon VARCHAR(20) NOT NULL,                
    email VARCHAR(50) UNIQUE NOT NULL,           
    total_cheltuit DOUBLE PRECISION DEFAULT 0.0,    
    discount NUMERIC(5, 2) DEFAULT 0.0                        
);

CREATE TABLE IF NOT EXISTS Producatori (
    id_producator SERIAL PRIMARY KEY,
    nume VARCHAR(100) NOT NULL,
    telefon VARCHAR(15),
    email VARCHAR(100),
    tara VARCHAR(50),
    oras VARCHAR(50),
    strada VARCHAR(100),
    numar INT
);

CREATE TABLE IF NOT EXISTS Distribuitori (
    id_distribuitor SERIAL PRIMARY KEY,
    nume VARCHAR(100) NOT NULL,
    telefon VARCHAR(15),
    email VARCHAR(100),
    oras VARCHAR(50),
    strada VARCHAR(100),
    numar INT
);

CREATE TABLE IF NOT EXISTS Medicamente (
    id_medicament SERIAL PRIMARY KEY,
    nume VARCHAR(50) NOT NULL,
    substanta_activa VARCHAR(50) NOT NULL,
    forma VARCHAR(50),
    doza INT, 
    pret FLOAT NOT NULL,
    id_producator INT NOT NULL,
    FOREIGN KEY (id_producator) REFERENCES Producatori(id_producator)
);

CREATE TABLE IF NOT EXISTS Stocuri (
    id_stoc SERIAL PRIMARY KEY,
    id_medicament INT NOT NULL,
    id_distribuitor INT NOT NULL,
    cantitate INT NOT NULL,
    lot DATE NOT NULL,
    data_expirare DATE NOT NULL,
    FOREIGN KEY (id_medicament) REFERENCES Medicamente(id_medicament),
    FOREIGN KEY (id_distribuitor) REFERENCES Distribuitori(id_distribuitor)
);

CREATE TABLE IF NOT EXISTS Comenzi (
    id_comanda SERIAL PRIMARY KEY,
	id_angajat INT NOT NULL,
    id_distribuitor INT NOT NULL,
    data_comanda DATE NOT NULL,
    cost FLOAT NOT NULL,
    FOREIGN KEY (id_distribuitor) REFERENCES Distribuitori(id_distribuitor),
	FOREIGN KEY (id_angajat) REFERENCES Angajati(id_angajat)
);

CREATE TABLE IF NOT EXISTS Bonuri (
    id_bon SERIAL PRIMARY KEY,
	id_angajat INT NOT NULL,
	id_client INT,
    data_bon DATE,
    valoare FLOAT NOT NULL,
	FOREIGN KEY (id_angajat) REFERENCES Angajati(id_angajat),
	FOREIGN KEY (id_client) REFERENCES Clienti(id_client)
);

CREATE TABLE IF NOT EXISTS Detalii_Comenzi (
    id_comanda INT NOT NULL,
    id_medicament INT NOT NULL,
    id_producator INT NOT NULL,
    cantitate INT NOT NULL,
    pret_unitar FLOAT NOT NULL,
    PRIMARY KEY (id_comanda, id_medicament, id_producator),
    FOREIGN KEY (id_comanda) REFERENCES Comenzi(id_comanda),
    FOREIGN KEY (id_medicament) REFERENCES Medicamente(id_medicament),
    FOREIGN KEY (id_producator) REFERENCES Producatori(id_producator)
);

CREATE TABLE IF NOT EXISTS Detalii_Bonuri (
    id_bon INT NOT NULL,
    id_medicament INT NOT NULL,
    cantitate INT NOT NULL,
    pret_unitar FLOAT,
    PRIMARY KEY (id_bon, id_medicament),
    FOREIGN KEY (id_bon) REFERENCES Bonuri(id_bon),
    FOREIGN KEY (id_medicament) REFERENCES Medicamente(id_medicament)
);

