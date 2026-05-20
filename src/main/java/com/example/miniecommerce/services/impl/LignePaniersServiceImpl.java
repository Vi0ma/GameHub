package com.example.miniecommerce.services.impl;

import com.example.miniecommerce.entities.LignePaniers;
import com.example.miniecommerce.entities.Paniers;
import com.example.miniecommerce.entities.Produits;
import com.example.miniecommerce.repositories.LignePaniersRepository;
import com.example.miniecommerce.repositories.PaniersRepository;
import com.example.miniecommerce.repositories.ProduitsRepository;
import com.example.miniecommerce.services.LignePaniersService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LignePaniersServiceImpl implements LignePaniersService {

    private LignePaniersRepository lignePaniersRepository;
    private PaniersRepository paniersRepository;
    private ProduitsRepository produitsRepository;

    @Override
    public LignePaniers saveLignePaniers(LignePaniers lignePaniers) {
        return lignePaniersRepository.save(lignePaniers);
    }

    @Override
    public LignePaniers updateLignePaniers(LignePaniers lignePaniers) {
        return lignePaniersRepository.save(lignePaniers);
    }

    @Override
    public void deleteLignePaniers(Long id) {
        lignePaniersRepository.deleteById(id);
    }

    @Override
    public LignePaniers getLignePaniers(Long id) {
        return lignePaniersRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteAllLignePaniers() {
        lignePaniersRepository.deleteAll();
    }

    @Override
    public List<LignePaniers> getAllLignePaniers() {
        return lignePaniersRepository.findAll();
    }

    @Override
    public LignePaniers addProduitToPanier(Long panierId, Long produitId, Integer quantite) {
        Paniers panier = paniersRepository.findById(panierId).orElse(null);
        Produits produit = produitsRepository.findById(produitId).orElse(null);

        if (panier == null || produit == null) {
            return null;
        }

        LignePaniers ligneExistante = null;
        for (LignePaniers lp : lignePaniersRepository.findAll()) {
            if (lp.getPaniers() != null && lp.getPaniers().getId().equals(panierId)
                    && lp.getProduits() != null && lp.getProduits().getId().equals(produitId)) {
                ligneExistante = lp;
                break;
            }
        }

        if (ligneExistante != null) {
            ligneExistante.setQuantite(ligneExistante.getQuantite() + quantite);
            return lignePaniersRepository.save(ligneExistante);
        }

        else {
            LignePaniers nouvelleLigne = new LignePaniers();
            nouvelleLigne.setPaniers(panier);
            nouvelleLigne.setProduits(produit);
            nouvelleLigne.setQuantite(quantite);
            return lignePaniersRepository.save(nouvelleLigne);
        }
    }
}
