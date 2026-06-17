package com.atacamadomes.reservas.controller;
import com.atacamadomes.reservas.model.Domo;
import com.atacamadomes.reservas.model.EstadoDomo;
import com.atacamadomes.reservas.service.DomoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/domos")
public class DomoController 
{
    private final DomoService domoService;
    public DomoController(DomoService domoService) 
    {
        this.domoService = domoService;
    }

    @GetMapping
    public List<Domo> listarTodos() 
    {
        return domoService.listarTodos();
    }

    @GetMapping("/disponibles")
    public List<Domo> listarDisponibles() 
    {
        return domoService.listarDisponibles();
    }

    @PostMapping
    public Domo crear(@RequestBody Domo domo) 
    {
        return domoService.crear(domo);
    }

    @PutMapping("/{id}/estado")
    public Domo cambiarEstado(@PathVariable Long id, @RequestParam EstadoDomo estado) 
    {
        return domoService.cambiarEstado(id, estado);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) 
    {
        domoService.eliminar(id);
        return "Domo eliminado correctamente";
    }
}