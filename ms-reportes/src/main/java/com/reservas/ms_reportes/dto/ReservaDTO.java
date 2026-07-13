package com.reservas.ms_reportes.dto;
import lombok.Data;

@Data
public class ReservaDTO {
    private Long id;
    private Long idCancha;
    private String nombreCliente;
    private String fecha;
}