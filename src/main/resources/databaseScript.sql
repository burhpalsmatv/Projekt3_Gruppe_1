DROP
    DATABASE IF EXISTS projekt3_gruppe_1_db;
CREATE
    DATABASE projekt3_gruppe_1_db;
use
    projekt3_gruppe_1_db;

CREATE TABLE car
(

    vin       int UNIQUE PRIMARY KEY,
    brand     VARCHAR(50),
    model     VARCHAR(50),
    color     VARCHAR(50),
    available BOOL,
    damaged   BOOL

);

CREATE TABLE user
(

    userId   INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role     VARCHAR(50)

);

CREATE TABLE client
(

    clientId  INT AUTO_INCREMENT PRIMARY KEY,
    mail      VARCHAR(100) NOT NULL,
    firstName VARCHAR(50)  NOT NULL,
    lastName  VARCHAR(50)  NOT NULL,
    address   VARCHAR(150) NOT NULL,
    phoneNo   VARCHAR(50)  NOT NULL,
    cprNo     VARCHAR(10)  NOT NULL

);

CREATE TABLE conditionRep
(

    conditionRepId INT AUTO_INCREMENT PRIMARY KEY,
    clientId       INT      NOT NULL,
    userId         INT      NOT NULL,
    vin            INT      NOT NULL,
    priceOfDamages FLOAT,
    fdm            boolean,
    creationDate   DATETIME NOT NULL,
    inspectionDate DATE     NOT NULL,
    completionDate DATE,

    CONSTRAINT fk_clientId
        FOREIGN KEY (clientId)
            REFERENCES client (clientId),

    CONSTRAINT fk_userId
        FOREIGN KEY (userId)
            REFERENCES user (userId),

    CONSTRAINT fk_vin
        FOREIGN KEY (vin)
            REFERENCES car (vin)

);

CREATE TABLE agreement
(
    agreementId     INT AUTO_INCREMENT PRIMARY KEY,
    clientId        INT  NOT NULL,
    vin             INT  NOT NULL,
    sum             FLOAT,
    loanPeriodStart DATE NOT NULL,
    loanPeriodEnd   DATE NOT NULL,
    isActive        BOOLEAN DEFAULT TRUE,

    CONSTRAINT fk_agreement_client
        FOREIGN KEY (clientId)
            REFERENCES client (clientId),

    CONSTRAINT fk_agreement_car
        FOREIGN KEY (vin)
            REFERENCES car (vin)
);


CREATE TABLE damage
(

    damageId INT AUTO_INCREMENT PRIMARY KEY,
    title    VARCHAR(100)
);

CREATE TABLE carDamage
(

    vin            INT NOT NULL,
    conditionRepId INT NOT NULL,
    damageId       INT NOT NULL,
    active         BOOL,
    comment        VARCHAR(1000),

    CONSTRAINT fk_vin3
        FOREIGN KEY (vin)
            REFERENCES car (vin),

    CONSTRAINT fk_conditionRepId
        FOREIGN KEY (conditionRepId)
            REFERENCES conditionRep (conditionRepId),

    CONSTRAINT fk_damageId
        FOREIGN KEY (damageId)
            REFERENCES damage (damageId)

);

CREATE TABLE invoice AS
SELECT client.clientId,
       car.vin,
       agreement.agreementId,
       agreement.loanPeriodStart,
       agreement.loanPeriodEnd
FROM client,
     car,
     agreement
WHERE client.clientId = client.clientId
  AND car.vin = car.vin
  AND agreement.agreementId = agreement.agreementId
  AND agreement.loanPeriodStart = agreement.loanPeriodStart
  AND agreement.loanPeriodEnd = agreement.loanPeriodEnd;

ALTER TABLE invoice
    ADD invoiceId INT AUTO_INCREMENT PRIMARY KEY,
    ADD mileage   FLOAT,
    ADD sum       FLOAT,
    ADD isPaid    BOOL;

