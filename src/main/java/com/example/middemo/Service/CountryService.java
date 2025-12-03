package com.example.middemo.Service;

import com.example.middemo.Dto.CountryDto;
import com.example.middemo.module.Country;

import java.util.List;

public interface CountryService {
    List<CountryDto> getAll();
    CountryDto getById(Long id);
    Country addCountry(CountryDto countryDto);
    CountryDto updateById(Long id, CountryDto countryDto);
    void deleteById(Long id);
}
