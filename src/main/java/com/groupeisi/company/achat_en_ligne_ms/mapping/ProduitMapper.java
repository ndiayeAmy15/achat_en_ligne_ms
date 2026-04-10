package com.groupeisi.company.achat_en_ligne_ms.mapping;

import com.groupeisi.company.achat_en_ligne_ms.dto.Produits;
import com.groupeisi.company.achat_en_ligne_ms.entities.ProduitsEntity;
import org.mapstruct.Mapper;

@Mapper
public interface ProduitMapper {
    Produits toProduit(ProduitsEntity produitsEntity);
    ProduitsEntity fromProduit(Produits produits);
}
