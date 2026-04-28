package ss15.kiemtra.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ss15.kiemtra.model.Artwork;
import ss15.kiemtra.repository.IArtistRepository;

@Controller
@RequiredArgsConstructor
public class ArtistController {
    public final IArtistRepository iArtistRepository;

    @GetMapping("/")
    public String home (Model model){
        model.addAttribute("artist", iArtistRepository.findAll());
        return "home";
    }
    @GetMapping("/add")
    public String showForm(Model model){
        model.addAttribute("Artist", new Artwork());
        return "form-add";
    }
    @PostMapping("/add")
    public String save( @Valid @ModelAttribute("Artist") Artwork artwork,
                        BindingResult result)
    {
        if(result.hasErrors()){
            return "form-add";
        }
        iArtistRepository.save(artwork);
        return "redirect:/";
    }
    @GetMapping("delete/{id}")
    public String delete(@PathVariable Long id){
        iArtistRepository.deleteById(id);
        return "redirect:/";
    }
}
