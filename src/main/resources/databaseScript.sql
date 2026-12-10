DROP
    DATABASE IF EXISTS projekt3_gruppe_1_db;
CREATE
    DATABASE projekt3_gruppe_1_db;
use
    projekt3_gruppe_1_db;

CREATE TABLE car
(

    vehicleNo   int AUTO_INCREMENT PRIMARY KEY,
    vin         INTEGER UNIQUE,
    brand       VARCHAR(50),
    model       VARCHAR(50),
    color       VARCHAR(50),
    steelPrice  FLOAT,
    registryFee FLOAT,
    co2Emission FLOAT,
    available   BOOL,
    damaged     BOOL

);

CREATE TABLE user
(

    userId   INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    role     VARCHAR(50)

);

CREATE TABLE client
(

    clientId  INT AUTO_INCREMENT PRIMARY KEY,
    mail      VARCHAR(100) NOT NULL,
    firstName VARCHAR(50)  NOT NULL,
    lastName  VARCHAR(50)  NOT NULL,
    adress    VARCHAR(150) NOT NULL,
    phoneNo   VARCHAR(50)  NOT NULL,
    cprNo     VARCHAR(50)  NOT NULL

);

CREATE TABLE conditionRep
(

    conditionRepId INT AUTO_INCREMENT PRIMARY KEY,
    clientId       INT NOT NULL,
    userId         INT NOT NULL,
    vehicleNo      INT NOT NULL,
    vin            INT NOT NULL,
    FDM            boolean,

    CONSTRAINT fk_clientId
        FOREIGN KEY (clientId)
            REFERENCES client (clientId),

    CONSTRAINT fk_userId
        FOREIGN KEY (userId)
            REFERENCES user (userId),

    CONSTRAINT fk_vehicleNo
        FOREIGN KEY (vehicleNo)
            REFERENCES car (vehicleNo),

    CONSTRAINT fk_vin
        FOREIGN KEY (vin)
            REFERENCES car (vin)

);

CREATE TABLE invoice
(

    invoiceId       INT AUTO_INCREMENT PRIMARY KEY,
    clientId        INT  NOT NULL,
    vehicleNo       INT  NOT NULL,
    vin             INT  NOT NULL,
    loanPeriodStart date NOT NULL,
    loanPeriodEnd   date NOT NULL,
    mileage         FLOAT,
    sum             FLOAT,
    isPaid          BOOL,

    CONSTRAINT fk_clientId2
        FOREIGN KEY (clientId)
            REFERENCES client (clientId),

    CONSTRAINT fk_vehicleNo2
        FOREIGN KEY (vehicleNo)
            REFERENCES car (vehicleNo),

    CONSTRAINT fk_vin2
        FOREIGN KEY (vin)
            REFERENCES car (vin)

);

CREATE TABLE agreement
(
    agreementId     INT AUTO_INCREMENT PRIMARY KEY,
    clientId        INT  NOT NULL,
    vehicleNo       INT  NOT NULL,
    vin             INT  NOT NULL,
    loanPeriodStart DATE NOT NULL,
    loanPeriodEnd   DATE NOT NULL,
    isActive        BOOLEAN DEFAULT TRUE,

    CONSTRAINT fk_agreement_client
        FOREIGN KEY (clientId)
            REFERENCES client (clientId),

    CONSTRAINT fk_agreement_car
        FOREIGN KEY (vehicleNo)
            REFERENCES car (vehicleNo)
);


CREATE TABLE damage
(

    damageId INT AUTO_INCREMENT PRIMARY KEY,
    title    VARCHAR(100),
    price    FLOAT

);

CREATE TABLE carDamage
(

    vehicleNo      INT NOT NULL,
    conditionRepId INT NOT NULL,
    damageId       INT NOT NULL,
    active         BOOL,
    comment        VARCHAR(1000),

    CONSTRAINT fk_vehicleNo3
        FOREIGN KEY (vehicleNo)
            REFERENCES car (vehicleNo),

    CONSTRAINT fk_conditionRepId
        FOREIGN KEY (conditionRepId)
            REFERENCES conditionRep (conditionRepId),

    CONSTRAINT fk_damageId
        FOREIGN KEY (damageId)
            REFERENCES damage (damageId)

);


INSERT INTO car (vin, brand, model, color, steelPrice, registryFee, co2Emission, available)
VALUES (001, 'lightning mcqueen', 'pit cup racer', 'red', 100000, 500, 12000, TRUE);

INSERT INTO car (vin, brand, model, color, steelPrice, registryFee, co2Emission, available)
VALUES (002, 'Ronny ræs', 'pit cup racer', 'green', 90000, 450, 21000, TRUE),
       (003, 'Tesla', 'x', 'blå', 90000, 450, 21000, FALSE),
       (004, 'Tesla2', 'x', 'blå', 90000, 450, 21000, FALSE),
       (005, 'Tesla3', 'x', 'rød', 90000, 450, 21000, FALSE),
       (006, 'Tesla4', 'x', 'grøn', 90000, 450, 21000, FALSE),
       (007, 'Tesla5', 'x', 'pink', 90000, 450, 21000, FALSE),
       (008, 'Tesla6', 'x', 'babyblå', 90000, 450, 21000, FALSE);


INSERT INTO user (username, password, role)
VALUES ('admin', 'admin', 'admin'),
       ('batman', '1234', 'admin'),
       ('data', '1234', 'data'),
       ('forretning', '1234', 'business'),
       ('skade', '1234', 'damage'),
       ('demo', 'demo', 'admin');

INSERT INTO client (mail, firstName, lastName, adress, phoneNo, cprNo)
VALUES ('saul.emma@gmail.com', 'Emma', 'Saul', 'byen 2', '123456789', '00000001');

INSERT INTO damage (title)
VALUES ('Ukategoriseret skade'),
       ('Lys og lygter'),
       ('Bremser'),
       ('Dæk og hjul'),
       ('Undervogn, styretøj og chassis'),
       ('Udsyn og ruder');
INSERT INTO invoice(clientId, vehicleNo, vin, loanPeriodStart, loanPeriodEnd, mileage, sum, isPaid)
VALUES (1, 1, 1, '2026-12-07', '2026-12-12', 500, 1000, FALSE);

INSERT INTO agreement(clientId, vehicleNo, vin, loanPeriodStart, loanPeriodEnd, isActive)
VALUES (1, 1, 1, '2026-12-07', '2026-12-12', TRUE),
       (1, 2, 2, '2026-12-07', '2026-12-12', TRUE);