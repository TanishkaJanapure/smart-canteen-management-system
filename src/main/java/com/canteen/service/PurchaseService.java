
package com.canteen.service;

import com.canteen.dao.PurchaseDAO;
import com.canteen.model.Purchase;
import java.math.BigDecimal;

public class PurchaseService {

    private final PurchaseDAO purchaseDAO = new PurchaseDAO();

    public boolean recordPurchase(Purchase purchase) throws Exception {
        if (purchase.getQuantity() == null ||
            purchase.getQuantity().signum() <= 0) {
            throw new IllegalArgumentException("Purchase quantity must be positive.");
        }

        if (purchase.getTotalCost() == null ||
            purchase.getTotalCost().signum() < 0) {
            throw new IllegalArgumentException("Invalid purchase cost.");
        }

        return purchaseDAO.addPurchase(purchase);
    }
}
