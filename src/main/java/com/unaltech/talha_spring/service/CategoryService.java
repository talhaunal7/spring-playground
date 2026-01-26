package com.unaltech.talha_spring.service;

import com.unaltech.talha_spring.controller.request.CategoryCreateRequest;
import com.unaltech.talha_spring.entity.Category;
import com.unaltech.talha_spring.entity.Product;
import com.unaltech.talha_spring.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;

    public void create(CategoryCreateRequest request){
        Category category=new Category();
        category.setName(request.getName());
        repository.save(category);
    }

    public void removeProduct(Long id){
        Category category = repository.findById(id).orElseThrow(() -> new RuntimeException("category not found"));
        Product product = category.getProducts().getFirst();
        category.getProducts().remove(product);
        repository.save(category);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

    public Category getById(Long id){
        return repository.findById(id).orElseThrow(()->new RuntimeException("category not found"));
    }

}
