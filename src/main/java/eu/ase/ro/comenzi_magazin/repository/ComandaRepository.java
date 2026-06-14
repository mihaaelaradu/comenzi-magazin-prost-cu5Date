package eu.ase.ro.comenzi_magazin.repository;

import eu.ase.ro.comenzi_magazin.entity.Comanda;
import eu.ase.ro.comenzi_magazin.enums.StareComanda;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ComandaRepository extends JpaRepository<Comanda, Long> {
    List<Comanda> findByClientId(Long clientId);
//    List<Comanda> findByDataOraBetween(LocalDateTime start, LocalDateTime end);
    List<Comanda> findByStare(StareComanda stare);

}
