package com.groupeisi.company.achat_en_ligne_ms.dto;


import com.groupeisi.company.achat_en_ligne_ms.entities.AchatsEntity;
import com.groupeisi.company.achat_en_ligne_ms.entities.ProduitsEntity;
import com.groupeisi.company.achat_en_ligne_ms.entities.VentesEntity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAccount {
    private Long id;
    @NotNull(message = "L'email ne doit pas etre null")
    private String email;
    @NotNull(message = "Le mot de passe  ne doit pas etre null")
    private String password;
    @NotNull(message = "L'username ne doit pas etre null")
    private String username;
    private String keycloakId;
//    private List<Achats> achats;
//    private List<Ventes> ventes;
}

