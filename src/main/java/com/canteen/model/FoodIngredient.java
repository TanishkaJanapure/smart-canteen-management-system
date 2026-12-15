
package com.canteen.model;

import java.math.BigDecimal;

public class FoodIngredient {
    private int foodIngredientId;
    private int foodId;
    private int ingredientId;
    private BigDecimal quantityRequired;

    public FoodIngredient() {}

    public FoodIngredient(int foodId, int ingredientId,
                          BigDecimal quantityRequired) {
        this.foodId = foodId;
        this.ingredientId = ingredientId;
        this.quantityRequired = quantityRequired;
    }

    public int getFoodIngredientId() { return foodIngredientId; }
    public void setFoodIngredientId(int foodIngredientId) { this.foodIngredientId = foodIngredientId; }

    public int getFoodId() { return foodId; }
    public void setFoodId(int foodId) { this.foodId = foodId; }

    public int getIngredientId() { return ingredientId; }
    public void setIngredientId(int ingredientId) { this.ingredientId = ingredientId; }

    public BigDecimal getQuantityRequired() { return quantityRequired; }
    public void setQuantityRequired(BigDecimal quantityRequired) { this.quantityRequired = quantityRequired; }
}
