package eu.ase.ro.comenzi_magazin.repository;

import eu.ase.ro.comenzi_magazin.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client,Long> {
//    List<Client> findByNumeContainingIgnoreCase(String name);
}
