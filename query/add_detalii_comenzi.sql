-- Comanda 1: Cost total 450.00 (Distribuitor 1)
INSERT INTO Detalii_Comenzi (id_comanda, id_medicament, id_producator, cantitate, pret_unitar)
VALUES
(1, 1, 1, 25, 10.00),  -- 25 bucăți Medicament 1 (Paracetamol) @ 10.00
(1, 2, 2, 10, 15.00),  -- 10 bucăți Medicament 2 (Ibuprofen) @ 15.00
(1, 3, 3, 15, 10.00);  -- 15 bucăți Medicament 3 (Aspirină) @ 10.00

-- Comanda 2: Cost total 320.50 (Distribuitor 2)
INSERT INTO Detalii_Comenzi (id_comanda, id_medicament, id_producator, cantitate, pret_unitar)
VALUES
(2, 1, 1, 10, 10.00),  -- 10 bucăți Medicament 1 (Paracetamol) @ 10.00
(2, 4, 4, 5, 20.00),   -- 5 bucăți Medicament 4 (Amoxicilină) @ 20.00
(2, 5, 5, 5, 15.10);   -- 5 bucăți Medicament 5 (Ciprofloxacină) @ 15.10

-- Comanda 3: Cost total 540.00 (Distribuitor 3)
INSERT INTO Detalii_Comenzi (id_comanda, id_medicament, id_producator, cantitate, pret_unitar)
VALUES
(3, 2, 2, 15, 15.00),  -- 15 bucăți Medicament 2 (Ibuprofen) @ 15.00
(3, 6, 6, 30, 18.00);  -- 30 bucăți Medicament 6 (Paracetamol cu Codeină) @ 18.00

-- Comanda 4: Cost total 650.75 (Distribuitor 4)
INSERT INTO Detalii_Comenzi (id_comanda, id_medicament, id_producator, cantitate, pret_unitar)
VALUES
(4, 3, 3, 10, 10.00),  -- 10 bucăți Medicament 3 (Aspirină) @ 10.00
(4, 5, 5, 15, 15.50),  -- 15 bucăți Medicament 5 (Ciprofloxacină) @ 15.50
(4, 7, 3, 5, 25.00);   -- 5 bucăți Medicament 7 (Antibiotic X) @ 25.00

-- Comanda 5: Cost total 290.20 (Distribuitor 5)
INSERT INTO Detalii_Comenzi (id_comanda, id_medicament, id_producator, cantitate, pret_unitar)
VALUES
(5, 8, 2, 20, 10.00),  -- 20 bucăți Medicament 8 (Paracetamol) @ 10.00
(5, 9, 4, 5, 12.04);   -- 5 bucăți Medicament 9 (Ibuprofen) @ 12.04

-- Comanda 6: Cost total 750.00 (Distribuitor 6)
INSERT INTO Detalii_Comenzi (id_comanda, id_medicament, id_producator, cantitate, pret_unitar)
VALUES
(6, 4, 4, 20, 20.00),  -- 20 bucăți Medicament 4 (Amoxicilină) @ 20.00
(6, 2, 2, 25, 15.00),  -- 25 bucăți Medicament 2 (Ibuprofen) @ 15.00
(6, 6, 6, 10, 18.00);  -- 10 bucăți Medicament 6 (Paracetamol cu Codeină) @ 18.00
