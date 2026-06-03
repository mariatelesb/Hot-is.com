package br.com.hoteis.repository;

import br.com.hoteis.model.Hospede;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospedeRepository extends JpaRepository<Hospede, Long> {

    // Busca hóspede pelo e-mail (usado no login)
    Hospede findByEmail(String email);

    // Busca hóspede pelo CPF (para evitar duplicatas)
    Hospede findByCpf(String cpf);
}
