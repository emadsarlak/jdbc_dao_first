package service;

import dao.CustomerDAO;
import model.Customer;
import java.util.List;

public class CustomerService {
    private final CustomerDAO customerDAO;

    public CustomerService(CustomerDAO customerDAO) {
        this.customerDAO = customerDAO;
    }

    public void addCustomer(String name, String email) {
        Customer customer = new Customer(0, name, email); // id auto-increment در DB
        customerDAO.add(customer);
        System.out.println("✅ Customer added successfully.");
    }

    public void updateCustomer(int id, String name, String email) {
        Customer existing = customerDAO.getById(id);
        if (existing != null) {
            existing.setName(name);
            existing.setEmail(email);
            customerDAO.update(existing);
            System.out.println("✅ Customer updated.");
        } else {
            System.out.println("❌ Customer not found.");
        }
    }

    public void deleteCustomer(int id) {
        customerDAO.delete(id);
        System.out.println("✅ Customer deleted (if existed).");
    }

    public void getCustomer(int id) {
        Customer customer = customerDAO.getById(id);
        if (customer != null) {
            System.out.println(customer);
        } else {
            System.out.println("❌ Customer not found.");
        }
    }

    public void listCustomers() {
        List<Customer> customers = customerDAO.getAll();
        customers.forEach(System.out::println);
    }
}
