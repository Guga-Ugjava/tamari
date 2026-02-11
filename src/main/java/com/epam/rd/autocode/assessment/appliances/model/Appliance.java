package com.epam.rd.autocode.assessment.appliances.model;

import com.epam.rd.autocode.assessment.appliances.enums.Category;
import com.epam.rd.autocode.assessment.appliances.enums.PowerType;

import java.io.Serializable;
import java.util.Objects;

public class Appliance implements Serializable {
    private long id;
    private String name;
    private Category category;
    private String model;
    private Manufacturer manufacturer;
    private PowerType powerType;
    private String characteristic;
    private String description;
    private int power;

    public Appliance() { }

    public Appliance(long id, String name, Category category, String model,
                     Manufacturer manufacturer, PowerType powerType,
                     String characteristic, String description, int power) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.model = model;
        this.manufacturer = manufacturer;
        this.powerType = powerType;
        this.characteristic = characteristic;
        this.description = description;
        this.power = power;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Manufacturer getManufacturer() { return manufacturer; }
    public void setManufacturer(Manufacturer manufacturer) { this.manufacturer = manufacturer; }

    public PowerType getPowerType() { return powerType; }
    public void setPowerType(PowerType powerType) { this.powerType = powerType; }

    public String getCharacteristic() { return characteristic; }
    public void setCharacteristic(String characteristic) { this.characteristic = characteristic; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getPower() { return power; }
    public void setPower(int power) { this.power = power; }

    private static String q(String s) { return s == null ? "null" : "'" + s + "'"; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Appliance)) return false;
        Appliance that = (Appliance) o;
        return id == that.id &&
                power == that.power &&
                Objects.equals(name, that.name) &&
                category == that.category &&
                Objects.equals(model, that.model) &&
                Objects.equals(manufacturer, that.manufacturer) &&
                powerType == that.powerType &&
                Objects.equals(characteristic, that.characteristic) &&
                Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, category, model, manufacturer, powerType, characteristic, description, power);
    }

    @Override
    public String toString() {
        return "Appliance{" +
                "id=" + id +
                ", name=" + q(name) +
                ", category=" + category +
                ", model=" + q(model) +
                ", manufacturer=" + manufacturer +
                ", powerType=" + powerType +
                ", characteristic=" + q(characteristic) +
                ", description=" + q(description) +
                ", power=" + power +
                '}';
    }
}
