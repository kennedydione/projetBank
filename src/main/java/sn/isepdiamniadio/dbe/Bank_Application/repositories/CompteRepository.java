package sn.isepdiamniadio.dbe.Bank_Application.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.isepdiamniadio.dbe.Bank_Application.entities.Compte;

import java.util.Optional;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    Optional<Compte> findByNumero(String numero);
}
