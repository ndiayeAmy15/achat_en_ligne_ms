package com.groupeisi.company.achat_en_ligne_ms.service.impl;

import com.groupeisi.company.achat_en_ligne_ms.dto.Achats;
import com.groupeisi.company.achat_en_ligne_ms.dto.Produits;
import com.groupeisi.company.achat_en_ligne_ms.entities.AchatsEntity;
import com.groupeisi.company.achat_en_ligne_ms.exception.RequestException;
import com.groupeisi.company.achat_en_ligne_ms.mapping.AchatsMapper;
import com.groupeisi.company.achat_en_ligne_ms.mapping.ProduitMapper;
import com.groupeisi.company.achat_en_ligne_ms.repository.IAchatsRepository;
import com.groupeisi.company.achat_en_ligne_ms.repository.IProduitRepository;
import com.groupeisi.company.achat_en_ligne_ms.service.IAchatsService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.hibernate.query.results.internal.Builders.entity;

@Service
@RequiredArgsConstructor
@Slf4j
@CacheConfig(cacheNames = "achats")
public class AchatsService implements IAchatsService {

    private final IAchatsRepository repository;
    private final IProduitRepository iProduitRepository;
    private final AchatsMapper mapper;
    private final ProduitMapper produitsMapper;
    private final MessageSource messageSource;

    @Override
    public List<Achats> getAll() {
        return repository.findAll().stream()
                .map(mapper::toAchats)
                   .collect(Collectors.toList());
    }

    @Override
    @Cacheable(key = "#id")
    public Achats getById(Long id) {
        log.info("Recherche achat id={}", id);
        AchatsEntity achats =repository.findById(id).orElseThrow(() -> {
            log.error(" achat introuvable id={}", id);
            return new EntityNotFoundException(
                    messageSource.getMessage("achat.notfound", new Object[]{id},
                            Locale.getDefault()));
        });
        log.debug("Achat trouvée depuis Redis ou BDD : {}", achats);
        return mapper.toAchats(achats);
    }

    @Override
    public Achats create(Achats achats) {
        log.info("Création achat : {}");
        Achats achats1= mapper.toAchats(repository.save(mapper.fromAchats(achats)));
        Produits produitAchete= produitsMapper.toProduit(iProduitRepository.findByRef(achats.getProduct().getRef()));
        produitAchete.setStock(produitAchete.getStock()-achats1.getQuantity());
        Produits produits =produitsMapper.toProduit(iProduitRepository.save(produitsMapper.fromProduit(produitAchete)));
        return achats1;
    }

    @Override
    @CacheEvict(key = "#id")
    @Transactional
    public void delete(Long id) {
        AchatsEntity entity = repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                messageSource.getMessage("achat.notfound", new Object[] { id },
                        Locale.getDefault())));
        try{
            repository.deleteById(id);
        }catch (Exception e) {
            throw new RequestException(messageSource.getMessage("achat.errordeletion", new Object[] { id },
                    Locale.getDefault()),
                    HttpStatus.CONFLICT);
        }
    }

    @Override
    @Transactional
    public Achats updateAchat(Long id, Achats achats) {
        return repository.findById(id).map(
                entity -> {
                    achats.setId(id);
                    AchatsEntity achatsEntity = mapper.fromAchats(achats);
                    entity.setProduct(achatsEntity.getProduct());
                    entity.setQuantity(achatsEntity.getQuantity());
                    entity.setDateP(achatsEntity.getDateP());
                    entity.setUser(achatsEntity.getUser());
                    return mapper.toAchats(repository.save(achatsEntity));

                }).orElseThrow(() -> new EntityNotFoundException(
                messageSource.getMessage("room.notfound", new Object[] { id },
                        Locale.getDefault())));
    }

}
