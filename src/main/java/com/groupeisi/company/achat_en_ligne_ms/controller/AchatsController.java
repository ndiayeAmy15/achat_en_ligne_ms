package com.groupeisi.company.achat_en_ligne_ms.controller;

import com.groupeisi.company.achat_en_ligne_ms.dto.Achats;
import com.groupeisi.company.achat_en_ligne_ms.service.IAchatsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/achats")
@RequiredArgsConstructor
public class AchatsController {
    private final IAchatsService achatsService;

    @GetMapping
    public ResponseEntity<List<Achats>> getAchats(){return new ResponseEntity<>(achatsService.getAll(), HttpStatus.OK); }

    @GetMapping("/{id}")
    public ResponseEntity<Achats> getAchat(@PathVariable Long id){return new ResponseEntity<>(achatsService.getById(id),HttpStatus.OK);}
    @PostMapping
    public ResponseEntity<Achats> createAchat(@Valid @RequestBody Achats achat){return new ResponseEntity<>(achatsService.create(achat),HttpStatus.CREATED);}
    @PutMapping("/{id}")
    public ResponseEntity<Achats> updateAchat(@PathVariable  Long id,@Valid @RequestBody Achats achats){return new ResponseEntity<>(achatsService.updateAchat(id,achats),HttpStatus.OK);}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAchat(@PathVariable  Long id) {  achatsService.delete(id);  return new ResponseEntity<>("L'achat avec l'id : " + id + "  est supprimée avec succès",
            HttpStatus.OK);}
}
