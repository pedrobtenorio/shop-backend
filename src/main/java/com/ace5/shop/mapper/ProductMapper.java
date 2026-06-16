package com.ace5.shop.mapper;

import com.ace5.shop.dto.ProductRequestDTO;
import com.ace5.shop.dto.ProductResponseDTO;
import com.ace5.shop.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO toResponseDTO(Product product);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    Product toEntity(ProductRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    void updateEntityFromDTO(ProductRequestDTO requestDTO, @MappingTarget Product product);
}
