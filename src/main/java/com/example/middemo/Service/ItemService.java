package com.example.middemo.Service;

import com.example.middemo.Dto.ItemDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ItemService {
    List<ItemDto> getAll();
    ItemDto getById(Long id);
    ItemDto addItem(ItemDto itemDto);
    ItemDto updateById(Long id, ItemDto itemDto);
    boolean deleteById(Long id);
}
