package com.du.jpastarship.repository;

import com.du.jpastarship.entity.Starship;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StarshipRepository extends CrudRepository<Starship, Long> {

}
