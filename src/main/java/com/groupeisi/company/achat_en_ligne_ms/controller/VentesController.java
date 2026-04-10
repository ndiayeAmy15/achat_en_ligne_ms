package com.groupeisi.company.achat_en_ligne_ms.controller;
import com.groupeisi.company.achat_en_ligne_ms.dto.Ventes;
import com.groupeisi.company.achat_en_ligne_ms.service.IVenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ventes")
@RequiredArgsConstructor
public class VentesController {
    private final IVenteService venteService;

    @GetMapping
    public ResponseEntity<List<Ventes>> getVente(){return new ResponseEntity<>(venteService.getVente(), HttpStatus.OK); }

    @GetMapping("/{id}")
    public ResponseEntity<Ventes> getVentes(@PathVariable Long id){return new ResponseEntity<>(venteService.getById(id),HttpStatus.OK);}

    @PostMapping
    public ResponseEntity<Ventes> createVentes(@Valid @RequestBody Ventes vente){return new ResponseEntity<>(venteService.createVente(vente),HttpStatus.CREATED);}

    @PutMapping("/{id}")
    public ResponseEntity<Ventes> updateVentes(@PathVariable  Long id,@Valid @RequestBody Ventes vente){return new ResponseEntity<>(venteService.updateVente(id,vente),HttpStatus.OK);}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVentes(@PathVariable  Long id) {  venteService.deleteVente(id);  return new ResponseEntity<>("La vente avec l'id : " + id + "  est supprimée avec succès",
            HttpStatus.OK);}
}

