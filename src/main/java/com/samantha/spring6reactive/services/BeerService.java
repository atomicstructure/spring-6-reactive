package com.samantha.spring6reactive.services;

import com.samantha.spring6reactive.domain.Beer;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BeerService {

    Flux<Beer> listBeers();

    Mono<Beer> getBeerById(Integer beerId);
}

