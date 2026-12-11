package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntrenadorService {
//    @Autowired
//    private EntrenadorRepository entrenadorRepository;

    private final EntrenadorRepository entrenadorRepository;

    public List<Entrenador> listAll() {
        return entrenadorRepository.findAll();
    }

    // EN OBSERVACIÓN!!!! PENDIENTE!!! es mejor devolver un optional en el servicio?????
    public Entrenador findById(Long id) {

        // ----------- TRASTEANDO CON OPTIONAL -------------------
//        Optional<Entrenador> entrenadorOpt = entrenadorRepository.findById(id);
//        Entrenador entrenador = entrenadorOpt.get();
//        String cadena = entrenadorOpt.map(Entrenador::toString).get();
//        if (entrenadorOpt.isPresent()) {
//
//        }
//        if (entrenadorOpt.isEmpty()){}
        // ------------------------------------------

        return entrenadorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Entrenador con id " + id));
    }

}
