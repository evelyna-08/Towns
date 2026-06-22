package com.example.rest_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class UtenteController {

    @Autowired
    private UtenteService utenteService;

   
    @GetMapping("/login")
    public String mostraLogin() {
        return "login"; 
    }

    @PostMapping("/login")
    public String gestisciLogin(@RequestParam String username, @RequestParam String password) {
        boolean loginValido = utenteService.verificaLogin(username, password); 
        
        if (loginValido) {
          
            String ruolo = utenteService.ottieniRuoloDaUsername(username);
            
            return "redirect:/towns?ruolo=" + ruolo; 
        } else {
        	
            return "redirect:/login?errore=true"; 
        }
    }

    @GetMapping("/towns")
    public String mostraCitta(@RequestParam(value = "ruolo", required = true, defaultValue = "utente") String ruolo, org.springframework.ui.Model model) {
        model.addAttribute("ruolo", ruolo);
        return "towns"; 
    }

    @GetMapping("/registra")
    @ResponseBody
    public String registraUtente(@RequestParam String username, @RequestParam String email,@RequestParam String ruolo, @RequestParam String password) {
        utenteService.registraUtente(username, email, ruolo,password); 
        
        return "Registrazione completata con successo per l'utente: " + username;
    }
    @GetMapping("/mostra-registrazione")
    public String mostraPaginaRegistrazione() {
        return "registrazione"; 
    }

    
    @PostMapping("/esegui-registrazione")
    public String eseguiRegistrazione(@RequestParam String username, @RequestParam String email,@RequestParam String ruolo, @RequestParam String password) {     
        utenteService.registraUtente(username, email,ruolo, password); 
        
       
        return "redirect:/login"; 
    }
}