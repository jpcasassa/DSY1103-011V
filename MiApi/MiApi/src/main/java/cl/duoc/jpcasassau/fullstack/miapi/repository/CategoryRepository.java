package cl.duoc.jpcasassau.fullstack.miapi.repository;

import cl.duoc.jpcasassau.fullstack.miapi.model.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository

public class CategoryRepository {

    private List<Category> categories = new ArrayList<>();
    private Long currentId = 3L;

    public CategoryRepository() {
        categories.add(new Category(1L, "Bug", "Problema o error"));
        categories.add(new Category(2L, "Feature", "Nueva funcionalidad"));
    }

    public List<Category> getAll() {
        return categories;
    }

    public Category save(Category category) {
        category.setId(currentId++);
        categories.add(category);
        return category;
    }
}
