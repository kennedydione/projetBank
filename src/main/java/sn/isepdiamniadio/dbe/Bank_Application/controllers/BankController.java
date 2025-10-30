package sn.isepdiamniadio.dbe.Bank_Application.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.isepdiamniadio.dbe.Bank_Application.entities.Client;
import sn.isepdiamniadio.dbe.Bank_Application.entities.Compte;
import sn.isepdiamniadio.dbe.Bank_Application.repositories.ClientRepository;
import sn.isepdiamniadio.dbe.Bank_Application.repositories.CompteRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BankController {

    private final ClientRepository clientRepo;
    private final CompteRepository compteRepo;

    // ✅ GET /clients - accessible à user et admin
    @GetMapping("/clients")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public List<Client> getClients() {
        return clientRepo.findAll();
    }

    // ✅ GET /solde - accessible à user et admin
    @GetMapping("/solde")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> getSolde(@RequestParam String numero) {
        Optional<Compte> compte = compteRepo.findByNumero(numero);
        return compte.<ResponseEntity<?>>map(c -> ResponseEntity.ok(c.getSolde()))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Compte non trouvé"));
    }

    // ✅ POST /create - accessible uniquement à admin
    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createCompte(@RequestBody Compte compte) {
        try {
            Compte saved = compteRepo.save(compte);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erreur lors de la création du compte");
        }
    }


    @PostMapping("/transfere")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> transferer(
            @RequestParam String sourceNumero,
            @RequestParam String destinationNumero,
            @RequestParam Double montant) {

        Optional<Compte> source = compteRepo.findByNumero(sourceNumero);
        Optional<Compte> destination = compteRepo.findByNumero(destinationNumero);

        if (source.isEmpty() || destination.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Compte introuvable");
        }

        Compte src = source.get();
        Compte dest = destination.get();

        if (src.getSolde() < montant) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Solde insuffisant");
        }

        src.setSolde(src.getSolde() - montant);
        dest.setSolde(dest.getSolde() + montant);

        compteRepo.save(src);
        compteRepo.save(dest);

        return ResponseEntity.ok("Transfert effectué avec succès");
    }
}
