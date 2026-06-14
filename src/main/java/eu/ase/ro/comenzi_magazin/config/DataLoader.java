package eu.ase.ro.comenzi_magazin.config;


import eu.ase.ro.comenzi_magazin.entity.Client;
import eu.ase.ro.comenzi_magazin.entity.Comanda;
import eu.ase.ro.comenzi_magazin.entity.Notificare;
import eu.ase.ro.comenzi_magazin.enums.StareComanda;
import eu.ase.ro.comenzi_magazin.repository.ClientRepository;
import eu.ase.ro.comenzi_magazin.repository.ComandaRepository;
import eu.ase.ro.comenzi_magazin.repository.NotifiareRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final ComandaRepository comandaRepository;
    private final NotifiareRepository notificareRepository;

    public DataLoader(ClientRepository clientRepository,
                      ComandaRepository comandaRepository,
                      NotifiareRepository notificareRepository) {
        this.clientRepository = clientRepository;
        this.comandaRepository = comandaRepository;
        this.notificareRepository = notificareRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (clientRepository.count() > 0 || comandaRepository.count() > 0 || notificareRepository.count() > 0) {
            return;
        }

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(new ClassPathResource("seed.txt").getInputStream())
        );

        String line;
        String section = "";

        while ((line = reader.readLine()) != null) {
            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            if (line.startsWith("[")) {
                section = line;
                continue;
            }

            String[] parts = line.split(";");

            switch (section) {
                case "[CLIENTI]" -> {
                    Client client = new Client(
                            parts[0],
                            parts[1]
                    );
                    clientRepository.save(client);
                }

                case "[COMENZI]" -> {
                    Client client = clientRepository.findById(Long.parseLong(parts[3]))
                            .orElseThrow(() -> new RuntimeException("Client inexistent pentru comanda"));

                    Comanda comanda = new Comanda(
                            LocalDateTime.parse(parts[0]),
                            parts[1],
                            StareComanda.valueOf(parts[2]),
                            client
                    );
                    comandaRepository.save(comanda);
                }

                case "[NOTIFICARI]" -> {
                    Comanda comanda = comandaRepository.findById(Long.parseLong(parts[3]))
                            .orElseThrow(() -> new RuntimeException("Comanda inexistenta pentru notificare"));

                    Notificare notificare = new Notificare(
                            parts[0],
                            LocalDateTime.parse(parts[1]),
                            Boolean.parseBoolean(parts[2]),
                            comanda
                    );
                    notificareRepository.save(notificare);
                }
            }
        }

        reader.close();
    }
}