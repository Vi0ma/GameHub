package com.example.miniecommerce.services.impl;

import com.example.miniecommerce.entities.LigneCommandes;
import com.example.miniecommerce.repositories.LigneCommandesRepository;
import com.example.miniecommerce.services.LigneCommandesService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class LigneCommandesServiceImpl implements LigneCommandesService {

    private LigneCommandesRepository ligneCommandesRepository;

    @Override
    public LigneCommandes saveLigneCommandes(LigneCommandes ligneCommandes) {
        return ligneCommandesRepository.save(ligneCommandes);
    }

    @Override
    public LigneCommandes updateLigneCommandes(LigneCommandes ligneCommandes) {
        return ligneCommandesRepository.save(ligneCommandes);
    }

    @Override
    public void deleteLigneCommandes(Long id) {
        ligneCommandesRepository.deleteById(id);
    }

    @Override
    public LigneCommandes getLigneCommandes(Long id) {
        return ligneCommandesRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteAllLigneCommandes() {
        ligneCommandesRepository.deleteAll();
    }

    @Override
    public List<LigneCommandes> getAllLigneCommandes() {
        return ligneCommandesRepository.findAll();
    }
}