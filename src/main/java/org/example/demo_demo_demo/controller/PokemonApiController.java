package org.example.demo_demo_demo.controller;


import org.example.demo_demo_demo.model.Pokemon;
import org.example.demo_demo_demo.service.PokemonService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonApiController {

    private final PokemonService pokemonService;
    public PokemonApiController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }
    @GetMapping
    public List<Pokemon> getPokemonList(){
        return pokemonService.getPokemonList();
    }




}
