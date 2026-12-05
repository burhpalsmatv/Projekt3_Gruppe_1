package dk.ek.projekt3_gruppe_1.model;

public class ConditionReport {
    private int conditionRepId;
    private int clientId;
    private int userId;
    private int vehicleNo;
    private int vin;
    private boolean fdm;

    public ConditionReport(){}

    public ConditionReport(int clientId, int userId, int vehicleNo, int vin) {
        this.clientId = clientId;
        this.userId = userId;
        this.vehicleNo = vehicleNo;
        this.vin = vin;
        this.fdm = false;
    }

    public ConditionReport(int clientId, int userId, int vehicleNo, int vin, boolean fdm) {
        this.clientId = clientId;
        this.userId = userId;
        this.vehicleNo = vehicleNo;
        this.vin = vin;
        this.fdm = fdm;
    }

    // Getters
    public int getConditionRepId() {
        return this.conditionRepId;
    }

    public int getClientId() {
        return this.clientId;
    }

    public int getUserId() {
        return this.userId;
    }

    public int getVehicleNo() {
        return this.vehicleNo;
    }

    public int getVin() {
        return this.vin;
    }

    public boolean getIsFDM() {
        return this.fdm;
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

    public void setVehicleNo(int vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public void setVin(int vin) {
        this.vin = vin;
    }

    public void setFDM(boolean fdm) {
        this.fdm = fdm;
    }
}
