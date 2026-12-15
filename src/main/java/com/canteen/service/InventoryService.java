
package com.canteen.service;

import com.canteen.dao.IngredientDAO;
import com.canteen.model.Ingredient;
import java.math.BigDecimal;
import java.util.List;

public class InventoryService {

    private final IngredientDAO ingredientDAO = new IngredientDAO();

    public boolean addIngredient(Ingredient ingredient) throws Exception {
        if (ingredient.getIngredientName() == null ||
            ingredient.getIngredientName().isBlank()) {
            throw new IllegalArgumentException("Ingredient name is required.");
        }

        if (ingredient.getQuantity() == null ||
            ingredient.getQuantity().signum() < 0) {
            throw new IllegalArgumentException("Invalid quantity.");
        }

        return ingredientDAO.addIngredient(ingredient);
    }

    public List<Ingredient> getInventory() throws Exception {
        return ingredientDAO.getAllIngredients();
    }

    public boolean updateStock(int ingredientId, BigDecimal quantity) throws Exception {
        if (quantity == null || quantity.signum() < 0) {
            throw new IllegalArgumentException("Invalid stock quantity.");
        }

        return ingredientDAO.updateStock(ingredientId, quantity);
    }

    public List<Ingredient> getLowStockItems() throws Exception {
        return ingredientDAO.getLowStockIngredients();
    }
}
