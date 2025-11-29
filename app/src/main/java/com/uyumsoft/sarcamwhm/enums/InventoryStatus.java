package com.uyumsoft.sanicawhm.enums;

public enum InventoryStatus {
    Giris(1),
    Cikis(2),
    Transfer(3),
    Devir(4);

    private int inventoryStatus;

    InventoryStatus(int t) {
        this.inventoryStatus = t;
    }

    public int getInventoryStatus() {
        return inventoryStatus;
    }

}


