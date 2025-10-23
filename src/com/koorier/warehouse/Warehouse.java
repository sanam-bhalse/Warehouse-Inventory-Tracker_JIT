package com.koorier.warehouse;
import java.util.*;

public class Warehouse {
    private Map<Integer, Product> inventory = new HashMap<>();
        private List<StockObserver> observers = new ArrayList<>();

        public void addObserver(StockObserver observer) {
            observers.add(observer);
        }

        public void addProduct(Product product) {
            if (inventory.containsKey(product.getId())) {
                System.out.println("Product with ID " + product.getId() + " already exists.");
                return;
            }
            inventory.put(product.getId(), product);
            System.out.println("Product added: " + product);
        }

        public synchronized void receiveShipment(int productId, int qty) {
            Product p = inventory.get(productId);
            if (p == null) {
                System.out.println("Invalid Product ID: " + productId);
                return;
            }
            if (qty <= 0) {
                System.out.println("Shipment quantity must be positive.");
                return;
            }
            p.setQuantity(p.getQuantity() + qty);
            System.out.println("Received " + qty + " units of " + p.getName() + ". New qty: " + p.getQuantity());
        }

        public synchronized void fulfillOrder(int productId, int qty) {
            Product p = inventory.get(productId);
            if (p == null) {
                System.out.println(" Invalid Product ID: " + productId);
                return;
            }
            if (qty <= 0) {
                System.out.println(" Order quantity must be positive.");
                return;
            }
            if (p.getQuantity() < qty) {
                System.out.println("Not enough stock for " + p.getName() + ". Available: " + p.getQuantity());
                return;
            }
            p.setQuantity(p.getQuantity() - qty);
            System.out.println("Fulfilled order: " + qty + " units of " + p.getName() + ". Remaining: " + p.getQuantity());
            if (p.getQuantity() <= p.getReorderThreshold()) {
                notifyObservers(p);
            }
        }

        private void notifyObservers(Product p) {
            for (StockObserver o : observers) {
                o.onLowStock(p);
            }
        }
        public void listInventory() {
            System.out.println("=== Inventory ===");
            for (Product p : inventory.values()) {
                System.out.println(p);
            }
        }
    }


