package ua.store.service;

import ua.store.dao.CategoryDAO;
import ua.store.dao.DAOFactory;
import ua.store.exception.EntityNotFoundException;
import ua.store.model.Category;

import java.util.List;

public class CategoryService {

    private final CategoryDAO categoryDAO;

    public CategoryService() {
        DAOFactory factory = DAOFactory.getInstance();
        this.categoryDAO = factory.createCategoryDAO();
    }

    public void addCategory(String name, String description) {
        Category category = Category.builder()
                .name(name)
                .description(description)
                .build();
        categoryDAO.add(category);
    }

    public List<Category> getAllCategories() {
        return categoryDAO.getAll();
    }

    public Category getCategoryById(int id) {
        return categoryDAO.getById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category", id));
    }

    public Category getCategoryWithProducts(int id) {
        return categoryDAO.getByIdWithProducts(id)
                .orElseThrow(() -> new EntityNotFoundException("Category", id));
    }

    public List<Category> getAllCategoriesWithProducts() {
        return categoryDAO.getAllWithProducts();
    }

    public void updateCategory(int id, String name, String description) {
        Category category = Category.builder()
                .id(id)
                .name(name)
                .description(description)
                .build();
        categoryDAO.update(category);
    }

    public void deleteCategory(int id) {
        categoryDAO.delete(id);
    }
}
