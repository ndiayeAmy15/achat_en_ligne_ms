package com.groupeisi.company.achat_en_ligne_ms.mapping;

import com.groupeisi.company.achat_en_ligne_ms.dto.Achats;
import com.groupeisi.company.achat_en_ligne_ms.entities.AchatsEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AchatsMapper {

    Achats toAchats(AchatsEntity achatsEntity);
    AchatsEntity fromAchats(Achats achats);
}
