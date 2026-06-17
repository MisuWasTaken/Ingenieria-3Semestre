package com.atacamadomes.reservas.controller;
import com.atacamadomes.reservas.dto.CrearReservaDTO;
import com.atacamadomes.reservas.model.Reserva;
import com.atacamadomes.reservas.service.ReservaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController 
{
    private final ReservaService reservaService;
    public ReservaController(ReservaService reservaService) 
    {
        this.reservaService = reservaService;
    }

    @GetMapping
    public List<Reserva> listarTodas() 
    {
        return reservaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Reserva buscarPorId(@PathVariable Long id) 
    {
        return reservaService.buscarPorId(id);
    }

    @PostMapping
    public Reserva crear(@RequestBody CrearReservaDTO dto) 
    {
        return reservaService.crear(dto);
    }

    @PutMapping("/{id}/cancelar")
    public Reserva cancelar(@PathVariable Long id) 
    {
        return reservaService.cancelar(id);
    }
}