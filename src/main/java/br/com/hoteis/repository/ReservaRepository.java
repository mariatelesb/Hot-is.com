package br.com.hoteis.repository;

import br.com.hoteis.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // Busca todas as reservas de um hóspede específico
    List<Reserva> findByHospedeId(Long hospedeId);

    // Busca todas as reservas de um quarto específico
    List<Reserva> findByQuartoId(Long quartoId);

    // Busca reservas pelo status (RESERVADO, CHECKIN, CHECKOUT, CANCELADO)
    List<Reserva> findByStatus(String status);
}