package com.example.middemo.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class CountryDto {
    private Long id;
    private String name;
    private String code;
}
