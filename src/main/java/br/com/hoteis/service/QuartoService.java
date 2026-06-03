package br.com.hoteis.service;

import br.com.hoteis.model.Quarto;
import br.com.hoteis.repository.QuartoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuartoService {

    @Autowired
    private QuartoRepository quartoRepository;

    // Lista todos os quartos
    public List<Quarto> listarTodos() {
        return quartoRepository.findAll();
    }

    // Lista apenas quartos disponíveis
    public List<Quarto> listarDisponiveis() {
        return quartoRepository.findByDisponivel(true);
    }

    // Busca quarto por ID
    public Quarto buscarPorId(Long id) {
        return quartoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quarto não encontrado"));
    }

    // Salva novo quarto verificando número duplicado
    public void salvar(Quarto quarto) {
        if (quartoRepository.findByNumero(quarto.getNumero()) != null) {
            throw new RuntimeException("Número de quarto já cadastrado!");
        }
        quartoRepository.save(quarto);
    }

    // Atualiza dados do quarto
    public void atualizar(Quarto quarto) {
        quartoRepository.save(quarto);
    }

    // Exclui quarto
    public void excluir(Long id) {
        quartoRepository.deleteById(id);
    }

    // Muda disponibilidade do quarto
    public void setDisponivel(Long id, boolean disponivel) {
        Quarto quarto = buscarPorId(id);
        quarto.setDisponivel(disponivel);
        quartoRepository.save(quarto);
    }
}
