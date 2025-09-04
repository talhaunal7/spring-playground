package com.unaltech.talha_spring.controller;

import com.unaltech.talha_spring.controller.request.ProductCreateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.unaltech.talha_spring.service.ProductService;


@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody ProductCreateRequest request) {
        service.create(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
