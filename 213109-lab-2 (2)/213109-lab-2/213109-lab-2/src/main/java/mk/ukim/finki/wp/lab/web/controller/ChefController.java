package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.enumerations.Gender;
import mk.ukim.finki.wp.lab.service.ChefService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/chefs")
public class ChefController {
    private final ChefService chefService;

    public ChefController(ChefService chefService) {
        this.chefService = chefService;
    }

    @GetMapping
    public String getChefsPage(@RequestParam(required = false) String error, Model model) {

        if (error != null && !error.isEmpty()) {
            model.addAttribute("hasError", true);
            model.addAttribute("error", error);
        }

        model.addAttribute("chefs", chefService.listChefs());
        return "listChefs";
    }
    @GetMapping("/chef-form")
    public String getAddChefPage(Model model) {
        model.addAttribute("chef", null);
        model.addAttribute("genders", Gender.values());
        return "chef-form";
    }

    @GetMapping("/chef-form/{id}")
    public String getEditChefForm(@PathVariable Long id, Model model) {
        Chef chef = chefService.findById(id);
        if (chef == null) {
            return "redirect:/chefs?error=ChefNotFound";
        }
        model.addAttribute("chef", chef);
        model.addAttribute("genders", Gender.values());
        return "chef-form";
    }

    @PostMapping("/add")
    public String saveChef(@RequestParam Long chefId,
                           @RequestParam String firstName,
                           @RequestParam String lastName,
                           @RequestParam String bio,
                           @RequestParam Gender gender) {


        chefService.create(chefId, firstName, lastName, bio, gender);
        return "redirect:/chefs";
    }

    @PostMapping("/edit/{id}")
    public String editChefs(@PathVariable Long id,
                            @RequestParam String firstName,
                            @RequestParam String lastName,
                            @RequestParam String bio,
                            @RequestParam Gender gender) {

        chefService.update(id, firstName, lastName, bio, gender);
        return "redirect:/chefs";
    }

    @GetMapping("/delete/{id}")
    public String deleteChef(@PathVariable Long id) {
        chefService.delete(id);
        return "redirect:/chefs";
    }
}
