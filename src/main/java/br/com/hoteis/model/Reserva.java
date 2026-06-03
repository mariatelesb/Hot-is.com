package br.com.hoteis.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hospede_id")
    @NotNull(message = "O hóspede é obrigatório")
    private Hospede hospede;

    @ManyToOne
    @JoinColumn(name = "quarto_id")
    @NotNull(message = "O quarto é obrigatório")
    private Quarto quarto;

    @NotNull(message = "A data de check-in é obrigatória")
    private LocalDate checkIn;

    @NotNull(message = "A data de check-out é obrigatória")
    private LocalDate checkOut;

    private String status = "RESERVADO"; // RESERVADO, CHECKIN, CHECKOUT, CANCELADO

    private Double valorTotal;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Hospede getHospede() { return hospede; }
    public void setHospede(Hospede hospede) { this.hospede = hospede; }

    public Quarto getQuarto() { return quarto; }
    public void setQuarto(Quarto quarto) { this.quarto = quarto; }

    public LocalDate getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }

    public LocalDate getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }
}