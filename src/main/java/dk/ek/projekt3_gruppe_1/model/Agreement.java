package dk.ek.projekt3_gruppe_1.model;

import java.time.LocalDate;

public class Agreement {

    private int agreementId;
    private int clientId;
    private int vehicleNo;
    private int vin;
    private LocalDate loanPeriodStart;
    private LocalDate loanPeriodEnd;
    private boolean isActive;

    // Constructor
    public Agreement() {}

    // Getters and setters
    public int getAgreementId() {
        return agreementId;
    }

    public void setAgreementId(int agreementId) {
        this.agreementId = agreementId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(int vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public int getVin() {
        return vin;
    }

    public void setVin(int vin) {
        this.vin = vin;
    }

    public LocalDate getLoanPeriodStart() {
        return loanPeriodStart;
    }

    public void setLoanPeriodStart(LocalDate loanPeriodStart) {
        this.loanPeriodStart = loanPeriodStart;
    }

    public LocalDate getLoanPeriodEnd() {
        return loanPeriodEnd;
    }

    public void setLoanPeriodEnd(LocalDate loanPeriodEnd) {
        this.loanPeriodEnd = loanPeriodEnd;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
