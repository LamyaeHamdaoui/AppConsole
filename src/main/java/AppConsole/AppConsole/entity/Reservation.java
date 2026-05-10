package AppConsole.AppConsole.entity;

import AppConsole.AppConsole.enums.StatutReservation;
import jakarta.persistence.*;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User infermiere;
    @ManyToOne
    private User patient;
    private String date;
    private String heure;
    @Enumerated(EnumType.STRING)
    private StatutReservation statutReservation;

    public Reservation() {}

    public Reservation(Long id, User infermiere, User patient, String date, String heure, StatutReservation statutReservation) {
        this.id = id;
        this.infermiere = infermiere;
        this.patient = patient;
        this.date = date;
        this.heure = heure;
        this.statutReservation = statutReservation;
    }

    public Long getId() { return id; }
    public User getInfermiere() { return infermiere; }
    public User getPatient() { return patient; }
    public String getDate() { return date; }
    public String getHeure() { return heure; }
    public StatutReservation getStatutReservation() { return statutReservation; }

    public void setId(Long id) { this.id = id; }
    public void setInfermiere(User infermiere) { this.infermiere = infermiere; }
    public void setPatient(User patient) { this.patient = patient; }
    public void setDate(String date) { this.date = date; }
    public void setHeure(String heure) { this.heure = heure; }
    public void setStatutReservation(StatutReservation statutReservation) { this.statutReservation = statutReservation; }
}