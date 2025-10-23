package com.koorier.warehouse;

public class OrderThread extends Thread{
        private Warehouse warehouse;
        private int productId;
        private int qty;

        public OrderThread(Warehouse warehouse, int productId, int qty) {
            this.warehouse = warehouse;
            this.productId = productId;
            this.qty = qty;
        }

        @Override
        public void run() {
            warehouse.fulfillOrder(productId, qty);
        }
    }


