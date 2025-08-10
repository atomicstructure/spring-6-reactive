package com.samantha.spring6reactive.repositories;

import com.samantha.spring6reactive.domain.Beer;
import com.samantha.spring6reactive.models.BeerDTO;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface BeerRepository extends ReactiveCrudRepository<Beer, Integer> {

}