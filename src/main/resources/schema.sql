
CREATE TABLE IF NOT EXISTS composite_addresses (
                                                   id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                                   post_code VARCHAR(255) NOT NULL,
    county VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    street VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS parking_lots (
                                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                            parking_name VARCHAR(255) NOT NULL,
    address_id BIGINT NOT NULL,
    FOREIGN KEY (address_id) REFERENCES composite_addresses(id)
    );

CREATE TABLE IF NOT EXISTS parking_spots (
                                             id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                             occupied BOOLEAN NOT NULL DEFAULT FALSE,
                                             plot_name VARCHAR(255) NOT NULL,
    parking_lot_id BIGINT NOT NULL,
    FOREIGN KEY (parking_lot_id) REFERENCES parking_lots(id)
    );

CREATE TABLE IF NOT EXISTS reservation (
                                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                           number_plate VARCHAR(255) NOT NULL,
    start_time TIMESTAMP,
    end_time TIMESTAMP,
    parking_code VARCHAR(255) NOT NULL UNIQUE,
    parking_spot_id BIGINT NOT NULL,
    FOREIGN KEY (parking_spot_id) REFERENCES parking_spots(id)
    );

-- Kezdeti adatok
INSERT INTO composite_addresses (id, post_code, county, city, street) VALUES
    (1, '1234', 'BUDAPEST', 'Budapest', 'Fő utca 1');

INSERT INTO parking_lots (id, parking_name, address_id) VALUES
    (1, 'Main Parking Lot', 1);

INSERT INTO parking_spots (id, occupied, plot_name, parking_lot_id) VALUES
                                                                        (1, false, 'A1', 1),
                                                                        (2, false, 'A2', 1),
                                                                        (3, false, 'A3', 1),
                                                                        (4, false, 'B1', 1),
                                                                        (5, false, 'B2', 1);