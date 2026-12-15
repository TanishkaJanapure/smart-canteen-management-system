
package com.canteen.service;

import com.canteen.dao.FoodItemDAO;
import com.canteen.model.FoodItem;
import java.util.List;

public class FoodService {

    private final FoodItemDAO foodDAO = new FoodItemDAO();

    public boolean addFood(FoodItem food) throws Exception {
        if (food.getFoodName() == null || food.getFoodName().isBlank()) {
            throw new IllegalArgumentException("Food name is required.");
        }

        if (food.getPrice() == null || food.getPrice().signum() < 0) {
            throw new IllegalArgumentException("Invalid food price.");
        }

        return foodDAO.addFoodItem(food);
    }

    public List<FoodItem> getMenu() throws Exception {
        return foodDAO.getAllFoodItems();
    }

    public boolean updatePrice(int foodId, java.math.BigDecimal price) throws Exception {
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Invalid price.");
        }

        return foodDAO.updatePrice(foodId, price);
    }

    public boolean deleteFood(int foodId) throws Exception {
        return foodDAO.deleteFoodItem(foodId);
    }
}
