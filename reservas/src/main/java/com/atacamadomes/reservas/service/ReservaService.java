package com.atacamadomes.reservas.service;
import com.atacamadomes.reservas.dto.CrearReservaDTO;
import com.atacamadomes.reservas.model.Domo;
import com.atacamadomes.reservas.model.EstadoDomo;
import com.atacamadomes.reservas.model.EstadoReserva;
import com.atacamadomes.reservas.model.Reserva;
import com.atacamadomes.reservas.repository.DomoRepository;
import com.atacamadomes.reservas.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReservaService 
{

    private final ReservaRepository reservaRepository;
    private final DomoRepository domoRepository;

    public ReservaService(ReservaRepository reservaRepository, DomoRepository domoRepository) 
    {
        this.reservaRepository = reservaRepository;
        this.domoRepository = domoRepository;
    }

    public List<Reserva> listarTodas() 
    {
        return reservaRepository.findAll();
    }

    public Reserva buscarPorId(Long id) 
    {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    public Reserva crear(CrearReservaDTO dto) 
    {
        Domo domo = domoRepository.findById(dto.getDomoId())
                .orElseThrow(() -> new RuntimeException("Domo no encontrado"));

        if (domo.getEstado() != EstadoDomo.DISPONIBLE) 
            {
            throw new RuntimeException("El domo no esta disponible");
        }

        if (dto.getCantidadHuespedes() > domo.getCapacidad()) 
            {
            throw new RuntimeException("La cantidad de huespedes supera la capacidad del domo");
        }

        if (!dto.getFechaFin().isAfter(dto.getFechaInicio())) 
            {
            throw new RuntimeException("La fecha de salida debe ser posterior a la de entrada");
        }

        long noches = ChronoUnit.DAYS.between(dto.getFechaInicio(), dto.getFechaFin());
        int total = (int) (noches * domo.getPrecioNoche());

        Reserva reserva = new Reserva();
        reserva.setNombreCliente(dto.getNombreCliente());
        reserva.setCorreoCliente(dto.getCorreoCliente());
        reserva.setFechaInicio(dto.getFechaInicio());
        reserva.setFechaFin(dto.getFechaFin());
        reserva.setCantidadHuespedes(dto.getCantidadHuespedes());
        reserva.setTotal(total);
        reserva.setEstadoReserva(EstadoReserva.CONFIRMADA);
        reserva.setDomo(domo);

        return reservaRepository.save(reserva);
    }

    public Reserva cancelar(Long id) 
    {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
        reserva.setEstadoReserva(EstadoReserva.CANCELADA);
        return reservaRepository.save(reserva);
    }
}