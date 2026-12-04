package ma.emsi.banque.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ma.emsi.banque.entity.Compte;
import ma.emsi.banque.entity.TypeCompte;
import ma.emsi.banque.repository.CompteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * TP8 : API REST bancaire avec Spring MVC {@code @RestController} (JSON + XML).
 */
@RestController
@RequestMapping("/api/comptes")
@Tag(name = "Comptes", description = "Gestion des comptes bancaires")
public class CompteController {

    private final CompteRepository compteRepository;

    public CompteController(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @Operation(summary = "Liste de tous les comptes")
    @GetMapping(produces = {"application/json", "application/xml"})
    public List<Compte> getAllComptes() {
        return compteRepository.findAll();
    }

    @Operation(summary = "Recuperer un compte par identifiant")
    @GetMapping(value = "/{id}", produces = {"application/json", "application/xml"})
    public ResponseEntity<Compte> getCompteById(@PathVariable Long id) {
        return compteRepository.findById(id)
                .map(c -> ResponseEntity.ok().body(c))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Creer un compte")
    @PostMapping(consumes = {"application/json", "application/xml"},
            produces = {"application/json", "application/xml"})
    public ResponseEntity<Compte> createCompte(@RequestBody Compte compte) {
        compte.setId(null);
        return ResponseEntity.status(201).body(compteRepository.save(compte));
    }

    @Operation(summary = "Mettre a jour un compte")
    @PutMapping(value = "/{id}", consumes = {"application/json", "application/xml"},
            produces = {"application/json", "application/xml"})
    public ResponseEntity<Compte> updateCompte(@PathVariable Long id, @RequestBody Compte compteDetails) {
        return compteRepository.findById(id)
                .map(c -> {
                    c.setSolde(compteDetails.getSolde());
                    c.setDateCreation(compteDetails.getDateCreation());
                    c.setType(compteDetails.getType());
                    return ResponseEntity.ok(compteRepository.save(c));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Supprimer un compte")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompte(@PathVariable Long id) {
        return compteRepository.findById(id)
                .map(c -> {
                    compteRepository.delete(c);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Liste des comptes d'un type donne")
    @GetMapping(value = "/type/{type}", produces = {"application/json", "application/xml"})
    public List<Compte> getByType(@PathVariable TypeCompte type) {
        return compteRepository.findByType(type);
    }

    @Operation(summary = "Solde total de la banque")
    @GetMapping("/solde-total")
    public double soldeTotal() {
        return compteRepository.findAll().stream().mapToDouble(Compte::getSolde).sum();
    }
}
