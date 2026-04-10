package com.groupeisi.company.achat_en_ligne_ms.repository;

import com.groupeisi.company.achat_en_ligne_ms.dto.Achats;
import com.groupeisi.company.achat_en_ligne_ms.entities.AchatsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAchatsRepository extends JpaRepository<AchatsEntity,Long> {
}
