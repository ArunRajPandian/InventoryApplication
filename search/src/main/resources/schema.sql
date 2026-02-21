CREATE TABLE IF NOT EXISTS INVENTORY (
                           ID BIGINT PRIMARY KEY AUTO_INCREMENT,
                           NAME VARCHAR(255),
                           CATEGORY VARCHAR(255),
                           SUBCATEGORY VARCHAR(255),
                           MANUFACTURING_DATE DATE,
                           EXPIRY_DATE DATE,
                           SPECIFICATION VARCHAR(255),
                           PRICE DOUBLE,
                           STOCK INT,
                           MODEL VARCHAR(255),
                           SELLER VARCHAR(255),
                           LOCATION VARCHAR(255),
                           BRAND VARCHAR(255),
                           ACTIVE BOOLEAN
);