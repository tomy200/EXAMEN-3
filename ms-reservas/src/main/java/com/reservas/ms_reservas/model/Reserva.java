package com.reservas.ms_reservas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Aquí está el campo que te pedía el servicio en rojo
    private Long idCancha;

    private Long idUsuario;
    private LocalDateTime fechaReserva;
    private String estado; // Ejemplo: "CONFIRMADA", "CANCELADA"

    // Constructor vacío (Obligatorio para JPA/Hibernate)
    public Reserva() {
    }

    // Constructor con parámetros
    public Reserva(Long idCancha, Long idUsuario, LocalDateTime fechaReserva, String estado) {
        this.idCancha = idCancha;
        this.idUsuario = idUsuario;
        this.fechaReserva = fechaReserva;
        this.estado = estado;
    }

    // --- GETTERS Y SETTERS ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // ¡Este es el método exacto que quita el rojo en tu ReservaService!
    public Long getIdCancha() {
        return idCancha;
    }

    public void setIdCancha(Long idCancha) {
        this.idCancha = idCancha;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}