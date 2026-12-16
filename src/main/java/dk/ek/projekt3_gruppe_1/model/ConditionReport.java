package dk.ek.projekt3_gruppe_1.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ConditionReport {
    private int conditionRepId;
    private int clientId;
    private int userId;
    private int vin;
    private float priceOfDamages;
    private boolean fdm;
    private LocalDateTime creationDate; // Dato for indtastelse i systemet
    private LocalDate inspectionDate; // Dato for udførelse af tilsyn på bil
    private LocalDate completionDate; // Dato for completion, når tilsynsrapporten er lukket

    // Constructor til oprettelse af nye ConditionReport's via Spring Boot
    public ConditionReport() {
        this.creationDate = LocalDateTime.now();
    }

    // Constructor til oprettelse af nye ConditionReport's via Java kode
    public ConditionReport(int clientId,
                           int userId,
                           int vin,
                           float priceOfDamages,
                           boolean fdm,
                           LocalDate inspectionDate) {
        this.clientId = clientId;
        this.userId = userId;
        this.vin = vin;
        this.priceOfDamages = priceOfDamages;
        this.fdm = fdm;
        this.creationDate = LocalDateTime.now();
        this.inspectionDate = inspectionDate;
        this.completionDate = null;
    }

    // Constructor til genoprettelse af eksisterende ConditionReport's fra databasen
    public ConditionReport(
            int conditionRepId,
            int clientId,
            int userId,
            int vin,
            float priceOfDamages,
            boolean fdm,
            LocalDateTime creationDate,
            LocalDate inspectionDate,
            LocalDate completionDate) {

        this.conditionRepId = conditionRepId;
        this.clientId = clientId;
        this.userId = userId;
        this.vin = vin;
        this.priceOfDamages = priceOfDamages;
        this.fdm = fdm;
        this.creationDate = creationDate;
        this.inspectionDate = inspectionDate;
        this.completionDate = completionDate;
    }

    // Getters
    public int getConditionReportId() {
        return this.conditionRepId;
    }

    public int getClientId() {
        return this.clientId;
    }

    public int getUserId() {
        return this.userId;
    }

    public int getVin() {
        return this.vin;
    }

    public float getPriceOfDamages() {
        return priceOfDamages;
    }

    public boolean isFdm() {
        return this.fdm;
    }

    public LocalDateTime getCreationDate() {
        return this.creationDate;
    }

    public LocalDate getInspectionDate() {
        return this.inspectionDate;
    }

    public LocalDate getCompletionDate() {
        return this.completionDate;
    }


    // Setters
    public void setConditionRepId(int conditionRepId) {
        this.conditionRepId = conditionRepId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setVin(int vin) {
        this.vin = vin;
    }

    public void setPriceOfDamages(float priceOfDamages) {
        this.priceOfDamages = priceOfDamages;
    }

    public void setFdm(boolean fdm) {
        this.fdm = fdm;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public void setInspectionDate(LocalDate inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    public void setCompletionDate(LocalDate completionDate) {
        this.completionDate = completionDate;
    }
}
