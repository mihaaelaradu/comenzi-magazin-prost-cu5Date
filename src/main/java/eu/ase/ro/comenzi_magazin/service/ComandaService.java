package eu.ase.ro.comenzi_magazin.service;

import eu.ase.ro.comenzi_magazin.entity.Client;
import eu.ase.ro.comenzi_magazin.entity.Comanda;
import eu.ase.ro.comenzi_magazin.entity.Notificare;
import eu.ase.ro.comenzi_magazin.enums.StareComanda;
import eu.ase.ro.comenzi_magazin.repository.ClientRepository;
import eu.ase.ro.comenzi_magazin.repository.ComandaRepository;
import eu.ase.ro.comenzi_magazin.repository.NotifiareRepository;
import eu.ase.ro.comenzi_magazin.request.ComandaRequest;
import eu.ase.ro.comenzi_magazin.response.ComandaResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class ComandaService {
    private final ComandaRepository comandaRepository;
    private final ClientRepository clientRepository;
    private final NotifiareRepository notificareRepository;


    public ComandaService(ComandaRepository comandaRepository, ClientRepository clientRepository, NotifiareRepository notificareRepository) {
        this.comandaRepository = comandaRepository;
        this.clientRepository = clientRepository;
        this.notificareRepository = notificareRepository;
    }

    public ComandaResponse creeazaComanda(ComandaRequest request) {
        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Clientul nu a fost gasit"));

        Comanda comanda = new Comanda(
                LocalDateTime.parse(request.getDataOra()),
                "Descrierea comenzii aici",
                StareComanda.PLASATA,
                client
        );

        Comanda comandaSalvata = comandaRepository.save(comanda);

        Notificare notificare = new Notificare(
                "Comanda ta a fost plasata.",
                LocalDateTime.now(),
                false,
                comanda
        );
        notificareRepository.save(notificare);

        return mapToResponse(comandaSalvata);
    }

    public List<ComandaResponse> getAllComenzi() {
        return comandaRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public void actualizeazaStare(Long id, StareComanda stareNoua) {
        Comanda comanda = comandaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comanda nu a fost gasita"));

        comanda.setStare(stareNoua);
        comandaRepository.save(comanda);

        Notificare notificare = new Notificare(
                "Starea comenzii tale a fost actualizata la: " + stareNoua,
                LocalDateTime.now(),
                false,
                comanda
        );
        notificareRepository.save(notificare);
    }

//    public void anuleazaComanda(Long id) {
//        Comanda comanda = comandaRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Comanda nu a fost gasita"));
//
//        if (comanda.getStare() != StareComanda.PLASATA) {
//            throw new RuntimeException("Comanda nu mai poate fi anulata");
//        }
//
//        comanda.setStare(StareComanda.ANULATA);
//        comandaRepository.save(comanda);
//
//        Notificare notificare = new Notificare(
//                "Comanda ta a fost anulata.",
//                LocalDateTime.now(),
//                comanda.getClient()
//        );
//        notificareRepository.save(notificare);
//    }

    private ComandaResponse mapToResponse(Comanda comanda) {
        return new ComandaResponse(
                comanda.getId(),
                comanda.getClient().getName(),
                comanda.getDescriere().toString(),
                comanda.getDataOra().toString()

        );
    }

}
