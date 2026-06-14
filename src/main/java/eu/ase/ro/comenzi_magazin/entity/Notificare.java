package eu.ase.ro.comenzi_magazin.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notificari")
public class Notificare {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, length = 300)
    private String mesaj;

    @Column(nullable = false)
    private LocalDateTime dataTrimitere;

    @Column(nullable = false)
    private boolean citita;

    @ManyToOne
    @JoinColumn(name = "comanda id", nullable = false)
    private Comanda comanda;


    public Notificare() {
    }

    public Notificare(String mesaj, LocalDateTime dataTrimitere, boolean citita, Comanda comanda) {
        this.mesaj = mesaj;
        this.dataTrimitere = dataTrimitere;
        this.citita = citita;
        this.comanda = comanda;
    }

    @Override
    public String toString() {
        return "Notificare{" +
                "id=" + id +
                ", mesaj='" + mesaj + '\'' +
                ", dataTrimitere=" + dataTrimitere +
                ", citita=" + citita +
                ", comanda=" + comanda +
                '}';
    }
}
