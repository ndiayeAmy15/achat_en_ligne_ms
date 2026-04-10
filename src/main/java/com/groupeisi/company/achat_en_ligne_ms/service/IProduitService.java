package com.groupeisi.company.achat_en_ligne_ms.service;

import com.groupeisi.company.achat_en_ligne_ms.dto.Produits;
import com.groupeisi.company.achat_en_ligne_ms.dto.UserAccount;

import java.util.List;

public interface IProduitService {
    List<Produits> getProduit();
    Produits getByRef(String ref);
    Produits createProduit(Produits produits);
    Produits updateProduit(String ref,Produits produits);
    void deleteProduit(String ref);
}
