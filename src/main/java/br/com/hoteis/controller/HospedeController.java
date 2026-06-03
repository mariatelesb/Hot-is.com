package br.com.hoteis.controller;

import br.com.hoteis.model.Hospede;
import br.com.hoteis.service.HospedeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/hospedes")
public class HospedeController {

    @Autowired
    private HospedeService hospedeService;

    //lista todos os hospedes
    @GetMapping
    public String listar(Model model){
        model.addAttribute("hospedes", hospedeService.listarTodos());
        return "hospedes/listar";
    }

    //abre formulario de novo hospede
    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("hospede", new Hospede());
        return "hospedes/form";
    }

    //salva hospede
    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("hospede") Hospede hospede,
                         BindingResult resultado,
                         Model model,
                         RedirectAttributes attrs) {
        if (resultado.hasErrors()) {
            model.addAttribute("hospede", hospede);
            return "hospedes/form";
        }
        try {
            hospedeService.salvar(hospede);
            attrs.addFlashAttribute("sucesso", "Hóspede cadastrado com sucesso!");
        } catch (RuntimeException e) {
            model.addAttribute("hospede", hospede);
            model.addAttribute("erro", e.getMessage());
            return "hospedes/form";
        }
        return "redirect:/hospedes";
    }

    //abre formulario de edicao
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        model.addAttribute("hospedes", hospedeService.buscarPorId(id));
        return "hospedes/form";
    }

    //atualiza hospde
    @PostMapping("/atualizar")
    public String atualizar(@Valid @ModelAttribute("hospede") Hospede hospede,
                            BindingResult resultado,
                            Model model,
                            RedirectAttributes attrs) {
        if (resultado.hasErrors()) {
            model.addAttribute("hospede", hospede);
            return "hospedes/form";
        }
        hospedeService.atualizar(hospede);
        attrs.addFlashAttribute("sucesso", "Hóspede atualizado com sucesso!");
        return "redirect:/hospedes";
    }

    //exclui hospede
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes attrs){
        try {
            hospedeService.excluir(id);
            attrs.addFlashAttribute("sucesso", "Hóspede excluido com sucesso");
        } catch (RuntimeException e){
            attrs.addFlashAttribute("erro", "Não foi possível excluir o hóspede1");
        }
        return "redirect:/hospedes";
    }
}
