package dk.ek.projekt3_gruppe_1.model;

public class Damage {
    private int damageId;
    private String titel;
    private double price;

    public Damage(int damageId, String titel, double price){
        this.damageId = damageId;
        this.titel = titel;
        this.price = price;
    }

    public Damage(){}


    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getTitel() {
        return titel;
    }

    public void setTitel(String title) {
        this.titel = title;
    }

    public int getDamageId() {
        return damageId;
    }

    public void setDamageId(int damageId) {
        this.damageId = damageId;
    }

}
