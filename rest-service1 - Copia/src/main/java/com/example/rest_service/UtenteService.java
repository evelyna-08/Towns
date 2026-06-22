package com.example.rest_service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service 
public class UtenteService {

    private final UtenteRepository utenteRepository;
    private final BCryptPasswordEncoder passwordEncoder;

   
    public UtenteService(UtenteRepository utenteRepository) {
        this.utenteRepository = utenteRepository;
        this.passwordEncoder = new BCryptPasswordEncoder(); 
    }

   
    public boolean registraUtente(String username, String email,String ruolo, String passwordInChiaro) {
        if (utenteRepository.findByUsername(username).isPresent()) {
            return false; 
        }

        String passwordCriptata = passwordEncoder.encode(passwordInChiaro);

        Utente nuovoUtente = new Utente(username, email,ruolo, passwordCriptata);
        utenteRepository.save(nuovoUtente);
        return true; 
    }

    public boolean verificaLogin(String username, String passwordInChiaro) {

        Optional<Utente> utenteOpt = utenteRepository.findByUsername(username);
        
        if (utenteOpt.isEmpty()) {
            return false; 
        }

        Utente utente = utenteOpt.get();
        
        return passwordEncoder.matches(passwordInChiaro, utente.getPasswordHash());
    }
    public String ottieniRuoloDaUsername(String username) {
        Optional<Utente> utenteOpt = utenteRepository.findByUsername(username);
        if (utenteOpt.isPresent()) {
            return utenteOpt.get().getRuolo(); 
        }
        return "utente"; 
    }
}