package com.ecommerce.productservice.mapper;

import com.ecommerce.productservice.dto.CategoryDto;
import com.ecommerce.productservice.entity.Category;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CategoryMapper {
    public CategoryDto toDto(Category category)
    {
        return CategoryDto.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .parentId(category.getParentId())
                .build();
    }
    public Category toEntity(CategoryDto dto)
    {
        return Category.builder()
                .parentId(dto.getParentId())
                .description(dto.getDescription())
                .name(dto.getName())
                .build();

    }
}
