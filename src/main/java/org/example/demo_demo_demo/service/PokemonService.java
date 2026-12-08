package org.example.demo_demo_demo.service;
import java.util.Optional;
import org.example.demo_demo_demo.model.Pokemon;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PokemonService {
    private final List<Pokemon> pokemonList = List.of(
            new Pokemon(1, "Pikachu", "Electric"),
            new Pokemon(2, "Charmander", "Fire"),
            new Pokemon(3, "Squirtle", "Water")
    );
    public List<Pokemon> getPokemonList() {
        return pokemonList;
    }
    public Optional<Pokemon> findById(int id) {
        return pokemonList.stream().filter(pokemon -> pokemon.getId() == id).findFirst();
    }

}
