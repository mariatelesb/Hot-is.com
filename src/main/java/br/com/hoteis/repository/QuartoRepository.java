package br.com.hoteis.repository;

import br.com.hoteis.model.Quarto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuartoRepository extends JpaRepository<Quarto, Long> {

    // Busca todos os quartos disponíveis
    List<Quarto> findByDisponivel(boolean disponivel);

    // Busca quarto pelo número
    Quarto findByNumero(Integer numero);
}
