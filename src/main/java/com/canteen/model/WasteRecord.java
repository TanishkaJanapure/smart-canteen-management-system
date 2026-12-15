
package com.canteen.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class WasteRecord {
    private int wasteId;
    private int ingredientId;
    private BigDecimal quantity;
    private String reason;
    private LocalDateTime wasteDate;

    public WasteRecord() {}

    public WasteRecord(int ingredientId, BigDecimal quantity, String reason) {
        this.ingredientId = ingredientId;
        this.quantity = quantity;
        this.reason = reason;
    }

    public int getWasteId() { return wasteId; }
    public void setWasteId(int wasteId) { this.wasteId = wasteId; }

    public int getIngredientId() { return ingredientId; }
    public void setIngredientId(int ingredientId) { this.ingredientId = ingredientId; }

    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public LocalDateTime getWasteDate() { return wasteDate; }
    public void setWasteDate(LocalDateTime wasteDate) { this.wasteDate = wasteDate; }
}
