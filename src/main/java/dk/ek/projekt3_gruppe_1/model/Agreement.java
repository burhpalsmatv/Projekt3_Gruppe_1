package dk.ek.projekt3_gruppe_1.model;
import java.time.LocalDate;

public class Agreement {

    private int agreementId;
    private int clientId;
    private int vin;
    private float sum;
    private LocalDate loanPeriodStart;
    private LocalDate loanPeriodEnd;
    private boolean isActive;

    // Constructor
    public Agreement() {}

    public Agreement(int agreementId, int clientId, int vin, float sum, LocalDate loanPeriodStart, LocalDate loanPeriodEnd, boolean isActive) {
        this.agreementId = agreementId;
        this.clientId = clientId;
        this.vin = vin;
        this.loanPeriodStart = loanPeriodStart;
        this.loanPeriodEnd = loanPeriodEnd;
        this.isActive = isActive;
    }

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

    public float getSum() {
        return sum;
    }

    public void setSum(float sum) {
        this.sum = sum;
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
