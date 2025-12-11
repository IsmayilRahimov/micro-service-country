package az.ingress.microservicecountry.controller;

import az.ingress.microservicecountry.model.CountryResponse;
import az.ingress.microservicecountry.service.CountryService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryService countryService;


    @GetMapping("/getAll")
    public List<CountryResponse> getAllAvailable(@RequestParam String currency) {
        return countryService.getAvailableCountries(currency);
    }
}
