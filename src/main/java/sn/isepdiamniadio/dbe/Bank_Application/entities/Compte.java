package sn.isepdiamniadio.dbe.Bank_Application.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numero;

    private Double solde;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
}
