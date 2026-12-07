package dk.ek.projekt3_gruppe_1.model;

public class CarDamage {
    private int vehicleNo;
    private int conditionReportId;
    private int damageId;
    private String damageTitle;
    private String comment;
    private boolean active;

    public CarDamage(int vehicleNo, int conditionReportId, int damageId, String comment, boolean active) {
        this.vehicleNo = vehicleNo;
        this.conditionReportId = conditionReportId;
        this.damageId = damageId;
        this.comment = comment;
        this.active = active;
    }
    public CarDamage(int vehicleNo, int conditionReportId, int damageId, String comment) {
        this.vehicleNo = vehicleNo;
        this.conditionReportId = conditionReportId;
        this.damageId = damageId;
        this.comment = comment;
    }

    public CarDamage() {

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

    public String getDamageTitle() {
        return this.damageTitle;
    }

    public String getComment() {
        return this.comment;
    }

    public boolean getActive() {
        return this.active;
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

    public void setDamageTitle(String damageTitle) {
        this.damageTitle = damageTitle;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setActive(boolean active){
        this.active = active;
    }
}
