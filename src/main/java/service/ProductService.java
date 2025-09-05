package service;

import dao.ProductDAO;
import model.Product;

import java.math.BigDecimal;
import java.util.List;

public class ProductService {
    private final ProductDAO productDAO;

    public ProductService(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    public void addProduct(String name, BigDecimal price) {
        Product product = new Product(0, name, price);
        productDAO.add(product);
        System.out.println("✅ Product added.");
    }

    public void updateProduct(int id, String name, BigDecimal price) {
        Product existing = productDAO.getById(id);
        if (existing != null) {
            existing.setName(name);
            existing.setPrice(price);
            productDAO.update(existing);
            System.out.println("✅ Product updated.");
        } else {
            System.out.println("❌ Product not found.");
        }
    }

    public void deleteProduct(int id) {
        productDAO.delete(id);
        System.out.println("✅ Product deleted (if existed).");
    }

    public void getProduct(int id) {
        Product product = productDAO.getById(id);
        if (product != null) {
            System.out.println(product);
        } else {
            System.out.println("❌ Product not found.");
        }
    }

    public void listProducts() {
        List<Product> products = productDAO.getAll();
        products.forEach(System.out::println);
    }
}
