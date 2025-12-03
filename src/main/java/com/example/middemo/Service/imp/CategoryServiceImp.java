package com.example.middemo.Service.imp;

import com.example.middemo.Dto.CategoryDto;
import com.example.middemo.Mapper.CategoryMapper;
import com.example.middemo.Repository.CategoryRepository;
import com.example.middemo.Service.CategoryService;
import com.example.middemo.module.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImp implements CategoryService {
    private CategoryRepository categoryRepository;
    private CategoryMapper categoryMapper;
    @Override
    public List<CategoryDto> getAll() {
        return categoryMapper.categoryDtos(categoryRepository.findAll());
    }

    @Override
    public CategoryDto getById(Long id) {
        return categoryMapper.categoryDto(categoryRepository.findById(id).orElse(null));
    }

    @Override
    public CategoryDto addCategory(CategoryDto categoryDto) {
        return categoryMapper.categoryDto(categoryRepository.save(categoryMapper.category(categoryDto)));
    }

    @Override
    public CategoryDto updateById(Long id, CategoryDto categoryDto) {
        Category category = categoryMapper.category(categoryDto);
        Category updateCategory = categoryRepository.findById(id).orElseThrow(() ->new NoSuchElementException("Not found"));
        updateCategory.setName(category.getName());
        return categoryMapper.categoryDto(categoryRepository.save(updateCategory));
    }

    @Override
    public void deleteById(Long id) {
        categoryRepository.deleteById(id);
    }
}
