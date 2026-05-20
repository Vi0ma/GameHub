package com.example.miniecommerce.services.impl;

import com.example.miniecommerce.entities.Categories;
import com.example.miniecommerce.repositories.CategoriesRepository;
import com.example.miniecommerce.services.CategoriesService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class CategoriesServiceImpl implements CategoriesService {

    private CategoriesRepository categoriesRepository;

    @Override
    public Categories saveCategories(Categories categories) {
        return categoriesRepository.save(categories);
    }

    @Override
    public Categories updateCategories(Categories categories) {
        return categoriesRepository.save(categories);
    }

    @Override
    public void deleteCategories(Long id) {
        categoriesRepository.deleteById(id);
    }

    @Override
    public Categories getCategories(Long id) {
        return categoriesRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteAllCategories() {
        categoriesRepository.deleteAll();
    }

    @Override
    public List<Categories> getAllCategories() {
        return categoriesRepository.findAll();
    }
}