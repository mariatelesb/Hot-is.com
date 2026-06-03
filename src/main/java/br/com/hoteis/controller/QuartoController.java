package br.com.hoteis.controller;

import br.com.hoteis.model.Quarto;
import br.com.hoteis.service.QuartoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/quartos")
public class QuartoController {

    @Autowired
    private QuartoService quartoService;

    // Lista todos os quartos
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("quartos", quartoService.listarTodos());
        return "quartos/listar";
    }

    // Abre formulário de novo quarto
    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("quarto", new Quarto());
        return "quartos/form";
    }

    // Salva novo quarto
    @PostMapping("/salvar")
    public String salvar(@Valid Quarto quarto,
                         BindingResult resultado,
                         RedirectAttributes attrs) {
        if (resultado.hasErrors()) {
            return "quartos/form";
        }
        try {
            quartoService.salvar(quarto);
            attrs.addFlashAttribute("sucesso", "Quarto cadastrado com sucesso!");
        } catch (RuntimeException e) {
            attrs.addFlashAttribute("erro", e.getMessage());
            return "redirect:/quartos/novo";
        }
        return "redirect:/quartos";
    }

    // Abre formulário de edição
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("quarto", quartoService.buscarPorId(id));
        return "quartos/form";
    }

    // Atualiza quarto
    @PostMapping("/atualizar")
    public String atualizar(@Valid Quarto quarto,
                            BindingResult resultado,
                            RedirectAttributes attrs) {
        if (resultado.hasErrors()) {
            return "quartos/form";
        }
        quartoService.atualizar(quarto);
        attrs.addFlashAttribute("sucesso", "Quarto atualizado com sucesso!");
        return "redirect:/quartos";
    }

    // Exclui quarto
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes attrs) {
        try {
            quartoService.excluir(id);
            attrs.addFlashAttribute("sucesso", "Quarto excluído com sucesso!");
        } catch (RuntimeException e) {
            attrs.addFlashAttribute("erro", "Não foi possível excluir o quarto!");
        }
        return "redirect:/quartos";
    }
}
