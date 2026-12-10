
package org.example.demo_demo_demo.repository;

import org.example.demo_demo_demo.model.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PokemonRepository extends JpaRepository<Pokemon, Integer> {

}

