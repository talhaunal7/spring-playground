package com.unaltech.talha_spring.service;

import com.unaltech.talha_spring.controller.request.ProductCreateRequest;
import com.unaltech.talha_spring.entity.Product;
import com.unaltech.talha_spring.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public void create(ProductCreateRequest request) {
        if (request.getName().equals("pencil")) {
            throw new RuntimeException("nope");
        }
        Product product = new Product();
        product.setName(request.getName());
        repository.save(product);
    }

}
