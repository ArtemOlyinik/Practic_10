package ua.store.service;

import ua.store.model.Category;
import ua.store.model.Product;

import java.util.List;

public class StoreService {

    private final ProductService productService;
    private final CategoryService categoryService;

    public StoreService() {
        this.productService = new ProductService();
        this.categoryService = new CategoryService();
    }

    public void addCategory(String name, String description) {
        categoryService.addCategory(name, description);
        System.out.println("Category added: " + name);
    }

    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    public Category getCategoryById(int id) {
        return categoryService.getCategoryById(id);
    }

    public Category getCategoryWithProducts(int id) {
        return categoryService.getCategoryWithProducts(id);
    }

    public List<Category> getAllCategoriesWithProducts() {
        return categoryService.getAllCategoriesWithProducts();
    }

    public void updateCategory(int id, String name, String description) {
        categoryService.updateCategory(id, name, description);
        System.out.println("Category updated: " + id);
    }

    public void deleteCategory(int id) {
        categoryService.deleteCategory(id);
        System.out.println("Category deleted: " + id);
    }

    public void addProduct(String name, double price, int categoryId) {
        productService.addProduct(name, price, categoryId);
        System.out.println("Product added: " + name);
    }

    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    public Product getProductById(int id) {
        return productService.getProductById(id);
    }

    public List<Product> getProductsByCategory(int categoryId) {
        return productService.getProductsByCategory(categoryId);
    }

    public void updateProduct(int id, String name, double price, int categoryId) {
        productService.updateProduct(id, name, price, categoryId);
        System.out.println("Product updated: " + id);
    }

    public void deleteProduct(int id) {
        productService.deleteProduct(id);
        System.out.println("Product deleted: " + id);
    }

    public int getProductCount() {
        return productService.getProductCount();
    }
}
