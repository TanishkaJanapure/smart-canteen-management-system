
package com.canteen.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Purchase {
    private int purchaseId;
    private int supplierId;
    private int ingredientId;
    private BigDecimal quantity;
    private BigDecimal totalCost;
    private LocalDateTime purchaseDate;

    public Purchase() {}

    public Purchase(int supplierId, int ingredientId,
                    BigDecimal quantity, BigDecimal totalCost) {
        this.supplierId = supplierId;
        this.ingredientId = ingredientId;
        this.quantity = quantity;
        this.totalCost = totalCost;
    }

    public int getPurchaseId() { return purchaseId; }
    public void setPurchaseId(int purchaseId) { this.purchaseId = purchaseId; }

    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }

    public int getIngredientId() { return ingredientId; }
    public void setIngredientId(int ingredientId) { this.ingredientId = ingredientId; }

    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }

    public BigDecimal getTotalCost() { return totalCost; }
    public void setTotalCost(BigDecimal totalCost) { this.totalCost = totalCost; }

    public LocalDateTime getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDateTime purchaseDate) { this.purchaseDate = purchaseDate; }
}
