package AppConsole.AppConsole.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "disponibilites")
public class Disponibilite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User infermiere;
    private String jour;
    private String heureDebut;
    private String heureFin;

    public Disponibilite() {}

    public Disponibilite(Long id, User infermiere, String jour, String heureDebut, String heureFin) {
        this.id = id;
        this.infermiere = infermiere;
        this.jour = jour;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
    }

    public Long getId() { return id; }
    public User getInfermiere() { return infermiere; }
    public String getJour() { return jour; }
    public String getHeureDebut() { return heureDebut; }
    public String getHeureFin() { return heureFin; }


    public void setId(Long id) { this.id = id; }
    public void setInfermiere(User infermiere) { this.infermiere = infermiere; }
    public void setJour(String jour) { this.jour = jour; }
    public void setHeureDebut(String heureDebut) { this.heureDebut = heureDebut; }
    public void setHeureFin(String heureFin) { this.heureFin = heureFin; }
}