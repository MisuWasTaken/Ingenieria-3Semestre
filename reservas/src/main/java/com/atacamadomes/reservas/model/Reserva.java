package com.atacamadomes.reservas.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Reserva 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreCliente;
    private String correoCliente;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Integer cantidadHuespedes;
    private Integer total;

    @Enumerated(EnumType.STRING)
    private EstadoReserva estadoReserva;
    @ManyToOne
    @JoinColumn(name = "domo_id")
    private Domo domo;
}