package br.com.hoteis.service;

import br.com.hoteis.model.Quarto;
import br.com.hoteis.model.Reserva;
import br.com.hoteis.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private QuartoService quartoService;

    // Lista todas as reservas
    public List<Reserva> listarTodas() {
        return reservaRepository.findAll();
    }

    // Lista reservas por status
    public List<Reserva> listarPorStatus(String status) {
        return reservaRepository.findByStatus(status);
    }

    // Busca reserva por ID
    public Reserva buscarPorId(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva não encontrada"));
    }

    // Cria nova reserva calculando valor total
    public void salvar(Reserva reserva) {
        // Verifica se quarto está disponível
        Quarto quarto = quartoService.buscarPorId(reserva.getQuarto().getId());
        if (!quarto.isDisponivel()) {
            throw new RuntimeException("Quarto não está disponível!");
        }

        // Calcula número de diárias
        long diarias = ChronoUnit.DAYS.between(
                reserva.getCheckIn(), reserva.getCheckOut()
        );
        if (diarias <= 0) {
            throw new RuntimeException("Data de check-out deve ser após o check-in!");
        }

        // Calcula valor total
        reserva.setValorTotal(quarto.getPrecoPorNoite() * diarias);
        reserva.setStatus("RESERVADO");

        // Marca quarto como indisponível
        quartoService.setDisponivel(quarto.getId(), false);

        reservaRepository.save(reserva);
    }

    // Realiza check-in
    public void checkIn(Long id) {
        Reserva reserva = buscarPorId(id);
        reserva.setStatus("CHECKIN");
        reservaRepository.save(reserva);
    }

    // Realiza check-out
    public void checkOut(Long id) {
        Reserva reserva = buscarPorId(id);
        reserva.setStatus("CHECKOUT");
        // Libera o quarto
        quartoService.setDisponivel(reserva.getQuarto().getId(), true);
        reservaRepository.save(reserva);
    }

    // Cancela reserva
    public void cancelar(Long id) {
        Reserva reserva = buscarPorId(id);
        reserva.setStatus("CANCELADO");
        // Libera o quarto
        quartoService.setDisponivel(reserva.getQuarto().getId(), true);
        reservaRepository.save(reserva);
    }

    // Conta reservas por status (usado no dashboard)
    public long contarPorStatus(String status) {
        return reservaRepository.findByStatus(status).size();
    }
}