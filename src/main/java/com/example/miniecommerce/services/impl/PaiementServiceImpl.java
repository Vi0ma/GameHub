package com.example.miniecommerce.services.impl;

import com.example.miniecommerce.entities.Paiements;
import com.example.miniecommerce.repositories.PaiementsRepository;
import com.example.miniecommerce.services.PaiementService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class PaiementServiceImpl implements PaiementService {

    private PaiementsRepository paiementsRepository;

    @Override
    public Paiements savePaiements(Paiements paiements) {
        return paiementsRepository.save(paiements);
    }

    @Override
    public Paiements updatePaiements(Paiements paiements) {
        return paiementsRepository.save(paiements);
    }

    @Override
    public void deletePaiements(Long id) {
        paiementsRepository.deleteById(id);
    }

    @Override
    public Paiements getPaiements(Long id) {
        return paiementsRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteAllPaiements() {
        paiementsRepository.deleteAll();
    }

    @Override
    public List<Paiements> getAllPaiements() {
        return paiementsRepository.findAll();
    }
}
