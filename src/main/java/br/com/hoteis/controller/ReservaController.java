package br.com.hoteis.controller;

import br.com.hoteis.model.Hospede;
import br.com.hoteis.model.Quarto;
import br.com.hoteis.model.Reserva;
import br.com.hoteis.service.HospedeService;
import br.com.hoteis.service.QuartoService;
import br.com.hoteis.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private HospedeService hospedeService;

    @Autowired
    private QuartoService quartoService;

    // Lista todas as reservas
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reservas", reservaService.listarTodas());
        return "reservas/listar";
    }

    // Abre formulário de nova reserva
    @GetMapping("/nova")
    public String nova(Model model) {
        model.addAttribute("reserva", new Reserva());
        model.addAttribute("hospedes", hospedeService.listarTodos());
        model.addAttribute("quartos", quartoService.listarDisponiveis());
        return "reservas/form";
    }

    // Salva nova reserva
    @PostMapping("/salvar")
    public String salvar(@Valid Reserva reserva,
                         BindingResult resultado,
                         Model model,
                         RedirectAttributes attrs) {
        if (resultado.hasErrors()) {
            model.addAttribute("hospedes", hospedeService.listarTodos());
            model.addAttribute("quartos", quartoService.listarDisponiveis());
            return "reservas/form";
        }
        try {
            reservaService.salvar(reserva);
            attrs.addFlashAttribute("sucesso", "Reserva criada com sucesso!");
        } catch (RuntimeException e) {
            attrs.addFlashAttribute("erro", e.getMessage());
            return "redirect:/reservas/nova";
        }
        return "redirect:/reservas";
    }

    // Realiza check-in
    @GetMapping("/checkin/{id}")
    public String checkIn(@PathVariable Long id, RedirectAttributes attrs) {
        try {
            reservaService.checkIn(id);
            attrs.addFlashAttribute("sucesso", "Check-in realizado com sucesso!");
        } catch (RuntimeException e) {
            attrs.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/reservas";
    }

    // Realiza check-out
    @GetMapping("/checkout/{id}")
    public String checkOut(@PathVariable Long id, RedirectAttributes attrs) {
        try {
            reservaService.checkOut(id);
            attrs.addFlashAttribute("sucesso", "Check-out realizado com sucesso!");
        } catch (RuntimeException e) {
            attrs.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/reservas";
    }

    // Cancela reserva
    @GetMapping("/cancelar/{id}")
    public String cancelar(@PathVariable Long id, RedirectAttributes attrs) {
        try {
            reservaService.cancelar(id);
            attrs.addFlashAttribute("sucesso", "Reserva cancelada!");
        } catch (RuntimeException e) {
            attrs.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/reservas";
    }
}