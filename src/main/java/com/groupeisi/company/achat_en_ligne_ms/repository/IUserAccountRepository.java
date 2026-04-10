package com.groupeisi.company.achat_en_ligne_ms.repository;

import com.groupeisi.company.achat_en_ligne_ms.dto.UserAccount;
import com.groupeisi.company.achat_en_ligne_ms.entities.UserAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUserAccountRepository extends JpaRepository<UserAccountEntity,Long> {
    public UserAccountEntity findByKeycloakId(String keycloakId);
}
