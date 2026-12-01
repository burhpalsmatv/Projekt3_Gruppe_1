package dk.ek.projekt3_gruppe_1.model;

public class Damage {
    private int damageId;
    private String titel;
    private double price;

    public Damage() {}

    public Damage(int damageId, String titel, double price){
        this.damageId = damageId;
        this.titel = titel;
        this.price = price;
    }

    // Getters
    public double getPrice() {
        return this.price;
    }

    public String getTitel() {
        return this.titel;
    }

    public int getDamageId() {
        return this.damageId;
    }

    // Setters
    public void setTitel(String title) {
        this.titel = title;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDamageId(int damageId) {
        this.damageId = damageId;
    }

}
