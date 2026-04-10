package com.groupeisi.company.achat_en_ligne_ms.dto;

import com.groupeisi.company.achat_en_ligne_ms.entities.UserAccountEntity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Produits {
    private String ref;
    private String name;
    private Double stock;
}
