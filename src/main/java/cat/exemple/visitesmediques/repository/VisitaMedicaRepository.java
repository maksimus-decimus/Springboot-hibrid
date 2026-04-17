package cat.exemple.visitesmediques.repository;

import cat.exemple.visitesmediques.model.VisitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VisitaMedicaRepository extends JpaRepository<VisitaMedica, Long> {
    
    // Mètodes de cerca personalitzats
    List<VisitaMedica> findByNomPacientContainingIgnoreCase(String nomPacient);
    
    List<VisitaMedica> findByNomMetgeContainingIgnoreCase(String nomMetge);
    
    List<VisitaMedica> findByData(LocalDate data);
    
    List<VisitaMedica> findByDataBetween(LocalDate dataInici, LocalDate dataFi);
}
