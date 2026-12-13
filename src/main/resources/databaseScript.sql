DROP
    DATABASE IF EXISTS projekt3_gruppe_1_db;
CREATE
    DATABASE projekt3_gruppe_1_db;
use
    projekt3_gruppe_1_db;

CREATE TABLE car
(

    vin   int UNIQUE PRIMARY KEY,
    brand       VARCHAR(50),
    model       VARCHAR(50),
    color       VARCHAR(50),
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
    address    VARCHAR(150) NOT NULL,
    phoneNo   VARCHAR(50)  NOT NULL,
    cprNo     VARCHAR(10)  NOT NULL

);

CREATE TABLE conditionRep
(

    conditionRepId     INT AUTO_INCREMENT PRIMARY KEY,
    clientId  INT NOT NULL,
    userId    INT NOT NULL,
    vin       INT NOT NULL,
    priceOfDamages FLOAT,
    FDM boolean,
    creationDate DATETIME NOT NULL,
    inspectionDate DATE NOT NULL,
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

CREATE TABLE agreement (
                           agreementId INT AUTO_INCREMENT PRIMARY KEY,
                           clientId INT NOT NULL,
                           vin INT NOT NULL,
                           sum FLOAT,
                           loanPeriodStart DATE NOT NULL,
                           loanPeriodEnd   DATE NOT NULL,
                           isActive        BOOLEAN DEFAULT TRUE,

                           CONSTRAINT fk_agreement_client
                               FOREIGN KEY (clientId)
                                   REFERENCES client (clientId),

                           CONSTRAINT fk_agreement_car
                               FOREIGN KEY (vin)
                                   REFERENCES car(vin)
);


CREATE TABLE damage
(

    damageId INT AUTO_INCREMENT PRIMARY KEY,
    title    VARCHAR(100)
);

CREATE TABLE carDamage
(

    vin INT NOT NULL,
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
SELECT    client.clientId,
          car.vin,
          agreement.agreementId,
          agreement.loanPeriodStart,
          agreement.loanPeriodEnd
FROM
    client, car, agreement
WHERE
    client.clientId = client.clientId AND
    car.vin = car.vin AND
    agreement.agreementId = agreement.agreementId AND
    agreement.loanPeriodStart = agreement.loanPeriodStart AND
    agreement.loanPeriodEnd = agreement.loanPeriodEnd;

ALTER TABLE invoice
    ADD invoiceId INT AUTO_INCREMENT PRIMARY KEY,
    ADD mileage FLOAT,
    ADD sum FLOAT,
    ADD isPaid BOOL;

INSERT INTO car (vin, brand, model, color, available, damaged)
VALUES
    (1,'Volkswagen', 'Golf 8', 'Mørkeblå', TRUE, FALSE),
    (2,'Polestar', '2', 'Gråmetal', TRUE, FALSE),
    (3,'Toyota', 'Yaris', 'Rød', TRUE, FALSE),
    (4,'Kia', 'Niro Plug-in Hybrid', 'Hvid', TRUE, FALSE),
    (5,'Volvo', 'XC40', 'Sort', TRUE, FALSE),
    (6,'Peugeot', '308', 'Blå', TRUE, FALSE),
    (7,'BMW', 'i4', 'Mineralgrå', TRUE, FALSE),
    (8,'Ford', 'Kuga', 'Sølv', TRUE, FALSE),
    (9,'Hyundai', 'Ioniq 5', 'Lysegrå', TRUE, FALSE),
    (10,'Skoda', 'Octavia', 'Mørkegrøn', TRUE, FALSE),
    (11,'Renault', 'Zoe', 'Hvid', TRUE, FALSE),
    (12,'Fiat', '500e', 'Mintgrøn', TRUE, FALSE);

INSERT INTO user (username, password, role)
VALUES ('admin', 'admin', 'admin'),
       ('batman', '1234', 'admin'),
       ('data', '1234', 'data'),
       ('forretning', '1234', 'business'),
       ('skade', '1234', 'damage'),
       ('demo', 'demo', 'admin');

INSERT INTO client (mail, firstName, lastName, address, phoneNo, cprNo)
VALUES ('saul.emma@gmail.com', 'Emma', 'Saul', 'byen 2', '123456789', '0705922194'),
       ('mateusz@gmail.com', 'Mateusz', 'Filipowski', 'Poulgade 2 1 tv', '112', '1502007137'),
       ('valdmar@gmail.com', 'Valdemar', 'Duedam', 'Kebabhusvej 18', '11223344', '0205059999');
;

INSERT INTO damage (title)
VALUES
    ('Ukategoriseret skade'),
    ('Lys og lygter'),
    ('Bremser'),
    ('Dæk og hjul'),
    ('Undervogn, styretøj og chassis'),
    ('Udsyn og ruder');

INSERT INTO invoice(clientId, vin, loanPeriodStart, loanPeriodEnd, mileage, sum, isPaid)
VALUES (1, 1, '2026-12-07', '2026-12-12', 500, 1000, FALSE);