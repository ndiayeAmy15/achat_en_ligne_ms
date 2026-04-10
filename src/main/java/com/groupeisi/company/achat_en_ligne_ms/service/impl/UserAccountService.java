package com.groupeisi.company.achat_en_ligne_ms.service.impl;
import com.groupeisi.company.achat_en_ligne_ms.dto.UserAccount;
import com.groupeisi.company.achat_en_ligne_ms.mapping.UserAccountMapper;
import com.groupeisi.company.achat_en_ligne_ms.repository.IUserAccountRepository;
import com.groupeisi.company.achat_en_ligne_ms.service.IUserAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@CacheConfig(cacheNames = "userAccount")
public class UserAccountService implements IUserAccountService {

    private final IUserAccountRepository repository;
    private final UserAccountMapper mapper;
    @Override
    public UserAccount register(UserAccount userAccount) {
       return null;
    }

    @Override
    public Map<String, String> login(UserAccount dto) {
        return null;
    }

    @Override
    public UserAccount findByKeycloakId(String keycloakId) {
        return null;
    }

    @Override
    public List<UserAccount> getUser() {
        return repository.findAll().stream()
                .map(mapper::toUserAccount)
                .collect(Collectors.toList());
    }

//    private final IUserAccountRepository userRepository;
//    private final UserAccountMapper userMapper;
//    private final MessageSource messageSource;
//    private final KeycloakService keycloakService;
//
//    @Value("${keycloak.server-url}")
//    private String serverUrl;
//
//    @Value("${keycloak.realm}")
//    private String realm;
//
//    @Value("${keycloak.client-id}")
//    private String clientId;
//
//    @Value("${keycloak.client-secret}")
//    private String clientSecret;
//
//    @Override
//    public UserAccount register(UserAccount userAccount) {
//        // 1. Créer dans Keycloak → récupérer l'ID
//        String keycloakId= keycloakService.createUser(
//                userAccount.getEmail(),
//                userAccount.getPassword(),
//                userAccount.getUsername());
//        // 2. Sauvegarder dans votre base MySQL
//        UserAccountEntity entity=userMapper.fromUserAccount(userAccount);
//        entity.setKeycloakId(keycloakId);
//        // Ne jamais stocker le mot de passe en clair !
//        entity.setPassword(null);
//        userRepository.save(entity);
//        return userMapper.toUserAccount(entity);
//    }
//
//    // CONNEXION — appelle Keycloak et retourne le token
//    @Override
//    public Map<String, String> login(UserAccount userAccount) {
//        try {
//            // Appelle directement l'endpoint token de Keycloak
//            Keycloak keycloak= KeycloakBuilder.builder()
//            .serverUrl(serverUrl)
//                    .realm(realm)
//                    .clientId(clientId)
//                    .clientSecret(clientSecret)
//                    .username(userAccount.getUsername())
//                    .password(userAccount.getPassword())
//                    .grantType(OAuth2Constants.PASSWORD)
//            .build();
//
//            AccessTokenResponse token = keycloak
//                    .tokenManager()
//                    .getAccessToken();
//
//            Map<String, String> response = new HashMap<>();
//            response.put("access_token", token.getToken());
//            response.put("refresh_token", token.getRefreshToken());
//            response.put("expires_in",
//                    String.valueOf(token.getExpiresIn()));
//
//            return response;
//
//        } catch (Exception e) {
//            throw new RuntimeException("Login invalide : "
//                    + e.getMessage());
//        }
//
//    }
//
//    @Override
//    public UserAccount findByKeycloakId(String keycloakId) {
//        return userMapper.toUserAccount(userRepository.findByKeycloakId(keycloakId));
//    }

}
