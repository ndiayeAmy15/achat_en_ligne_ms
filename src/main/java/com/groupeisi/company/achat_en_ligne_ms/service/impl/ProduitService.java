package com.groupeisi.company.achat_en_ligne_ms.service.impl;

import com.groupeisi.company.achat_en_ligne_ms.dto.Produits;
import com.groupeisi.company.achat_en_ligne_ms.entities.ProduitsEntity;
import com.groupeisi.company.achat_en_ligne_ms.exception.RequestException;
import com.groupeisi.company.achat_en_ligne_ms.mapping.ProduitMapper;
import com.groupeisi.company.achat_en_ligne_ms.repository.IProduitRepository;
import com.groupeisi.company.achat_en_ligne_ms.service.IProduitService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@CacheConfig(cacheNames = "produits")
public class ProduitService implements IProduitService {

    private final IProduitRepository repository;
    private final ProduitMapper mapper;
    private final MessageSource messageSource;

    @Override
    @Transactional(readOnly = true)
    public List<Produits> getProduit() {
        return repository.findAll().stream()
                .map(mapper::toProduit)
                .collect(Collectors.toList());
    }


    @Override
    @Transactional(readOnly = true)
    @Cacheable(key = "#ref")
    public Produits getByRef(String ref) {
        log.info("Recherche produit ref={}", ref);
        ProduitsEntity produitsEntity= repository.findByRef(ref);
        return mapper.toProduit(produitsEntity)
                ;
    }

    @Override
    @Transactional
    public Produits createProduit(Produits produits) {
        log.info("Création produit {}", produits.getName());
        Optional<ProduitsEntity> existing = Optional.ofNullable(repository.findByRef(produits.getRef()));
        if(existing.isPresent()){
            throw new RequestException(
                    messageSource.getMessage("produit.exists",
                            new Object[]{produits.getRef()}, Locale.getDefault()),
                    HttpStatus.CONFLICT);
        }
        return mapper.toProduit(repository.save(mapper.fromProduit(produits)));
    }

    @Override
    @Transactional
    @CachePut(key = "#ref")
    public Produits updateProduit(String ref, Produits produits) {
        ProduitsEntity entity = repository.findById(ref)
                .orElseThrow(() -> new EntityNotFoundException("Produit introuvable"));

        entity.setName(produits.getName());
        entity.setStock(produits.getStock());
        return mapper.toProduit(repository.save(entity));
    }

    @Override
    @Transactional
    @CachePut(key = "#ref")
    public void deleteProduit(String ref) {
        repository.deleteById(ref);
    }
}
