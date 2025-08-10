package com.samantha.spring6reactive.mappers;


import com.samantha.spring6reactive.domain.Beer;
import com.samantha.spring6reactive.models.BeerDTO;
import org.mapstruct.Mapper;

@Mapper
public interface BeerMapper {

    Beer beerDtoToBeer(BeerDTO dto);

    BeerDTO beerToBeerDto(Beer beer);
}
