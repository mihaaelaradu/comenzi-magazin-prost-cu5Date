package eu.ase.ro.comenzi_magazin.controller;

import eu.ase.ro.comenzi_magazin.enums.StareComanda;
import eu.ase.ro.comenzi_magazin.request.ComandaRequest;
import eu.ase.ro.comenzi_magazin.service.ComandaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ComandaController {

    private final ComandaService comandaService;

    public ComandaController(ComandaService comandaService) {
        this.comandaService = comandaService;
    }

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("comenzi", comandaService.getAllComenzi());
        return "home";
    }

    @GetMapping("/comenzi/noua")
    public String formularComanda(Model model) {
        model.addAttribute("comandaRequest", new ComandaRequest());
        return "formular-comanda";
    }

    @PostMapping("/comenzi/salveaza")
    public String salveazaComanda(@ModelAttribute("comandaRequest") ComandaRequest request) {
        comandaService.creeazaComanda(request);
        return "redirect:/home";
    }

    @GetMapping("/comenzi/{id}/proceseaza")
    public String proceseazaComanda(@PathVariable Long id) {
        comandaService.actualizeazaStare(id, StareComanda.PROCESATA);
        return "redirect:/home";
    }

    @GetMapping("/comenzi/{id}/expediaza")
    public String expediazaComanda(@PathVariable Long id) {
        comandaService.actualizeazaStare(id, StareComanda.EXPEDIATA);
        return "redirect:/home";
    }

    @GetMapping("/comenzi/{id}/livreaza")
    public String livreazaComanda(@PathVariable Long id) {
        comandaService.actualizeazaStare(id, StareComanda.LIVRATA);
        return "redirect:/home";
    }

}