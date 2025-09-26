package com.du.jpastarship;

import com.du.jpastarship.entity.Starship;
import com.du.jpastarship.repository.StarshipRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class JpaStarshipApplicationTests {

    @Autowired
    private StarshipRepository starshipRepository;


	@Test
	void addStarship() {
		Starship starship = Starship.builder()
                .name("Devastator")
                .length(1600)
                .height(455.40)
                .type("Imperial I-class Destroyer")
                .maker("Kuat Drive Yards")
                .oner("Galactic Empire")
                .build();
        starshipRepository.save(starship);
	}

}
