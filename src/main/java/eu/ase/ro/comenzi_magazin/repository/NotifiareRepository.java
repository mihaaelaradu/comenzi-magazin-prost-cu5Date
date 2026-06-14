package eu.ase.ro.comenzi_magazin.repository;

import eu.ase.ro.comenzi_magazin.entity.Notificare;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotifiareRepository extends JpaRepository<Notificare, Long> {
//    List<Notificare> findByClientId(Long client);
//    List<Notificare> findByComandaId(Long comanda);
}
