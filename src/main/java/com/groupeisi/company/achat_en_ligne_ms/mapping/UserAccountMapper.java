package com.groupeisi.company.achat_en_ligne_ms.mapping;

import com.groupeisi.company.achat_en_ligne_ms.dto.UserAccount;
import com.groupeisi.company.achat_en_ligne_ms.entities.UserAccountEntity;
import org.mapstruct.Mapper;

@Mapper
public interface UserAccountMapper {
     UserAccount toUserAccount(UserAccountEntity userAccountEntity);
     UserAccountEntity fromUserAccount(UserAccount userAccount);

}
