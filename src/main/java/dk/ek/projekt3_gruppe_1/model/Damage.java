package dk.ek.projekt3_gruppe_1.model;

public class Damage {
    private int damageId;
    private String title;

    public Damage() {}

    public Damage(int damageId, String title){
        this.damageId = damageId;
        this.title = title;
    }

    // Getters
    public String getTitle() {
        return this.title;
    }

    public int getDamageId() {
        return this.damageId;
    }


    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDamageId(int damageId) {
        this.damageId = damageId;
    }

}
