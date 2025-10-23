package com.koorier.warehouse;

public class AlertService implements StockObserver{
    public void onLowStock(Product product)
    {
        System.out.println("low stock alert for "+ product.getName() + " only "+ product.getQuantity()+" left");
    }
}
