package az.ingress.microservicecountry.service;

import az.ingress.microservicecountry.model.CountryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryService {

    public List<CountryResponse> getAvailableCountries(String currency) {
        if (currency.equals("USD")) {
           List<CountryResponse> countries = new ArrayList<>();
           countries.add(new CountryResponse("USA",BigDecimal.valueOf(5000)));
           countries.add(new CountryResponse("GER",BigDecimal.valueOf(1000)));
                   return countries;
        }
        return new ArrayList<>();
    }
}
