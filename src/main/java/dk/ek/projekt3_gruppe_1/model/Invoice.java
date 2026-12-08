package dk.ek.projekt3_gruppe_1.model;

import java.sql.Date;
import java.time.LocalDate;
import java.time.Period;

public class Invoice {
    private int invoiceId;
    private int clientId;
    private int vehicleNo;
    private int vin;
    private LocalDate loanPeriodStart;
    private LocalDate loanPeriodEnd;
    private float mileage;
    private float sum;
    private boolean isPaid;

    public Invoice(){}

    public Invoice(int invoiceId, int clientId, int vehicleNo, int vin, LocalDate loanPeriodStart, LocalDate loanPeriodEnd, float mileage, float sum, boolean isPaid) {
        this.invoiceId = invoiceId;
        this.clientId = clientId;
        this.vehicleNo = vehicleNo;
        this.vin = vin;
        this.loanPeriodStart = loanPeriodStart;
        this.loanPeriodEnd = loanPeriodEnd;
        this.mileage = mileage;
        this.sum = sum;
        this.isPaid = isPaid;
    }

    // Getters
    public int getInvoiceId() {
        return invoiceId;
    }

    public int getClientId() {
        return clientId;
    }

    public int getVehicleNo() {
        return vehicleNo;
    }

    public int getVin() {
        return vin;
    }

    public LocalDate getLoanPeriodStart() {
        return loanPeriodStart;
    }

    public float getMileage() {
        return mileage;
    }

    public float getSum() {
        return sum;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public LocalDate getLoanPeriodEnd() {
        return loanPeriodEnd;
    }

    public int getLoanPeriodInDays() {
        Period result = Period.between(getLoanPeriodStart(), getLoanPeriodEnd());
        return result.getDays();
    }

    // Setters
    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setVehicleNo(int vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public void setVin(int vin) {
        this.vin = vin;
    }

    public void setLoanPeriodStart(LocalDate loanPeriodStart) {
        this.loanPeriodStart = loanPeriodStart;
    }

    public void setMileage(float mileage) {
        this.mileage = mileage;
    }

    public void setSum(float sum) {
        this.sum = sum;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public void setLoanPeriodEnd(LocalDate loanPeriodEnd) {
        this.loanPeriodEnd = loanPeriodEnd;
    }
}
