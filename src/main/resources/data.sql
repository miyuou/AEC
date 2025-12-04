CREATE TABLE IF NOT EXISTS phone (
                                     id_phone BIGINT PRIMARY KEY AUTO_INCREMENT,
                                     model VARCHAR(255),
                                     color VARCHAR(255),
                                     imei VARCHAR(255) UNIQUE,
                                     price DOUBLE PRECISION
);

INSERT INTO PHONE (MODEL, COLOR, IMEI, PRICE) VALUES
                                                  ('iPhone 13', 'Black', '123456789012345', 999.99),
                                                  ('Samsung S21', 'White', '234567890123456', 899.99),
                                                  ('Google Pixel 6', 'Blue', '345678901234567', 799.99),
                                                  ('OnePlus 9', 'Gray', '456789012345678', 699.99);