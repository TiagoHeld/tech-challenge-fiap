CREATE TABLE users (
        id BIGINT NOT NULL AUTO_INCREMENT,
        name VARCHAR(100) NOT NULL,
        email VARCHAR(80) NOT NULL UNIQUE,
        login VARCHAR(80) NOT NULL UNIQUE,
        password VARCHAR(255) NOT NULL,
        user_type VARCHAR(20) NOT NULL,
        last_update_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
            ON UPDATE CURRENT_TIMESTAMP,
        street VARCHAR(150) NOT NULL,
        number VARCHAR(15),
        city VARCHAR(100) NOT NULL,
        neighborhood VARCHAR(100) NOT NULL,
        state CHAR(2),
        zip_code VARCHAR(9) NOT NULL,
        PRIMARY KEY (id)
);