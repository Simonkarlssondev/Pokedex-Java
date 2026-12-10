package org.example.demo_demo_demo.service;
import java.util.List;
import java.util.Optional;
import org.example.demo_demo_demo.model.Pokemon;
import org.example.demo_demo_demo.repository.PokemonRepository;
import org.springframework.stereotype.Service;
import org.example.demo_demo_demo.form.PokemonForm;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository;

    public PokemonService(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }
    public List<Pokemon> getPokemonList(){
        return pokemonRepository.findAll();
    }
    public Optional<Pokemon> findById(int id){
        return pokemonRepository.findById(id);
    }
    public Pokemon create(PokemonForm form) {
        Pokemon pokemon = new Pokemon(
                0,
                form.getName(),
                form.getType()
        );

        return pokemonRepository.save(pokemon);
    }
    public Pokemon update(int id, PokemonForm form) {
        Pokemon pokemon = pokemonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pokemon not found"));

        pokemon.setName(form.getName());
        pokemon.setType(form.getType());

        return pokemonRepository.save(pokemon);
    }
}
