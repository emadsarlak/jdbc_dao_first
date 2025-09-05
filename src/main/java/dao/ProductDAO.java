package dao;

import model.Product;

import java.util.List;

public interface ProductDAO {
    void add(Product product);
    Product getById(int id);
    List<Product> getAll();
    void update(Product product);
    void delete(int id);
}
