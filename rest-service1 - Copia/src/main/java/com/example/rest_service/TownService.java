package com.example.rest_service;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

@Service
public class TownService {
    private static final Logger logger = LoggerFactory.getLogger(TownService.class);

    protected File città = new File("allCountries.txt");

    public Località cercaCittà(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            logger.warn("Tentativo di ricerca fallito: l'utente ha inviato un campo vuoto.");
            return null;
        }
        
        logger.warn("Nuova ricerca avviata nel file per la città: '{}'", nome);
        nome = nome.toUpperCase().trim();        

        try (Scanner scanner = new Scanner(città)) {
            while (scanner.hasNextLine()) {
                String riga = scanner.nextLine();
                
                Località l = analizzaRiga(riga);
                
                if (l != null && l.getAliases() != null) {
                    for (String alias : l.getAliases()) {
                        if (alias != null && alias.toUpperCase().trim().equals(nome)) {
                            logger.warn("Città '{}' TROVATA! Nome ufficiale: {}, Stato: {}", 
                                        nome, l.getName(), l.getCountry());
                            return l; 
                        }
                    }
                }
            }         
        } catch (FileNotFoundException e) {
            logger.error("File non trovato", e);
        }

        logger.warn("Ricerca completata: La città '{}' NON è stata trovata nel file.", nome);
        return null;
    }

    private Località analizzaRiga(String riga) {
        if (riga == null || riga.isEmpty()) return null;


        String tempName = "";
        String tempCountry = "";
        ArrayList<String> tempAliases = new ArrayList<>();
        String a = "";
        int cont = 0;
        
        for (int i = 0; i < riga.length(); i++) {
            if (riga.charAt(i) == '\t') {
                cont++;
                continue; 
            }
            if (cont == 9) {
                break;
            }
            if (cont == 1) {
                tempName = tempName + riga.charAt(i);
            }
            if (cont == 3) {
                if (riga.charAt(i) == ',') {
                    if (!a.trim().isEmpty()) tempAliases.add(a.trim());
                    a = "";
                } else if (i + 1 < riga.length() && riga.charAt(i + 1) == '\t') {
                    a = a + riga.charAt(i);
                    if (!a.trim().isEmpty()) tempAliases.add(a.trim());
                    a = "";
                } else {
                    a = a + riga.charAt(i);
                }  
            }
            if (cont == 8) {
                tempCountry = tempCountry + riga.charAt(i);
            }  
        }   
        
        if (tempAliases.isEmpty() && !tempName.isEmpty()) {
            tempAliases.add(tempName.trim());
        }
        
        return new Località(tempName.trim(), tempCountry.trim(), tempAliases);
    }
}