package org.example.demo_demo_demo.controller;
import org.example.demo_demo_demo.model.Pokemon;
import org.example.demo_demo_demo.service.PokemonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.example.demo_demo_demo.form.PokemonForm;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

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
    @GetMapping("/pokemon/{id}")
    public String pokemonDetails(@PathVariable int id, Model model) {

        Pokemon pokemon = pokemonService.findById(id).orElse(null);

        if (pokemon == null) {
            return "redirect:/";
        }

        model.addAttribute("pokemon", pokemon);

        return "detail";
    }
    @GetMapping("/pokemon/new")
    public String showCreateForm(Model model) {
        model.addAttribute("pokemonForm", new PokemonForm());
        return "pokemon/form";
    }
    @PostMapping("/pokemon")
    public String createPokemon(
            @Valid @ModelAttribute("pokemonForm") PokemonForm form,
            BindingResult result) {

        if (result.hasErrors()) {
            return "pokemon/form";
        }

        Pokemon savedPokemon = pokemonService.create(form);

        return "redirect:/pokemon/" + savedPokemon.getId();
    }
    @GetMapping("/pokemon/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model) {

        Pokemon pokemon = pokemonService.findById(id).orElse(null);

        if (pokemon == null) {
            return "redirect:/";
        }

        PokemonForm form = new PokemonForm();
        form.setName(pokemon.getName());
        form.setType(pokemon.getType());

        model.addAttribute("pokemonForm", form);
        model.addAttribute("pokemonId", id);

        return "pokemon/edit";
    }
    @PostMapping("/pokemon/{id}/edit")
    public String updatePokemon(
            @PathVariable int id,
            @Valid @ModelAttribute("pokemonForm") PokemonForm form,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("pokemonId", id);
            return "pokemon/edit";
        }

        Pokemon updatedPokemon = pokemonService.update(id, form);

        return "redirect:/pokemon/" + updatedPokemon.getId();
    }


}