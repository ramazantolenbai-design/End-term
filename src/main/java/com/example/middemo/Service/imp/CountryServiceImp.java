package com.example.middemo.Service.imp;

import com.example.middemo.Dto.CountryDto;
import com.example.middemo.Mapper.CountryMapper;
import com.example.middemo.Repository.CountryRepository;
import com.example.middemo.Service.CountryService;
import com.example.middemo.module.Country;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CountryServiceImp implements CountryService {
    private CountryRepository countryRepository;
    private CountryMapper countryMapper;
    @Override
    public List<CountryDto> getAll() {
        return countryMapper.countryDtos(countryRepository.findAll());
    }

    @Override
    public CountryDto getById(Long id) {
        return countryMapper.countryDto(countryRepository.findById(id).orElse(null));
    }

    @Override
    public Country addCountry(CountryDto countryDto) {
        return countryRepository.save(countryMapper.country(countryDto));
    }

    @Override
    public CountryDto updateById(Long id, CountryDto countryDto) {
        Country country = countryMapper.country(countryDto);
        Country UpdateCountry = countryRepository.findById(id).orElse(null);
        UpdateCountry.setName(country.getName());
        UpdateCountry.setCode(country.getCode());
        return countryMapper.countryDto(UpdateCountry);
    }

    @Override
    public void deleteById(Long id) {
        countryRepository.deleteById(id);
    }
}
