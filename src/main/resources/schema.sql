CREATE TABLE IF NOT EXISTS receta (
                                      id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                      nombre VARCHAR(150) NOT NULL,
                                      descripcion TEXT,
                                      creador VARCHAR(100),
                                      creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
