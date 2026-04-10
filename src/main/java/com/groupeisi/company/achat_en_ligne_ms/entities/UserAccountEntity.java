package com.groupeisi.company.achat_en_ligne_ms.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;

    private String username;

    private String password;

    @Column(name = "keycloak_id", unique = true)
    private String keycloakId;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<AchatsEntity> achats;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<VentesEntity> ventes;
}

