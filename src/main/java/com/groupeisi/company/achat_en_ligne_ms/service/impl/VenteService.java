package com.groupeisi.company.achat_en_ligne_ms.service.impl;

import com.groupeisi.company.achat_en_ligne_ms.dto.Produits;
import com.groupeisi.company.achat_en_ligne_ms.dto.Ventes;
import com.groupeisi.company.achat_en_ligne_ms.entities.VentesEntity;
import com.groupeisi.company.achat_en_ligne_ms.exception.RequestException;
import com.groupeisi.company.achat_en_ligne_ms.mapping.AchatsMapper;
import com.groupeisi.company.achat_en_ligne_ms.mapping.ProduitMapper;
import com.groupeisi.company.achat_en_ligne_ms.mapping.VenteMapper;
import com.groupeisi.company.achat_en_ligne_ms.repository.IProduitRepository;
import com.groupeisi.company.achat_en_ligne_ms.repository.IVenteRepository;
import com.groupeisi.company.achat_en_ligne_ms.service.IVenteService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Key;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@CacheConfig(cacheNames = "ventes")
@RequiredArgsConstructor
public class VenteService implements IVenteService {
    private final IVenteRepository iVenteRepository;
    private final VenteMapper venteMapper;
    private final MessageSource messageSource;
    private final IProduitRepository iProduitRepository;
    private final ProduitMapper produitsMapper;
    @Override
    @Transactional
    public List<Ventes> getVente() {
        return iVenteRepository.findAll().stream().map(venteMapper::toVente).collect(Collectors.toList());
    }

    @Override
    @Transactional
    @Cacheable(key = "#id")
    public Ventes getById(Long id) {
        Ventes vente= venteMapper.toVente(iVenteRepository.findById(id).
                orElseThrow(() -> {
                    log.error(" vente introuvable id={}", id);
                    return new EntityNotFoundException(
                            messageSource.getMessage("vente.notfound", new Object[]{id},
                                    Locale.getDefault()));
                }));
        log.debug("Vente trouvée depuis Redis ou BDD : {}", vente);
        return vente;
    }

    @Override
    @Transactional
    public Ventes createVente(Ventes ventes) {
        Ventes vente =venteMapper.toVente(iVenteRepository.save(venteMapper.fromVente(ventes)));
        Produits produitVendu= produitsMapper.toProduit(iProduitRepository.findByRef(vente.getProduct().getRef()));
        produitVendu.setStock(produitVendu.getStock()-vente.getQuantity());
        Produits produits =produitsMapper.toProduit(iProduitRepository.save(produitsMapper.fromProduit(produitVendu)));
        return vente;
    }

    @Override
    @Transactional
    public Ventes updateVente(Long id, Ventes ventes) {
        return iVenteRepository.findById(id).
                map(entity -> {
                    VentesEntity ventesEntity = venteMapper.fromVente(ventes);
                    ventes.setId(id);
                    entity.setDateP(ventesEntity.getDateP());
                    entity.setProduct(ventesEntity.getProduct());
                    entity.setUser(ventesEntity.getUser());
                    entity.setQuantity(ventesEntity.getQuantity());
                    return venteMapper.toVente(iVenteRepository.save(entity));
                }).orElseThrow(() -> new EntityNotFoundException(
                messageSource.getMessage("vente.notfound", new Object[] { id },
                        Locale.getDefault())));
    }

    @Override
    @Transactional
    @CacheEvict(key = "#id")
    public void deleteVente(Long id) {
        VentesEntity entity = iVenteRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                messageSource.getMessage("vente.notfound", new Object[] { id },
                        Locale.getDefault())));
        try{
            iVenteRepository.delete(entity);
        }catch (Exception e) {
            throw new RequestException(messageSource.getMessage("vente.errordeletion", new Object[] { id },
                    Locale.getDefault()),
                    HttpStatus.CONFLICT);
        }
    }
}
