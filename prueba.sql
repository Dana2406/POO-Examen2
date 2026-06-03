-- Para descargar POSTGRESQL
-- https://www.postgresql.org/download/
-- En WINDOWS
-- Al instalar dejar la contraseña: fca.00
-- Después de instalar:
-- Variables de entorno -> PATH (Editar) = .;C:/Archivos Programa/Postgresql/17/bin
-- En MAC
-- brew install postgresql
-- brew services start postgresql     <- Para que inicie en automático en segundo plano.
-- echo 'export PATH="/opt/homebrew/opt/postgresql@16/bin:$PATH"' >> ~/.zshrc
-- source ~/.zshrc           <- Recarga la configuración de tu terminal actual:
-- psql --version            <- Corroborar que se instalo correctamente.
-- psql -U postgres          <- Para conectarse por primera vez.

-- Para descargar el DRIVER
-- https://jdbc.postgresql.org/download/
-- En LINUX o MAC
-- vim ~/.zshrc  <- Para version moderna  o  vim ~/.profile
-- export CLASSPATH="/Library/Java/Extensions/postgresql-42.2.18.jar:$CLASSPATH"
-- source ~/.zshrc    <- Para que se entere del cambio la terminal
-- ó
-- export CLASSPATH=$CLASSPATH:/Library/Java/Extensions/postgresql-42.2.18.jar
-- echo $CLASSPATH
-- En WINDOWS 
-- Agregar en Panel de Control -> Sistema y Seguridad -> Sistema -> Conf. Avanzada -> 
-- Variables de entorno -> Varables del sistema -> (SI no existe: Nueva) -> CLASSPATH y en valor poner: 
-- P.E.  C:/java/jars/postgresql-42.2.18.jar  o dentro de: C:/Users/username/java/jars/postgresql-42.2.18.jar

% psql -U postgres

CREATE DATABASE prueba;

\c prueba;

CREATE TABLE alumno (
	id_alumno SERIAL PRIMARY KEY,
	numero_cuenta VARCHAR(10) NOT NULL UNIQUE,
	nombre VARCHAR(50) NOT NULL,
	paterno VARCHAR(40) NULL,
	materno VARCHAR(40) NULL
);

\d alumno;

INSERT INTO alumno (numero_cuenta, nombre, paterno, materno) values 
('425061697', 'SIRCE YISEL', 'ALVARADO', 'ROJAS'),
('322328624', 'GETZEL URIEL', 'BAEZ', 'CHAVEZ'),
('321248242', 'CRISTIAN', 'CAMPOS', 'PALACIOS'),
('322278608', 'CESAR RICARDO', 'CEBALLOS', 'MAYA'),
('320050084', 'JUAN MANUEL', 'CRUZ', 'LOPEZ'),
('425074608', 'IKER JAIR', 'FLORES', 'CARMONA'),
('322311251', 'KARLA DANIELA', 'HERNANDEZ', 'VAZQUEZ'),
('322197538', 'EDUARDO NICOLAS', 'HERNANDEZ', 'GUTIERREZ'),
('322288601', 'NELLY L.', 'LEIJA', 'VARGAS');


