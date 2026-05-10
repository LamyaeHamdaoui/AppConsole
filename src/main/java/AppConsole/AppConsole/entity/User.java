package AppConsole.AppConsole.entity;

import AppConsole.AppConsole.enums.Role;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;
    private String motDePasse;
    private String ville;
    @Enumerated(EnumType.STRING)
    private Role role;

    public User() {}

    public User(Long id, String nom, String email, String motDePasse, String ville, Role role) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.ville = ville;
        this.role = role;
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getMotDePasse() { return motDePasse; }
    public String getVille() { return ville; }
    public Role getRole() { return role; }

    public void setId(Long id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setEmail(String email) { this.email = email; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public void setVille(String ville) { this.ville = ville; }
    public void setRole(Role role) { this.role = role; }
}