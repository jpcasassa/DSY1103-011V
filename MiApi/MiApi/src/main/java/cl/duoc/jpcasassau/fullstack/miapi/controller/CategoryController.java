package cl.duoc.jpcasassau.fullstack.miapi.controller;


import cl.duoc.jpcasassau.fullstack.miapi.model.Category;
import cl.duoc.jpcasassau.fullstack.miapi.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(service.getCategories());
    }

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody Category category) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.create(category));
    }

}