INSERT INTO car (vin, brand, model, color, available, damaged)
VALUES
    (1, 'Citroën', 'C3 Impress 83 HK', 'Hvid', TRUE, FALSE),
    (2, 'Citroën', 'C3 VTR Sport 83 HK', 'Rød', TRUE, FALSE),
    (3, 'Citroën', 'C3 Aircross Impress 110 HK', 'Grå', TRUE, FALSE),
    (4, 'Fiat', '500 Vita Comfort 70 HK', 'Mintgrøn', TRUE, FALSE),
    (5, 'Fiat', '500C Connect 70 HK', 'Sort', TRUE, FALSE),
    (6, 'Fiat', '500 Bellavita Cabriolet 70 HK', 'Beige', TRUE, FALSE),
    (7, 'Mitsubishi', 'Space Star Invite+ 71 HK', 'Sølv', TRUE, FALSE),
    (8, 'Mitsubishi', 'Space Star Cosmic 71 HK', 'Blå', TRUE, FALSE),
    (9, 'Opel', 'Corsa Life Pack', 'Hvid', TRUE, FALSE),
    (10, 'Opel', 'Corsa GS 100 HK', 'Sort', TRUE, FALSE),
    (11, 'Renault', 'Clio Zen 90 HK', 'Orange', TRUE, FALSE),
    (12, 'Renault', 'Captur Zen TCe 90', 'Mørkegrå', TRUE, FALSE),
    (13, 'Peugeot', '208 Allure+ 100 HK', 'Gul', TRUE, FALSE),
    (14, 'Peugeot', '208 Allure Pack 100 HK Aut.', 'Blå', TRUE, FALSE),
    (15, 'Peugeot', '2008 Allure 100 HK', 'Grå', TRUE, FALSE),
    (16, 'Peugeot', '308 SW Allure Pack 130 HK Diesel', 'Sort', TRUE, FALSE),
    (17, 'Peugeot', '3008 Allure Pack 130 HK', 'Hvid', TRUE, FALSE),
    (18, 'Peugeot', 'Traveller Business Diesel', 'Sølv', TRUE, FALSE),
    (19, 'Fiat', '500e Icon Pack 118 HK', 'Mintgrøn', TRUE, FALSE),
    (20, 'Fiat', '500e Cabriolet La Prima 118 HK', 'Rosaguld', TRUE, FALSE),
    (21, 'Peugeot', 'e-2008 Allure Pack 136 HK', 'Blå', TRUE, FALSE),
    (22, 'Peugeot', 'e-2008 GT', 'Grå', TRUE, FALSE),
    (23, 'Peugeot', 'e-3008 GT 210 HK', 'Sort', TRUE, FALSE),
    (24, 'Opel', 'Corsa Electric Ultimate 50 kWh', 'Gul', TRUE, FALSE),
    (25, 'Leapmotor', 'B03X Design 53 kWh', 'Hvid', TRUE, FALSE),
    (26, 'Leapmotor', 'B10 Design 67,1 kWh', 'Grøn', TRUE, FALSE),
    (27, 'Citroën', 'C5 Aircross Prestige 225 HK PHEV', 'Mørkeblå', TRUE, FALSE),
    (28, 'Polestar', '2 Long Range Single Motor', 'Snow', TRUE, FALSE),
    (29, 'Polestar', '2 Long Range Dual Motor Plus', 'Thunder', TRUE, FALSE),
    (30, 'Jeep', 'Avenger Longitude 54 kWh', 'Rød', TRUE, FALSE),
    (31, 'Maxus', 'Euniq6 70 kWh', 'Hvid', TRUE, FALSE),
    (32, 'Hongqi', 'EHS9 Comfort 99 kWh', 'Sort', TRUE, FALSE);

INSERT INTO client (mail, firstName, lastName, address, phoneNo, cprNo)
VALUES ('mette.hansen@gmail.com', 'Mette', 'Hansen', 'Nørrebrogade 112, 3. th, 2200 København N', '28451973',
        '1403891234'),
       ('lars.pedersen@hotmail.com', 'Lars', 'Pedersen', 'Vesterbrogade 45, 1. tv, 1620 København V', '31927405',
        '2207751457'),
       ('sofie.nielsen@outlook.dk', 'Sofie', 'Nielsen', 'Roskildevej 230, 2500 Valby', '42186390', '0911982346'),
       ('ahmed.ali@gmail.com', 'Ahmed', 'Ali', 'Brøndby Strand 18, 4. mf, 2660 Brøndby Strand', '50273814',
        '3001941127'),
       ('camilla.larsen@yahoo.dk', 'Camilla', 'Larsen', 'Strandvejen 87, 2900 Hellerup', '26649102', '1708862468'),
       ('jonas.christensen@gmail.com', 'Jonas', 'Christensen', 'Hovedgaden 12, 4000 Roskilde', '61530287',
        '0502001359'),
       ('ida.andersen@hotmail.com', 'Ida', 'Andersen', 'Østerbrogade 66, 2. th, 2100 København Ø', '22918476',
        '2312972582'),
       ('mikkel.jensen@gmail.com', 'Mikkel', 'Jensen', 'Køgevej 154, 2630 Taastrup', '40357261', '1106801613'),
       ('fatima.yilmaz@outlook.dk', 'Fatima', 'Yilmaz', 'Ishøj Strandvej 9, 2635 Ishøj', '53814920', '2804992744'),
       ('peter.moeller@gmail.com', 'Peter', 'Møller', 'Lyngbyvej 301, 2800 Kongens Lyngby', '30472658', '0310681891');

INSERT INTO user (username, password, role)
VALUES ('admin', 'admin', 'admin'),
       ('data', '1234', 'data'),
       ('forretning', '1234', 'business'),
       ('skade', '1234', 'damage'),
       ('demo', 'demo', 'admin');

INSERT INTO damage (title)
VALUES ('Ukategoriseret skade'),
       ('Lys og lygter'),
       ('Bremser'),
       ('Dæk og hjul'),
       ('Undervogn, styretøj og chassis'),
       ('Udsyn og ruder');
