package com.example.middemo.Dto;

import com.example.middemo.module.Category;
import com.example.middemo.module.Country;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Data
@AllArgsConstructor
public class ItemDto {
    private Long id;
    private String name;
    private String description;
    private float price;
    private CategoryDto category;
    private List<CountryDto> countries;
}
