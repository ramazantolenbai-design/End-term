package com.example.middemo;

import com.example.middemo.Dto.CategoryDto;
import com.example.middemo.Mapper.CategoryMapper;
import com.example.middemo.module.Category;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class CategoryMapperTest {
    @Autowired
    private CategoryMapper categoryMapper;

    @Test
    void ConventDtoEntity(){
        Category category = new Category(1L,"SmartPhone");
        CategoryDto categoryDto = categoryMapper.categoryDto(category);

        Assertions.assertNotNull(categoryDto);
        Assertions.assertNotNull(categoryDto.getId());
        Assertions.assertNotNull(categoryDto.getName());
        Assertions.assertEquals(categoryDto.getId(),category.getId());
        Assertions.assertEquals(categoryDto.getName(),category.getName());
    }
}
