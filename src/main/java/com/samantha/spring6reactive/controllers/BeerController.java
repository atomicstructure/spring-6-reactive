package com.samantha.spring6reactive.controllers;


import com.samantha.spring6reactive.domain.Beer;
import com.samantha.spring6reactive.models.BeerDTO;
import com.samantha.spring6reactive.services.BeerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class BeerController {

    public static final String BEER_PATH = "api/v2/beer";
    public static final String BEER_PATH_ID = BEER_PATH + "/{beerId}";


    private final BeerService beerService;

    @GetMapping(BEER_PATH_ID)
    Mono<Beer> getBeerId(@PathVariable Integer beerId) {
        return beerService.getBeerById(beerId);
    }
    @GetMapping(BEER_PATH)
    Flux<Beer> listBeers(){
        return beerService.listBeers();
    }
}
