package io.github.louis.lavalle.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.github.louis.lavalle.services.GorillaRepository;
import io.github.louis.lavalle.models.Gorilla;
import java.util.List;


@RestController
public class GorillaController {
    private final GorillaRepository gorillaRepository;

    public GorillaController(GorillaRepository gorillaRepository) {
        this.gorillaRepository = gorillaRepository;
    }

    @GetMapping("/gorilla1")
	public String gorilla1(){
        gorillaRepository.deleteAll();
        gorillaRepository.save(new Gorilla("Chimp", "Champ"));
        String gorilla_bingo_id = gorillaRepository.save(new Gorilla("Bongo", "Bingo")).getId();
        System.out.println("After creating Chimp Champ and Bongo Bingo");
        for (Gorilla gorilla : gorillaRepository.findAll()) {
            System.out.println(gorilla);
        }
        Gorilla gorilla1 = gorillaRepository.findById(gorilla_bingo_id).orElseThrow();
        gorilla1.setFirstName("Django");
        gorillaRepository.save(gorilla1);
        Gorilla gorilla2 = gorillaRepository.findByFirstName("Chimp");
        gorilla2.setLastName("Tarzan");
        gorillaRepository.save(gorilla2);
        System.out.println("After updateing Django and Tarzan");
        for (Gorilla gorilla : gorillaRepository.findAll()) {
            System.out.println(gorilla);
        }
        gorillaRepository.save(new Gorilla("Chimp", "Jane"));
        List<Gorilla> chimps = gorillaRepository.findWithName("Chimp");
        System.out.println(chimps.size());
        gorillaRepository.delete(gorilla2);
        gorillaRepository.deleteById(gorilla_bingo_id);
        System.out.println("After removing");
        for (Gorilla gorilla : gorillaRepository.findAll()) {
            System.out.println(gorilla);
        }
        return "ok";
    }
}



