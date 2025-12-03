package com.example.middemo.Controller;

import com.example.middemo.Dto.CategoryDto;
import com.example.middemo.Dto.ItemDto;
import com.example.middemo.Service.CategoryService;
import com.example.middemo.module.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/item/category")
public class CategoryController {
    private final CategoryService categoryService;
    @GetMapping
    public List<CategoryDto> getAll(){
        return categoryService.getAll();
    }
    @GetMapping("/{id}")
    public CategoryDto getbyId(@PathVariable("id") Long id){
        return  categoryService.getById(id);
    }
    @PostMapping
    public void addCategory(@RequestBody CategoryDto categoryDto){
        categoryService.addCategory(categoryDto);
    }
    @PutMapping("/{id}")
    public ResponseEntity<CategoryDto> updateCategory(@RequestBody CategoryDto categoryDto,@PathVariable Long id){
        try {
            return ResponseEntity.ok(categoryService.updateById(id, categoryDto));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public void DeleteItem(@PathVariable Long id){
        categoryService.deleteById(id);
    }
}
