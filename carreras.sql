CREATE DATABASE carreras;

CREATE TABLE piloto (
    pilo_id_piloto SERIAL PRIMARY KEY,
    pilo_nombre VARCHAR(50),
    pilo_paterno VARCHAR(150),
    pilo_materno VARCHAR(150)
);

INSERT INTO PILOTO (pilo_nombre, pilo_paterno, pilo_materno) VALUES 
('Max', 'Verstappen', null), ('Isack', 'Hadjar', null),
('Lewis', 'Hamilton', null), ('Charles', 'Leclerc', null),
('Lando', 'Norris', null), ('Oscar', 'Piastri', null),
('George', 'Russell', null), ('Andrea Kimi', 'Antonelli', null),
('Sergio', 'Pérez', null), ('Valtteri', 'Bottas', null), 
('Carlos', 'Sainz', null), ('Alexander', 'Albon', null), 
('Esteban', 'Ocon', null), ('Ollie', 'Bearman', null), 
('Liam', 'Lawson', null), ('Arvid', 'Lindblad', null),
('Fernando', 'Alonso', null), ('Gabriel', 'Bortoleto', null);
