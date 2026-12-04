package dk.ek.projekt3_gruppe_1.model;

public class CarDamage {
    private int vehicleNo;
    private int conditionReportId;
    private int damageId;
    private String comment;

    public CarDamage(int vehicleNo, int conditionReportId, int damageId, String comment) {
        this.vehicleNo = vehicleNo;
        this.conditionReportId = conditionReportId;
        this.damageId = damageId;
        this.comment = comment;
    }

    // Getters
    public int getVehicleNo() {
        return this.vehicleNo;
    }

    public int getConditionReportId() {
        return this.conditionReportId;
    }

    public int getDamageId() {
        return this.damageId;
    }

    public String getComment() {
        return this.comment;
    }

    // Setters
    public void setVehicleNo(int vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public void setConditionReportId(int conditionReportId) {
        this.conditionReportId = conditionReportId;
    }

    public void setDamageId(int damageId) {
        this.damageId = damageId;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
