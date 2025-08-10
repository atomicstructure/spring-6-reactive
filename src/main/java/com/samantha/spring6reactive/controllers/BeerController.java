package com.samantha.spring6reactive.controllers;


import com.samantha.spring6reactive.models.BeerDTO;
import com.samantha.spring6reactive.services.BeerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class BeerController {

    public static final String BEER_PATH = "api/v2/beer";
    public static final String BEER_PATH_ID = BEER_PATH + "/{beerId}";


    private final BeerService beerService;

    @PutMapping(BEER_PATH_ID)
    ResponseEntity<Object> updateExistingBeer(@PathVariable("beer") Integer beerId,
                                                 @RequestBody BeerDTO beerDTO){
        beerService.updateBeer(beerId, beerDTO).subscribe();

        return ResponseEntity.ok().build();

    }

    @PostMapping(BEER_PATH)
    Mono<ResponseEntity<Void>> createNewBeer(@RequestBody BeerDTO beerDTO) {
        return beerService.saveNewBeer(beerDTO)
                .map(savedDto -> ResponseEntity.created(UriComponentsBuilder
                        .fromUriString("http://localhost:8080/" + BEER_PATH
                        + "/" + savedDto.getId())
                        .build().toUri())
                        .build());
    }

    @GetMapping(BEER_PATH_ID)
    Mono<BeerDTO> getBeerId(@PathVariable Integer beerId) {
        return beerService.getBeerById(beerId);
    }
    @GetMapping(BEER_PATH)
    Flux<BeerDTO> listBeers(){
        return beerService.listBeers();
    }
}
