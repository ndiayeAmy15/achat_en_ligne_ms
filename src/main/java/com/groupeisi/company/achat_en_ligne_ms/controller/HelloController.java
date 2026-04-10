package com.groupeisi.company.achat_en_ligne_ms.controller;

//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
//    // Route publique, accessible sans token
//    @GetMapping("/public/hello")
//    public String publicHello(){
//        return "Bonjour à tous !";
//    }
//
//    // Route protégée, nécessite un token JWT valide
//    @GetMapping("/private/hello")
//    public String privateHello(@AuthenticationPrincipal Jwt jwt){
//        // jwt.getSubject() retourne l'identifiant de l'utilisateur
//        String username = jwt.getClaimAsString("preferred_username");
//        return "Bonjour " + username + " ! Vous êtes authentifié.";
//    }
//
//    // Route accessible uniquement aux admins
//    @GetMapping("/admin/dashboard")
//    @PreAuthorize("hasRole('ADMIN')")
//    public String adminDashboard() {
//        return "Bienvenue sur le dashboard admin !";
//    }

}
