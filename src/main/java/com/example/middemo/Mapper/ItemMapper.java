package com.example.middemo.Mapper;

import com.example.middemo.Dto.ItemDto;
import com.example.middemo.module.Item;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemMapper {
    Item item(ItemDto itemDto);
    ItemDto itemDto(Item item);
    List<ItemDto> itemDtos(List<Item> items);
}
