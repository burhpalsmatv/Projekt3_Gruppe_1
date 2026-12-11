package dk.ek.projekt3_gruppe_1.model;

public class Car {
    private int vin;
    private String brand;
    private String model;
    private String color;
    private float steelPrice;
    private float registryPrice;
    private float co2Emission;
    private boolean available;
    private boolean damaged;

    public Car(){}

    public Car(int vin, String brand, String model, String color, float steelPrice, float registryPrice, float co2Emission, boolean available, boolean damaged) {
        this.vin = vin;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.steelPrice = steelPrice;
        this.registryPrice = registryPrice;
        this.co2Emission = co2Emission;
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

    public float getSteelPrice() {
        return steelPrice;
    }

    public float getRegistryPrice() {
        return registryPrice;
    }

    public float getCo2Emission() {
        return co2Emission;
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

    public void setSteelPrice(float steelPrice) {
        this.steelPrice = steelPrice;
    }

    public void setRegistryPrice(float registryPrice) {
        this.registryPrice = registryPrice;
    }

    public void setCo2Emission(float co2Emission) {
        this.co2Emission = co2Emission;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setDamaged(boolean damaged){
        this.damaged = damaged;
    }
}
