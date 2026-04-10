package com.groupeisi.company.achat_en_ligne_ms.dto;

import com.groupeisi.company.achat_en_ligne_ms.entities.ProduitsEntity;
import com.groupeisi.company.achat_en_ligne_ms.entities.UserAccountEntity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Achats {

    private Long id;
    private Date dateP ;
    private Double quantity;
    private Produits product;
    private UserAccount user;
}
