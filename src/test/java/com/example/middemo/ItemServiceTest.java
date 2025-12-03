package com.example.middemo;

import com.example.middemo.Dto.ItemDto;
import com.example.middemo.Service.ItemService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

@SpringBootTest
@ExtendWith(SpringExtension.class)
public class ItemServiceTest {
    @Autowired
    private ItemService itemService;
    @Test
    void getAll(){
        List<ItemDto> itemDtos = itemService.getAll();

        Assertions.assertNotNull(itemDtos);

        Assertions.assertNotEquals(0, itemDtos.size());

        for (ItemDto dto : itemDtos) {
            Assertions.assertNotNull(dto);

            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getName());
            Assertions.assertNotNull(dto.getDescription());
            Assertions.assertNotNull(dto.getPrice());
            Assertions.assertNotNull(dto.getCategory());
            Assertions.assertNotNull(dto.getCountries());
        }
    }

}
