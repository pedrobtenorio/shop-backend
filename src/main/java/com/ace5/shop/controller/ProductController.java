package com.ace5.shop.controller;

import com.ace5.shop.dto.ProductRequestDTO;
import com.ace5.shop.dto.ProductResponseDTO;
import com.ace5.shop.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponseDTO createProduct(@RequestBody @Valid ProductRequestDTO productDTO) {
        return this.productService.createProduct(productDTO);
    }

    @GetMapping
    public Page<ProductResponseDTO> getAllProducts(@RequestParam(required = false) String name,
                                                   Pageable pageable) {
        return this.productService.findAll(name, pageable);
    }

    @GetMapping("/{id}")
    public ProductResponseDTO findById(@PathVariable UUID id) {
        return productService.findById(id);
    }

    @PutMapping("/{id}")
    public ProductResponseDTO updateProduct(@PathVariable UUID id, @RequestBody @Valid ProductRequestDTO productDTO) {
        return this.productService.updateProduct(id, productDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable UUID id) {
        this.productService.deleteProduct(id);
    }

}
