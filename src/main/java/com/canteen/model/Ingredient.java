
package com.canteen.model;

import java.math.BigDecimal;

public class Ingredient {
    private int ingredientId;
    private String ingredientName;
    private BigDecimal quantity;
    private String unit;
    private BigDecimal reorderLevel;

    public Ingredient() {}

    public Ingredient(String ingredientName, BigDecimal quantity,
                      String unit, BigDecimal reorderLevel) {
        this.ingredientName = ingredientName;
        this.quantity = quantity;
        this.unit = unit;
        this.reorderLevel = reorderLevel;
    }

    public int getIngredientId() { return ingredientId; }
    public void setIngredientId(int ingredientId) { this.ingredientId = ingredientId; }

    public String getIngredientName() { return ingredientName; }
    public void setIngredientName(String ingredientName) { this.ingredientName = ingredientName; }

    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public BigDecimal getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(BigDecimal reorderLevel) { this.reorderLevel = reorderLevel; }
}
