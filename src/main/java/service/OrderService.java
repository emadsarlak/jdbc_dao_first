package service;

import dao.OrderDAO;
import model.Order;
import java.util.List;

public class OrderService {
    private final OrderDAO orderDAO;

    public OrderService(OrderDAO orderDAO) {
        this.orderDAO = orderDAO;
    }

    public void addOrder(int customerId, int productId, int quantity) {
        Order order = new Order(0, customerId, productId, quantity);
        orderDAO.add(order);
        System.out.println("✅ Order added.");
    }

    public void updateOrder(int id, int customerId, int productId, int quantity) {
        Order existing = orderDAO.getById(id);
        if (existing != null) {
            existing.setCustomer_id(customerId);
            existing.setProduct_id(productId);
            existing.setQuantity(quantity);
            orderDAO.update(existing);
            System.out.println("✅ Order updated.");
        } else {
            System.out.println("❌ Order not found.");
        }
    }

    public void deleteOrder(int id) {
        orderDAO.delete(id);
        System.out.println("✅ Order deleted.");
    }

    public void getOrder(int id) {
        Order order = orderDAO.getById(id);
        if (order != null) {
            System.out.println(order);
        } else {
            System.out.println("❌ Order not found.");
        }
    }

    public void listOrders() {
        List<Order> orders = orderDAO.getAll();
        orders.forEach(System.out::println);
    }
}
