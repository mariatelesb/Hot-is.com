package br.com.hoteis.service;

import br.com.hoteis.model.Hospede;
import br.com.hoteis.repository.HospedeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HospedeService {

    @Autowired
    private HospedeRepository hospedeRepository;

    // Lista todos os hóspedes
    public List<Hospede> listarTodos() {
        return hospedeRepository.findAll();
    }

    // Busca hóspede por ID
    public Hospede buscarPorId(Long id) {
        return hospedeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hóspede não encontrado"));
    }

    // Salva novo hóspede verificando duplicatas
    public void salvar(Hospede hospede) {
        if (hospedeRepository.findByEmail(hospede.getEmail()) != null) {
            throw new RuntimeException("E-mail já cadastrado!");
        }
        if (hospedeRepository.findByCpf(hospede.getCpf()) != null) {
            throw new RuntimeException("CPF já cadastrado!");
        }
        hospedeRepository.save(hospede);
    }

    // Atualiza dados do hóspede
    public void atualizar(Hospede hospede) {
        hospedeRepository.save(hospede);
    }

    // Exclui hóspede
    public void excluir(Long id) {
        hospedeRepository.deleteById(id);
    }
}