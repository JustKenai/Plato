CREATE TABLE plato (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       nombre VARCHAR(100) NOT NULL,
                       descripcion VARCHAR(255) NOT NULL,
                       precio DOUBLE NOT NULL,
                       disponible BOOLEAN NOT NULL DEFAULT TRUE
);
