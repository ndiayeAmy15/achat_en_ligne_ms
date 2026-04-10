package com.groupeisi.company.achat_en_ligne_ms.service;

import com.groupeisi.company.achat_en_ligne_ms.dto.Achats;

import java.util.List;

public interface IAchatsService {
     List<Achats> getAll();
    Achats getById(Long id);
    Achats create(Achats dto);
    void delete(Long id);
    Achats updateAchat(Long id,Achats achats);

}
