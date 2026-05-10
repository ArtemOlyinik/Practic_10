package ua.store.service;

import ua.store.dao.ProductDAO;
import ua.store.dao.DAOFactory;
import ua.store.exception.EntityNotFoundException;
import ua.store.model.Product;

import java.util.List;

public class ProductService {

    private final ProductDAO productDAO;

    public ProductService() {
        DAOFactory factory = DAOFactory.getInstance();
        this.productDAO = factory.createProductDAO();
    }

    public void addProduct(String name, double price, int categoryId) {
        Product product = Product.builder()
                .name(name)
                .price(price)
                .categoryId(categoryId)
                .build();
        productDAO.add(product);
    }

    public List<Product> getAllProducts() {
        return productDAO.getAll();
    }

    public Product getProductById(int id) {
        return productDAO.getById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product", id));
    }

    public List<Product> getProductsByCategory(int categoryId) {
        return productDAO.getByCategoryId(categoryId);
    }

    public void updateProduct(int id, String name, double price, int categoryId) {
        Product product = Product.builder()
                .id(id)
                .name(name)
                .price(price)
                .categoryId(categoryId)
                .build();
        productDAO.update(product);
    }

    public void deleteProduct(int id) {
        productDAO.delete(id);
    }

    public int getProductCount() {
        return productDAO.count();
    }
}
