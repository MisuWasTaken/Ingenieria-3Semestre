package com.atacamadomes.reservas.repository;
import com.atacamadomes.reservas.model.Domo;
import com.atacamadomes.reservas.model.EstadoDomo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DomoRepository extends JpaRepository<Domo, Long> 
{
    List<Domo> findByEstado(EstadoDomo estado);
}