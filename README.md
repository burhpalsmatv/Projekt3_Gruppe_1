# Projekt3_Gruppe_1
Projekt 3 - Internt system til BilAbonnement A/S


--- PASSWORDS OG USERNAMES ---

  info til database:
    username=F26A 
    password=1234
    
  brugere oprettet på forhånd i systemet:
    username=demo, password=demo, rolle=admin
    username=admin, password=admin, rolle=admin
    username=data, password=1234, rolle=dataregistrering
    username=forretning, password=1234, rolle=forretningsudvikling
    username=skade, password=1234, rolle=skade og udbedring


--- DATABASE OPRETTELSE ---

    1. Gå til src package -> main -> resources -> DDL.sql
    2. Copy and paste scriptet ind i en query i mySqlWorkbench
    3. IntelliJ IDEA, klik på cylinder logo (database)
    4. Klik på det lille plus -> datasource
    5. Find MySQL (IKKE amazon aurora mysql)
    6. Klik på MySQL for at vælge version ->
    7. I User feltet indtast brugernavn som kan findes i application.properties og i afsnittet "info til database"
    8. I password feltet indtast password som ligeledes findes i application.properties og i afsnittet "info til database"
    9. I database felt -> klik og vent på den loader
    10. Vælg projekt3_gruppe_1_db
    11. Tryk apply eller OK knap
    Databasen er nu oprettet

--- DATABASE TESTDATA ---

    1. Gå til src package -> main -> resources -> DML.sql
    2. Copy and paste scriptet ind i en query i mySqlWorkbench
    3. Klik på "run" for at køre scriptet
    Databasen er nu udfyldt med relevant testdata

Systemet er klar nu klar til at blive kørt.

