Create DATABASE Warehouse;


CREATE TABLE Product
(
    id       BIGSERIAL primary key,
    name     varchar(50),
    price    DECIMAL(5, 2),
    quantity INTEGER
);
CREATE TABLE Supplier
(
    id           BIGSERIAL primary key,
    company_name varchar(100),
    phone        varchar(20)
);


DROP TABLE product;
DROP TABLE Supplier;
