package com.example.middemo.Mapper;

import com.example.middemo.Dto.CategoryDto;
import com.example.middemo.module.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto categoryDto(Category category);
    Category category(CategoryDto categoryDto);
    List<CategoryDto> categoryDtos(List<Category> categories);
}
