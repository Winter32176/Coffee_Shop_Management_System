package com.coffeeshop.ingredient;
import java.math.BigDecimal;

public enum MilkType {

    COW("Cow milk", "0.30"),
    OAT("Oat milk", "0.70"),
    SOY("Soy milk", "0.50"),
    ALMOND("Almond milk", "0.60");

    private final String description;
    private final BigDecimal price;

    MilkType(String description, String price) {
        this.description = description;
        this.price = new BigDecimal(price);
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }
}