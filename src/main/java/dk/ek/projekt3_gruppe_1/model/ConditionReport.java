package dk.ek.projekt3_gruppe_1.model;

public class ConditionReport {
    private int conditionRepId;
    private int clientId;
    private int userId;
    private int vehicleNo;
    private int vin;

    public ConditionReport(){}

    public ConditionReport(int conditionRepId, int clientId, int userId, int vehicleNo, int vin) {
        this.conditionRepId = conditionRepId;
        this.clientId = clientId;
        this.userId = userId;
        this.vehicleNo = vehicleNo;
        this.vin = vin;
    }


    // Getters
    public int getConditionRepId() {
        return conditionRepId;
    }

    public int getClientId() {
        return clientId;
    }

    public int getUserId() {
        return userId;
    }

    public int getVehicleNo() {
        return vehicleNo;
    }

    public int getVin() {
        return vin;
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
}
