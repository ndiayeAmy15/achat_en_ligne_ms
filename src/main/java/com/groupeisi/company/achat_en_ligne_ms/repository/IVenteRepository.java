package com.groupeisi.company.achat_en_ligne_ms.repository;

import com.groupeisi.company.achat_en_ligne_ms.dto.Ventes;
import com.groupeisi.company.achat_en_ligne_ms.entities.VentesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVenteRepository extends JpaRepository<VentesEntity,Long> {
}
