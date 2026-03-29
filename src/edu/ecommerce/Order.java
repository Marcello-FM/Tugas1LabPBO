package edu.ecommerce;

public class Order {
    private String orderId;
    private String customerName;
    private double total;

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.total = 0;
    }

    public class OrderItem {
        private String productName;
        private double price;
        private int quantity;

        public OrderItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public double getSubtotal() {
            return price * quantity;
        }

        public String getProductName() { return productName; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
    }

    public double hitungTotal(OrderItem[] items) {
        double tempTotal = 0;
        for (OrderItem item : items) {
            tempTotal += item.getSubtotal();
        }
        this.total = tempTotal;
        return this.total;
    }

    public void tampilkanRincian(OrderItem[] items) {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Rincian Pesanan:");
        for (OrderItem item : items) {
            System.out.println("- " + item.getProductName() + " | Qty: " + item.getQuantity() + " | Subtotal: " + item.getSubtotal());
        }
        System.out.println("Total: " + hitungTotal(items));
    }
}