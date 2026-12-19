-- Car Dealership database for the Dealership API
DROP DATABASE IF EXISTS car_dealership;
CREATE DATABASE car_dealership;
USE car_dealership;

CREATE TABLE vehicles (
                          id            BIGINT AUTO_INCREMENT PRIMARY KEY,
                          vin           INT NOT NULL UNIQUE,
                          year          INT NOT NULL,
                          make          VARCHAR(50) NOT NULL,
                          model         VARCHAR(50) NOT NULL,
                          vehicle_type  VARCHAR(30) NOT NULL,
                          color         VARCHAR(30) NOT NULL,
                          odometer      INT NOT NULL,
                          price         DECIMAL(10, 2) NOT NULL
);

-- Sample inventory (from Sugar Rush Motors)
INSERT INTO vehicles (vin, year, make, model, vehicle_type, color, odometer, price) VALUES
                                                                                        (10112, 2015, 'Ford', 'Mustang', 'convertible', 'Red', 58210, 21995.00),
                                                                                        (10245, 2018, 'Chevrolet', 'Camaro', 'convertible', 'Yellow', 41377, 24500.00),
                                                                                        (10301, 2003, 'Honda', 'S2000', 'convertible', 'Pink', 61240, 24995.00),
                                                                                        (10419, 2019, 'Mazda', 'MX-5 Miata', 'convertible', 'Blue', 28903, 22750.00),
                                                                                        (10527, 1998, 'Toyota', 'Supra', 'coupe', 'Orange', 88412, 69995.00),
                                                                                        (10642, 1995, 'Mitsubishi', 'Eclipse', 'coupe', 'Green', 132875, 14995.00),
                                                                                        (10734, 1993, 'Mazda', 'RX-7', 'coupe', 'Purple', 102340, 34995.00),
                                                                                        (10815, 1970, 'Dodge', 'Charger R/T', 'coupe', 'Black', 94306, 79995.00),
                                                                                        (10939, 1999, 'Nissan', 'Skyline GT-R', 'coupe', 'Blue', 71558, 149995.00),
                                                                                        (11026, 2021, 'Jeep', 'Wrangler', 'SUV', 'Black', 19870, 36900.00),
                                                                                        (11153, 2017, 'Porsche', 'Boxster', 'convertible', 'Red', 35418, 44995.00),
                                                                                        (11272, 2022, 'Ford', 'F-150 Raptor', 'truck', 'Pink', 15730, 62995.00);