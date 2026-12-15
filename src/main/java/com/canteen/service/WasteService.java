
package com.canteen.service;

import com.canteen.dao.WasteRecordDAO;
import com.canteen.model.WasteRecord;

public class WasteService {

    private final WasteRecordDAO wasteDAO = new WasteRecordDAO();

    public boolean recordWaste(WasteRecord waste) throws Exception {
        if (waste.getQuantity() == null ||
            waste.getQuantity().signum() <= 0) {
            throw new IllegalArgumentException("Waste quantity must be positive.");
        }

        if (waste.getReason() == null || waste.getReason().isBlank()) {
            throw new IllegalArgumentException("Waste reason is required.");
        }

        return wasteDAO.addWasteRecord(waste);
    }
}
