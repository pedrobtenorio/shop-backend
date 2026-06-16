package com.ace5.shop.mapper;

import com.ace5.shop.dto.RegisterRequestDTO;
import com.ace5.shop.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "password", ignore = true)
    User toEntity(RegisterRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "password", ignore = true)
    void updateEntityFromDTO(RegisterRequestDTO requestDTO, @MappingTarget User user);
}
