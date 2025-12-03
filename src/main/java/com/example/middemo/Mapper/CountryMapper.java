package com.example.middemo.Mapper;

import com.example.middemo.Dto.CountryDto;
import com.example.middemo.module.Country;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    CountryDto countryDto(Country country);
    Country country(CountryDto countryDto);
    List<CountryDto> countryDtos(List<Country> countries);
}
