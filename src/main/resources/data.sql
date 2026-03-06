INSERT INTO users(name) VALUES ('Danna');
INSERT INTO users(name) VALUES ('Mafe');

INSERT INTO flights (origin, destination, departure_date, arrival_date)
VALUES ('Bogota', 'Cartagena', '2026-10-08 12:23:00', '2026-10-08 01:23:00');
INSERT INTO flights (origin, destination, departure_date, arrival_date)
VALUES ('Cali', 'Rio de Janeiro', '2026-08-14 12:30:00', '2026-08-14 04:30:00');

INSERT INTO tickets (seat_number, description, flight_id, user_id)
VALUES ('10A', 'Equipaje de bodega', 1, 1);
INSERT INTO tickets (seat_number, description, flight_id, user_id)
VALUES ('5A', 'Equipaje de mano', 2, 2);

INSERT INTO bookings (status_booking, ticket_id)
VALUES ('ON_TIME', 1);