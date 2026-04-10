package com.groupeisi.company.achat_en_ligne_ms.mapping;

import com.groupeisi.company.achat_en_ligne_ms.dto.Ventes;
import com.groupeisi.company.achat_en_ligne_ms.entities.VentesEntity;
import org.mapstruct.Mapper;

@Mapper
public interface VenteMapper {
    Ventes toVente(VentesEntity ventesEntity);
    VentesEntity fromVente(Ventes ventes);
}
