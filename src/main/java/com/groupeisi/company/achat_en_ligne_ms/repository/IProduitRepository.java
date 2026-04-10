package com.groupeisi.company.achat_en_ligne_ms.repository;

import com.groupeisi.company.achat_en_ligne_ms.dto.Produits;
import com.groupeisi.company.achat_en_ligne_ms.entities.ProduitsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProduitRepository extends JpaRepository<ProduitsEntity,String> {
    ProduitsEntity findByRef(String ref);

}
