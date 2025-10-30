package sn.isepdiamniadio.dbe.Bank_Application.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.isepdiamniadio.dbe.Bank_Application.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
