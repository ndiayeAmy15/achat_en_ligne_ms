package com.groupeisi.company.achat_en_ligne_ms.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProduitsEntity {
    @Id
    private String ref;
    private String name;
    private Double stock;
}
