package baitap_quanlisanphamdonhang;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Order {
    private int orderId;
    private ArrayList<Product> products;

    public Order(int orderId) {
        this.orderId = orderId;
        products = new ArrayList<>();
        }

    public int getOrderId() {
        return orderId;
    }
    public void addProduct(Product product) {
        products.add(product);
    }
    public double totalPrice() {
        double sum = 0;
        for(Product p : products) {
            sum += p.getPrice();
        }
        return sum;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", products=" + products +
                '}';
    }
}