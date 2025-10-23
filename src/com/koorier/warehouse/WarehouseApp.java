package com.koorier.warehouse;

public class WarehouseApp {
        public static void main(String[] args) {
            Warehouse warehouse = new Warehouse();
            AlertService alertService = new AlertService();

            warehouse.addObserver(alertService);

            Product laptop = new Product(1, "Laptop", 0, 5);
            warehouse.addProduct(laptop);
            Product phone = new Product(2, "Phone", 5, 3);
            warehouse.addProduct(phone);

            // Shipment thread (adds stock)
            ShipmentThread shipment1 = new ShipmentThread(warehouse, 1, 10);
            ShipmentThread shipment2 = new ShipmentThread(warehouse, 1, 5);

            // Order thread (reduces stock)
            OrderThread order1 = new OrderThread(warehouse, 1, 7);
            OrderThread order2 = new OrderThread(warehouse, 1, 4);

            // Start all threads together
            shipment1.start();
            shipment2.start();
            order1.start();
            order2.start();

            // Waiting for all threads to finish
            try {
                shipment1.join();
                shipment2.join();
                order1.join();
                order2.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            warehouse.receiveShipment(1, 10); // total = 10
            warehouse.fulfillOrder(1, 6);     // remaining = 4 -> triggers alert
            warehouse.listInventory();
        }
    }


