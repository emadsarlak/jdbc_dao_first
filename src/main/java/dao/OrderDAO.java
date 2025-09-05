package dao;

import model.Order;

import java.util.List;

public interface OrderDAO {
    void add (Order order);
    Order getById(int id);
    List<Order> getAll();
    void update(Order order);
    void  delete(int id);


}
