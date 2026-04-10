package com.groupeisi.company.achat_en_ligne_ms.controller;

//import com.groupeisi.company.achat_en_ligne_ms.dto.UserAccount;
//import com.groupeisi.company.achat_en_ligne_ms.mapping.UserAccountMapper;
//import com.groupeisi.company.achat_en_ligne_ms.repository.IUserAccountRepository;
//import com.groupeisi.company.achat_en_ligne_ms.service.IUserAccountService;
//import jakarta.validation.Valid;
import com.groupeisi.company.achat_en_ligne_ms.dto.UserAccount;
import com.groupeisi.company.achat_en_ligne_ms.service.IUserAccountService;
import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.stereotype.Controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserAccountController {


        private final IUserAccountService userAccountService;
        @GetMapping
        public ResponseEntity<List<UserAccount>> getAll(){return new ResponseEntity<>(userAccountService.getUser(), HttpStatus.OK); }

//
//    @PostMapping("/register")
//    public ResponseEntity<UserAccount> register(@RequestBody @Valid UserAccount userAccount){return new ResponseEntity<>(userAccountService.register(userAccount),HttpStatus.CREATED);}
//
//    @PostMapping("/login")
//    public ResponseEntity<Map<String, String>> login(@RequestBody UserAccount userAccount){return new ResponseEntity<>(userAccountService.login(userAccount),HttpStatus.OK);}
//
//    @GetMapping("/me")
//    public ResponseEntity<UserAccount> getMe(@AuthenticationPrincipal Jwt jwt) {
//        String keycloakId = jwt.getSubject();
//        return ResponseEntity.ok(userAccountService.findByKeycloakId(keycloakId));
    //}
}
