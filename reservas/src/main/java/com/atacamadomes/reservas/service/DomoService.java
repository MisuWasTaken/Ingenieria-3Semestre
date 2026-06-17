package com.atacamadomes.reservas.service;
import com.atacamadomes.reservas.model.Domo;
import com.atacamadomes.reservas.model.EstadoDomo;
import com.atacamadomes.reservas.repository.DomoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DomoService 
{
    private final DomoRepository domoRepository;
    public DomoService(DomoRepository domoRepository) 
    {
        this.domoRepository = domoRepository;
    }
    public List<Domo> listarTodos() 
    {
        return domoRepository.findAll();
    }
    public List<Domo> listarDisponibles() 
    {
        return domoRepository.findByEstado(EstadoDomo.DISPONIBLE);
    }
    public Domo crear(Domo domo) 
    {
        if (domo.getEstado() == null) {
            domo.setEstado(EstadoDomo.DISPONIBLE);
        }
        return domoRepository.save(domo);
    }
    public Domo cambiarEstado(Long id, EstadoDomo estado) 
    {
        Domo domo = domoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Domo no encontrado"));

        domo.setEstado(estado);
        return domoRepository.save(domo);
    }
    public void eliminar(Long id) {
        if (!domoRepository.existsById(id)) {
            throw new RuntimeException("Domo no encontrado");
        }
        domoRepository.deleteById(id);
    }
}