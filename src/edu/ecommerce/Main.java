package edu.ecommerce;

public class Main {
    public static void main(String[] args) {
        Order order = new Order("ORD001", "Dina");

        Order.OrderItem[] items = new Order.OrderItem[3];
        items[0] = order.new OrderItem("Buku", 50000, 2);
        items[1] = order.new OrderItem("Pensil", 5000, 5);
        items[2] = order.new OrderItem("Penghapus", 3000, 3);

        order.tampilkanRincian(items);
    }
}