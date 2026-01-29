package io.github.louis.lavalle.controller;

import jakarta.validation.Valid;
import io.github.louis.lavalle.model.Player;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.stereotype.Controller;

@Controller
public class PlayerController implements WebMvcConfigurer {
	@GetMapping("/")
	public String showForm(Player player) {
		return "form";
	}

	@PostMapping("/")
	public String checkPlayer(@Valid Player player, BindingResult bindingResult) {

		if (bindingResult.hasErrors()) {
			return "form";
		}

		return "redirect:/results";
	}
    
    @Override
	public void addViewControllers(ViewControllerRegistry registry) {
		registry.addViewController("/results").setViewName("results");
	}
}










