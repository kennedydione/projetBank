package sn.isepdiamniadio.dbe.Bank_Application.service;

import org.springframework.stereotype.Service;
import sn.isepdiamniadio.dbe.Bank_Application.entities.Client;
import sn.isepdiamniadio.dbe.Bank_Application.entities.Compte;
import sn.isepdiamniadio.dbe.Bank_Application.repositories.ClientRepository;
import sn.isepdiamniadio.dbe.Bank_Application.repositories.CompteRepository;

import java.util.List;

@Service
public class BankService {
    private final ClientRepository clientRepo;
    private final CompteRepository compteRepo;

    

    public List<Client> getAllClients() {
        return clientRepo.findAll();
    }

    public double getSolde(Long compteId) {
        return compteRepo.findById(compteId)
                .orElseThrow(() -> new RuntimeException("Compte non trouvé"))
                .getSolde();
    }

    public Compte createCompte(Compte compte) {
        return compteRepo.save(compte);
    }

    public void transferer(Long sourceId, Long destId, double montant) {
        Compte source = compteRepo.findById(sourceId)
                .orElseThrow(() -> new RuntimeException("Compte source non trouvé"));
        Compte dest = compteRepo.findById(destId)
                .orElseThrow(() -> new RuntimeException("Compte destinataire non trouvé"));

        if (source.getSolde() < montant) {
            throw new RuntimeException("Solde insuffisant ");
        }

        source.setSolde(source.getSolde() - montant);
        dest.setSolde(dest.getSolde() + montant);
        compteRepo.save(source);
        compteRepo.save(dest);
    }
}
