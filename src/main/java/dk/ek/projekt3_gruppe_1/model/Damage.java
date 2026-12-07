package dk.ek.projekt3_gruppe_1.model;

public class Damage {
    private int damageId;
    private String title;
    private double price;

    public Damage() {}

    public Damage(int damageId, String title, double price){
        this.damageId = damageId;
        this.title = title;
        this.price = price;
    }

    // Getters
    public double getPrice() {
        return this.price;
    }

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

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDamageId(int damageId) {
        this.damageId = damageId;
    }

}
