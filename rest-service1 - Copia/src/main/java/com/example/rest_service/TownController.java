package com.example.rest_service;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 

@CrossOrigin(origins = "*")
public class TownController {

    private final TownService townService;

    public TownController(TownService townService) {
        this.townService = townService;
    }

    @GetMapping("/cerca")
    public Object cerca(
            @RequestParam(value = "nome") String nome,
            @RequestParam(value = "ruolo", required = false, defaultValue = "utente") String ruolo) {
        
        Località risultato = townService.cercaCittà(nome);
        
        if (risultato == null) {
            return null;
        }
        
        if ("utente".equalsIgnoreCase(ruolo) && !"IT".equalsIgnoreCase(risultato.getCountry())) {
            return "Accesso Negato: Gli utenti standard possono vedere solo località Italiane (IT).";
        }
        
        return risultato; 
    }
}