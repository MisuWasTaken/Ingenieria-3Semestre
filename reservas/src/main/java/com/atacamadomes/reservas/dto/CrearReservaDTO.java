package com.atacamadomes.reservas.dto;
import java.time.LocalDate;
import lombok.Data;

@Data
public class CrearReservaDTO 
{
    private String nombreCliente;
    private String correoCliente;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Integer cantidadHuespedes;
    private Long domoId;
}