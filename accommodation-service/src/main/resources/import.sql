-- ==========================================
-- 1. LOKACIJE
-- ==========================================
INSERT INTO addresses (city, zip_code, street_address) VALUES ('Tara', '31250', 'Zaovinsko jezero bb'); -- ID 1
INSERT INTO addresses (city, zip_code, street_address) VALUES ('Tara', '31250', 'Mitrovac na Tari 12'); -- ID 2 (Nova adresa za šator)
INSERT INTO addresses (city, zip_code, street_address) VALUES ('Stara Planina', '19353', 'Crni Vrh 42 (Eco Zona)'); -- ID 3
INSERT INTO addresses (city, zip_code, street_address) VALUES ('Fruška Gora', '21208', 'Šumska staza 7'); -- ID 4
INSERT INTO addresses (city, zip_code, street_address) VALUES ('Uvac', '31320', 'Kanjon beloglavog supa 1'); -- ID 5

-- ==========================================
-- 2. EKOLOŠKI SADRŽAJI (Facilities)
-- ==========================================
INSERT INTO facilities (name, extra_cost) VALUES ('Napajanje 100% solarnim panelima', 0.0);
INSERT INTO facilities (name, extra_cost) VALUES ('Iznajmljivanje električnih bicikala', 15.0);
INSERT INTO facilities (name, extra_cost) VALUES ('Pristup organskoj bašti i kompostu', 0.0);
INSERT INTO facilities (name, extra_cost) VALUES ('Brzi punjač za električna vozila', 10.0);
INSERT INTO facilities (name, extra_cost) VALUES ('Prirodni bio-bazen (bez hlora)', 25.0);
INSERT INTO facilities (name, extra_cost) VALUES ('Zero-waste set dobrodošlice', 5.0);

-- ==========================================
-- 3. SMEŠTAJNE JEDINICE (Units)
-- ==========================================
-- ID 1: Tara
INSERT INTO units (name, unit_type, base_price_per_night, address_id) VALUES ('Drvena koliba na jezeru', 'KOLIBA', 85.0, 1);
-- ID 2: Tara Glamping
INSERT INTO units (name, unit_type, base_price_per_night, address_id) VALUES ('Glamping šator pod zvezdama', 'SATOR', 55.0, 2);
-- ID 3: Stara Planina
INSERT INTO units (name, unit_type, base_price_per_night, address_id) VALUES ('Planinska Eco-Lodge kuća', 'KOLIBA', 120.0, 3);
-- ID 4: Fruška Gora
INSERT INTO units (name, unit_type, base_price_per_night, address_id) VALUES ('Zemunica u šumi (Hobbit house)', 'BUNGALOV', 75.0, 4);
-- ID 5: Uvac
INSERT INTO units (name, unit_type, base_price_per_night, address_id) VALUES ('Off-grid kućica na litici', 'KUCICA_NA_DRVETU', 95.0, 5);

-- ==========================================
-- 4. POVEZIVANJE SMEŠTAJA I SADRŽAJA
-- ==========================================
-- Koliba na Tari (ID 1) ima: Solare (1), E-bicikle (2), Zero-waste (6)
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (1, 1);
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (1, 2);
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (1, 6);

-- Glamping šator (ID 2) ima: Solare (1), Baštu (3)
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (2, 1);
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (2, 3);

-- Eco-Lodge (ID 3) ima: Solare (1), EV Punjač (4), Bio-bazen (5)
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (3, 1);
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (3, 4);
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (3, 5);

-- Zemunica (ID 4) ima: Baštu (3), E-bicikle (2)
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (4, 3);
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (4, 2);

-- Off-grid na Uvcu (ID 5) ima: Solare (1), Zero-waste (6)
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (5, 1);
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (5, 6);

-- ==========================================
-- 5. SEZONSKE CENE (Price Tiers)
-- ==========================================
INSERT INTO price_tiers (name, multiplier, start_date, end_date, unit_id) VALUES ('Letnja sezona', 1.3, '2026-06-01', '2026-08-31', 1);
INSERT INTO price_tiers (name, multiplier, start_date, end_date, unit_id) VALUES ('Zimska ski sezona', 1.5, '2026-12-01', '2027-02-28', 3);
INSERT INTO price_tiers (name, multiplier, start_date, end_date, unit_id) VALUES ('Prolećni praznici', 1.2, '2026-04-25', '2026-05-05', 4);

-- ==========================================
-- 6. KALENDAR DOSTUPNOSTI (Blokirani datumi)
-- ==========================================
INSERT INTO availability_calendar (start_date, end_date, reason, unit_id) VALUES ('2026-04-01', '2026-04-05', 'Redovno prolećno eco-čišćenje šatora', 2);
INSERT INTO availability_calendar (start_date, end_date, reason, unit_id) VALUES ('2026-05-10', '2026-05-12', 'Godišnja inspekcija solarnih panela', 5);