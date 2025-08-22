package br.com.fiap.aicharactercreator.character;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/characters")
public class CharacterController {

    private final CharacterService characterService;

    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping
    public String characters(Model model) {
        model.addAttribute("characters", characterService.getAllCharacters());
        return "characters";
    }

    @GetMapping("/new")
    public String newCharacter(Model model) {
        model.addAttribute("character", new Character());
        model.addAttribute("species", Species.values());
        return "new-character";
    }

    @PostMapping("/new")
    public String createCharacter(@Valid Character character, BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("species", Species.values());
            return "new-character";
        }
        characterService.save(character);
        redirect.addFlashAttribute("message", "Personagem criado com sucesso!");
        return "redirect:/characters";
    }
}