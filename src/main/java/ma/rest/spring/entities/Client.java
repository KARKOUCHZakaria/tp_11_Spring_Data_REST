package ma.rest.spring.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;

    @OneToMany(mappedBy = "client")
    private List<Compte> comptes;

    public Client() {
        // No-argument constructor
    }


    public Client(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }
}