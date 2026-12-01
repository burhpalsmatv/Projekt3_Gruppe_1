package dk.ek.projekt3_gruppe_1.model;

public class Damage {
    private int damageId;
    private String title;
    private double price;

    public Damage(int damageId, String title, double price){
        this.damageId = damageId;
        this.title = title;
        this.price = price;
    }

    public Damage(){}


    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDamageId() {
        return damageId;
    }

    public void setDamageId(int damageId) {
        this.damageId = damageId;
    }

}
