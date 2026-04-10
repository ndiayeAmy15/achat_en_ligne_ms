package com.groupeisi.company.achat_en_ligne_ms.service;

import com.groupeisi.company.achat_en_ligne_ms.dto.Ventes;
import com.groupeisi.company.achat_en_ligne_ms.dto.Ventes;

import java.util.List;

public interface IVenteService {
    List<Ventes> getVente();
    Ventes getById(Long id);
    Ventes createVente(Ventes Ventes);
    Ventes updateVente(Long id,Ventes Ventes);
    void deleteVente(Long id);
}
