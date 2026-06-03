package br.com.hoteis.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "quartos")
public class Quarto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "O número do quarto é obrigatório")
    @Column(unique = true)
    private Integer numero;

    @NotBlank(message = "O tipo é obrigatório")
    private String tipo; // Standard, Luxo, Suite

    @NotNull(message = "O preço é obrigatório")
    private Double precoPorNoite;

    private boolean disponivel = true;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Double getPrecoPorNoite() { return precoPorNoite; }
    public void setPrecoPorNoite(Double precoPorNoite) { this.precoPorNoite = precoPorNoite; }

    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
}