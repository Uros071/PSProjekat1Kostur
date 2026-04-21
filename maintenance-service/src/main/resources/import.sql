-- Dodajemo 3 različita radnika
INSERT INTO workers (first_name, last_name, specialty) VALUES ('Nikola', 'Nikolić', 'Solar Expert');
INSERT INTO workers (first_name, last_name, specialty) VALUES ('Jelena', 'Jovanović', 'Eco-Vodoinstalater');
INSERT INTO workers (first_name, last_name, specialty) VALUES ('Marko', 'Marković', 'Održavanje bazena');

-- Dodajemo 4 vrste zadataka u katalog
INSERT INTO maintenance_tasks (task_name, estimated_duration_hours) VALUES ('Godišnji servis solarnih panela', 4);
INSERT INTO maintenance_tasks (task_name, estimated_duration_hours) VALUES ('Čišćenje bio-filtera', 2);
INSERT INTO maintenance_tasks (task_name, estimated_duration_hours) VALUES ('Popravka cevi', 3);
INSERT INTO maintenance_tasks (task_name, estimated_duration_hours) VALUES ('Zamena zero-waste setova', 1);

-- Pravimo 2 radna naloga u toku (Za Unit 1 i Unit 3 iz prvog modula)
INSERT INTO work_orders (unit_id, worker_id, task_id, status, scheduled_for) VALUES (1, 1, 1, 'PENDING', '2026-04-10T10:00:00');
INSERT INTO work_orders (unit_id, worker_id, task_id, status, scheduled_for) VALUES (3, 2, 3, 'IN_PROGRESS', '2026-03-25T09:00:00');

-- Pravimo 2 arhivska loga unapred da bismo odmah mogli da testiramo GET filtriranje
INSERT INTO maintenance_logs (unit_id, task_description, worker_name, completed_at, notes) VALUES (1, 'Popravka prozora', 'Petar Petrović', '2026-01-15T12:00:00', 'Stavljeno duplo eko staklo.');
INSERT INTO maintenance_logs (unit_id, task_description, worker_name, completed_at, notes) VALUES (1, 'Provera grejanja', 'Nikola Nikolić', '2026-02-10T14:00:00', 'Sve radi savršeno.');