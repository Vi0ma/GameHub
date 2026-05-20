package com.example.miniecommerce.services.impl;

import com.example.miniecommerce.entities.Paniers;
import com.example.miniecommerce.entities.Utilisateurs;
import com.example.miniecommerce.entities.LignePaniers;
import com.example.miniecommerce.repositories.LignePaniersRepository;
import com.example.miniecommerce.repositories.PaniersRepository;
import com.example.miniecommerce.repositories.UtilisateursRepository;
import com.example.miniecommerce.services.PaniersService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class PaniersServiceImpl implements PaniersService {

    private PaniersRepository paniersRepository;
    private UtilisateursRepository utilisateursRepository;
    private LignePaniersRepository lignePaniersRepository;

    @Override
    public Paniers savePaniers(Paniers paniers) {
        return paniersRepository.save(paniers);
    }

    @Override
    public Paniers updatePaniers(Paniers paniers) {
        return paniersRepository.save(paniers);
    }

    @Override
    public void deletePaniers(Long id) {
        paniersRepository.deleteById(id);
    }

    @Override
    public Paniers getPaniers(Long id) {
        return paniersRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteAllPaniers() {
        paniersRepository.deleteAll();
    }

    @Override
    public List<Paniers> getAllPaniers() {
        return paniersRepository.findAll();
    }

    @Override
    public Paniers getOrCreatePanierForUtilisateur(Long utilisateurId) {
        Utilisateurs user = utilisateursRepository.findById(utilisateurId).orElse(null);
        if (user == null) {
            return null;
        }

        Paniers panier = null;
        for (Paniers p : paniersRepository.findAll()) {
            if (p.getUtilisateurs() != null && p.getUtilisateurs().getId().equals(utilisateurId)) {
                panier = p;
                break;
            }
        }

        if (panier == null) {
            panier = new Paniers();
            panier.setDate(new Date());
            panier.setUtilisateurs(user);
            panier.setLignePaniers(new ArrayList<>());
            panier = paniersRepository.save(panier);
        }

        return panier;
    }

    @Override
    public Double calculateTotal(Long panierId) {
        Paniers panier = paniersRepository.findById(panierId).orElse(null);
        if (panier == null || panier.getLignePaniers() == null) {
            return 0.0;
        }

        double total = 0.0;
        for (LignePaniers lp : panier.getLignePaniers()) {
            if (lp.getProduits() != null && lp.getProduits().getPrix() != null) {
                total += lp.getProduits().getPrix() * lp.getQuantite();
            }
        }
        return total;
    }

    @Override
    public void clearPanier(Long panierId) {
        Paniers panier = paniersRepository.findById(panierId).orElse(null);
        if (panier != null) {
            if (panier.getLignePaniers() != null && !panier.getLignePaniers().isEmpty()) {
                lignePaniersRepository.deleteAll(panier.getLignePaniers());
                panier.getLignePaniers().clear();
            }
            paniersRepository.save(panier);
        }
    }
}