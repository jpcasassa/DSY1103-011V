package cl.duoc.jpcasassau.fullstack.miapi.service;


import cl.duoc.jpcasassau.fullstack.miapi.model.Category;
import cl.duoc.jpcasassau.fullstack.miapi.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<Category> getCategories() {
        return repository.getAll();
    }

    public Category create(Category category){
        return repository.save(category);
    }
}
