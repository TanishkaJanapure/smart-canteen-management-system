
package com.canteen.model;

import java.math.BigDecimal;

public class FoodItem {

    private int foodId;
    private String foodName;
    private String category;
    private BigDecimal price;
    private boolean available;
    private String description;

    // Default constructor
    public FoodItem() {
    }

    // Parameterized constructor
    public FoodItem(String foodName, String category,
                    BigDecimal price, boolean available,
                    String description) {

        this.foodName = foodName;
        this.category = category;
        this.price = price;
        this.available = available;
        this.description = description;
    }

    // Getters and Setters
    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
