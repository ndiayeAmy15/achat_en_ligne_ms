package com.groupeisi.company.achat_en_ligne_ms.controller;

import com.groupeisi.company.achat_en_ligne_ms.dto.Produits;
import com.groupeisi.company.achat_en_ligne_ms.service.IProduitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produits")
@RequiredArgsConstructor
public class ProduitController {
    private final IProduitService produitService;

    @GetMapping
    public ResponseEntity<List<Produits>> getProduits(@AuthenticationPrincipal Jwt jwt) {
        String username = jwt.getClaimAsString("preferred_username");
        // username = "testuser" — vous savez qui fait la requête
        return new ResponseEntity<>(produitService.getProduit(), HttpStatus.OK);
    }

    @GetMapping("/{ref}")
    public ResponseEntity<Produits> getProduitByRef(@PathVariable  String ref){return new ResponseEntity<>(produitService.getByRef(ref),HttpStatus.OK);}
    @PostMapping
    public ResponseEntity<Produits> createProduit(@Valid @RequestBody Produits produits){return new ResponseEntity<>(produitService.createProduit(produits),HttpStatus.CREATED);}
    @PutMapping("/{ref}")
    public ResponseEntity<Produits> updateProduit(@PathVariable  String ref,@Valid @RequestBody Produits produits){return new ResponseEntity<>(produitService.updateProduit(ref,produits),HttpStatus.OK);}
    @DeleteMapping("/{ref}")
    public ResponseEntity<String> deleteProduit(@PathVariable  String ref) {  produitService.deleteProduit(ref);  return new ResponseEntity<>("Le produit avec le ref : " + ref + "  est supprimée avec succès",
            HttpStatus.OK);}
}
