package dao;

import model.Customer;
import java.util.List;

public interface CustomerDAO {
    void add(Customer customer);
    Customer getById(int id);
    List<Customer> getAll();
    void update(Customer customer);
    void delete(int id);
}
