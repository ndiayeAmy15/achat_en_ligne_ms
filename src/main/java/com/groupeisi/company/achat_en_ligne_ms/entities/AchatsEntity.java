package com.groupeisi.company.achat_en_ligne_ms.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AchatsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date dateP ;
    private Double quantity;
    @ManyToOne
    @JoinColumn(name = "product_ref")
    private ProduitsEntity product;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserAccountEntity user;


}
