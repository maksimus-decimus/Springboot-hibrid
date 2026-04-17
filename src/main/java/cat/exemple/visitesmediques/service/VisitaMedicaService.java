package cat.exemple.visitesmediques.service;

import cat.exemple.visitesmediques.model.VisitaMedica;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface VisitaMedicaService {
    
    List<VisitaMedica> findAll();
    
    Optional<VisitaMedica> findById(Long id);
    
    VisitaMedica save(VisitaMedica visitaMedica);
    
    void deleteById(Long id);
    
    List<VisitaMedica> findByNomPacient(String nomPacient);
    
    List<VisitaMedica> findByNomMetge(String nomMetge);
    
    List<VisitaMedica> findByData(LocalDate data);
}
