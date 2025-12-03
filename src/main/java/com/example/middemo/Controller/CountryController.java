package com.example.middemo.Controller;

import com.example.middemo.Dto.CountryDto;
import com.example.middemo.Service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/item/country")
public class CountryController {
    private final CountryService countryService;
    @GetMapping
    public List<CountryDto> GetAll(){
        return countryService.getAll();
    }
    @GetMapping("/{id}")
    public CountryDto getById(@PathVariable Long id){
        return countryService.getById(id);
    }
    @PostMapping
    public void AddCountry(@RequestBody CountryDto countryDto){
        countryService.addCountry(countryDto);
    }
    @PutMapping("/{id}")
    public ResponseEntity<CountryDto> updateItem(@PathVariable Long id,@RequestBody CountryDto countryDto){
        try {
            return ResponseEntity.ok(countryService.updateById(id,countryDto));
        } catch (NoSuchElementException e){
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public void DeleteCountry(@PathVariable Long id){
        countryService.deleteById(id);
    }

}
