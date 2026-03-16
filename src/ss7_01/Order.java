package ss7_01;

import java.util.*;

public class Order {

    private String id;
    private Customer customer;
    private Map<Product, Integer> products = new HashMap<>();
    private double total;

    public Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }

    public void addProduct(Product p, int quantity) {
        products.put(p, quantity);
    }

    public Map<Product, Integer> getProducts() {
        return products;
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}