package com.example.middemo.Controller;

import com.example.middemo.Dto.ItemDto;
import com.example.middemo.Service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
@RestController
@RequiredArgsConstructor
@RequestMapping("/item")
public class ItemController {
    private final ItemService itemService;

    @GetMapping
    public List<ItemDto> getAll(){
        return itemService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDto> getById(
            @PathVariable("id") Long id
    ) {
        try {
            return ResponseEntity.ok(itemService.getById(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public void addItem(
            @RequestBody ItemDto itemDto
    ) {
        itemService.addItem(itemDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemDto> updateItem(@PathVariable("id") Long id, @RequestBody ItemDto itemDto) {
        try {
            return ResponseEntity.ok(itemService.updateById(id, itemDto));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable("id") Long id) {
        itemService.deleteById(id);
    }
}

