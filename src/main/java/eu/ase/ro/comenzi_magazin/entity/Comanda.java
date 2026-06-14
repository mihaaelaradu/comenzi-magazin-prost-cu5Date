package eu.ase.ro.comenzi_magazin.entity;

import eu.ase.ro.comenzi_magazin.enums.StareComanda;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "comenzi")
public class Comanda {
    //DATA, CLIENT, STARE
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    Long id;

    private LocalDateTime dataOra;

    private String descriere;

    @Enumerated(EnumType.STRING)
    private StareComanda stare;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;


    public Comanda() {
    }

    public Comanda(LocalDateTime dataOra, String descriere, StareComanda stare, Client client) {
        this.dataOra = dataOra;
        this.descriere = descriere;
        this.stare = stare;
        this.client = client;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDataOra() {
        return dataOra;
    }

    public String getDescriere() {
        return descriere;
    }

    public StareComanda getStare() {
        return stare;
    }

    public Client getClient() {
        return client;
    }

    public void setDataOra(LocalDateTime dataOra) {
        this.dataOra = dataOra;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public void setStare(StareComanda stare) {
        this.stare = stare;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    @Override
    public String toString() {
        return "Comanda{" +
                "id=" + id +
                ", dataOra=" + dataOra +
                ", descriere='" + descriere + '\'' +
                ", stare=" + stare +
                ", client=" + client +
                '}';
    }
}
