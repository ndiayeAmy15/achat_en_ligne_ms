package com.groupeisi.company.achat_en_ligne_ms.service;

import com.groupeisi.company.achat_en_ligne_ms.dto.UserAccount;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

public interface IUserAccountService {
     UserAccount register(UserAccount userAccount);
     Map<String, String> login(UserAccount dto);
     UserAccount findByKeycloakId(String keycloakId);

     List<UserAccount> getUser();
}
