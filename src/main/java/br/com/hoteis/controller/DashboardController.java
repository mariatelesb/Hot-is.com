package br.com.hoteis.controller;

import br.com.hoteis.service.HospedeService;
import br.com.hoteis.service.QuartoService;
import br.com.hoteis.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class DashboardController {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private QuartoService quartoService;

    @Autowired
    private HospedeService hospedeService;

    // Página inicial redireciona para o dashboard
    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    // Dashboard com resumo geral
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalHospedes",
                hospedeService.listarTodos().size());
        model.addAttribute("totalQuartos",
                quartoService.listarTodos().size());
        model.addAttribute("quartosDisponiveis",
                quartoService.listarDisponiveis().size());
        model.addAttribute("reservasAtivas",
                reservaService.contarPorStatus("RESERVADO"));
        model.addAttribute("emCheckin",
                reservaService.contarPorStatus("CHECKIN"));
        model.addAttribute("ultimasReservas",
                reservaService.listarTodas());
        return "dashboard";
    }
}
