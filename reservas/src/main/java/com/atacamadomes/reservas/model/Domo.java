package com.atacamadomes.reservas.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Domo 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String sector;
    private Integer capacidad;
    private Integer precioNoche;
    @Column(length = 1000)
    private String descripcion;
    @Enumerated(EnumType.STRING)
    private EstadoDomo estado;
}