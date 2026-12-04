package org.example.demo_demo_demo.controller;
import org.example.demo_demo_demo.model.Pokemon;
import org.example.demo_demo_demo.service.PokemonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {
    private final PokemonService pokemonService;

    public HomeController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "Pokemon");
        model.addAttribute("message", "This is the start page of my Pokedex!");
        model.addAttribute("pokemonList", pokemonService.getPokemonList());

        return "home";
    }
}