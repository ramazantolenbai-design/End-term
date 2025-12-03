package com.example.middemo.Service;

import com.example.middemo.Dto.CategoryDto;

import java.util.List;

public interface CategoryService {
    List<CategoryDto> getAll();
    CategoryDto getById(Long id);
    CategoryDto addCategory(CategoryDto categoryDto);
    CategoryDto updateById(Long id, CategoryDto categoryDto);
    void deleteById(Long id);
}
