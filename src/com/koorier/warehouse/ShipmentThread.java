package com.koorier.warehouse;

public class ShipmentThread extends Thread{
        private Warehouse warehouse;
        private int productId;
        private int qty;

        public ShipmentThread(Warehouse warehouse, int productId, int qty) {
            this.warehouse = warehouse;
            this.productId = productId;
            this.qty = qty;
        }

        @Override
        public void run() {
            warehouse.receiveShipment(productId, qty);
        }
    }


