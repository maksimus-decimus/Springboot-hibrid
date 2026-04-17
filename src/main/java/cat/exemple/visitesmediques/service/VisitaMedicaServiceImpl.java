package cat.exemple.visitesmediques.service;

import cat.exemple.visitesmediques.model.VisitaMedica;
import cat.exemple.visitesmediques.repository.VisitaMedicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VisitaMedicaServiceImpl implements VisitaMedicaService {

    @Autowired
    private VisitaMedicaRepository visitaMedicaRepository;

    @Override
    public List<VisitaMedica> findAll() {
        return visitaMedicaRepository.findAll();
    }

    @Override
    public Optional<VisitaMedica> findById(Long id) {
        return visitaMedicaRepository.findById(id);
    }

    @Override
    public VisitaMedica save(VisitaMedica visitaMedica) {
        return visitaMedicaRepository.save(visitaMedica);
    }

    @Override
    public void deleteById(Long id) {
        visitaMedicaRepository.deleteById(id);
    }

    @Override
    public List<VisitaMedica> findByNomPacient(String nomPacient) {
        return visitaMedicaRepository.findByNomPacientContainingIgnoreCase(nomPacient);
    }

    @Override
    public List<VisitaMedica> findByNomMetge(String nomMetge) {
        return visitaMedicaRepository.findByNomMetgeContainingIgnoreCase(nomMetge);
    }

    @Override
    public List<VisitaMedica> findByData(LocalDate data) {
        return visitaMedicaRepository.findByData(data);
    }
}
