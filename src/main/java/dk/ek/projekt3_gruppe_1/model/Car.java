package dk.ek.projekt3_gruppe_1.model;

public class Car {
    private int vin;
    private String brand;
    private String model;
    private String color;
    private boolean available;
    private boolean damaged;

    public Car(){}

    public Car(int vin, String brand, String model, String color, float steelPrice, float registryPrice, float co2Emission, boolean available, boolean damaged) {
        this.vin = vin;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.available = available;
        this.damaged = damaged;
    }

    // Getters

    public int getVin() {
        return vin;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean isDamaged(){
        return damaged;
    }

    // Setters

    public void setVin(int vin) {
        this.vin = vin;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setDamaged(boolean damaged){
        this.damaged = damaged;
    }
}
