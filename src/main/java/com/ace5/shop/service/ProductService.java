package com.ace5.shop.service;

import com.ace5.shop.dto.ProductRequestDTO;
import com.ace5.shop.dto.ProductResponseDTO;
import com.ace5.shop.entity.Product;
import com.ace5.shop.mapper.ProductMapper;
import com.ace5.shop.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public Page<ProductResponseDTO> findAll(String name, Pageable pageable) {
        Page<Product> productsPage = (name != null && !name.isBlank())
                ? productRepository.findByNameContainingIgnoreCaseAndDeletedFalse(name, pageable)
                : productRepository.findAll(pageable);


        return productsPage.map(productMapper::toResponseDTO);
    }

    @Transactional(readOnly = true)
    public ProductResponseDTO findById(UUID id) {
        return productMapper.toResponseDTO(findActiveProduct(id));
    }

    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {
        Product product = productMapper.toEntity(requestDTO);
        return productMapper.toResponseDTO(productRepository.save(product));
    }

    @Transactional
    public ProductResponseDTO updateProduct(UUID id, ProductRequestDTO requestDTO) {
        Product product = findActiveProduct(id);
        productMapper.updateEntityFromDTO(requestDTO, product);
        return productMapper.toResponseDTO(productRepository.save(product));
    }

    @Transactional
    public void deleteProduct(UUID id) {
        Product product = findActiveProduct(id);
        product.setDeleted(true);
        productRepository.save(product);
    }

    private Product findActiveProduct(UUID id) {
        return productRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found."));
    }
}
