package com.atacamadomes.reservas.repository;
import com.atacamadomes.reservas.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Long> 
{
}