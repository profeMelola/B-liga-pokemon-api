package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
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

    // ------------ RETOS
    // INSERT
    public Entrenador crear(Entrenador entrenador) {
        // No tiene campos a calcular

        // PENDIENTE!!!!!
        // Regla de negocio: verificar que el campo nombre del entrenador no exista en BD. Unique
        // Si existe devolvemos http status 409 (ConflictoException)

        return entrenadorRepository.save(entrenador);

    }
    //UPDATE
    public Entrenador actualizar(Long id, EntrenadorRequest entrenadorRequest) {
        // Compruebo si existe un entrenador con dicho id.
        // Si existe me devuelve la entidad del entrenador en cuestión.
        Entrenador entrenador = findById(id);

        // Actualizar los campos pertienentes con los nuevos datos que vienen en el DTO
        entrenador.setNombre(entrenadorRequest.nombre().trim());
        entrenador.setCiudad(entrenadorRequest.ciudad().trim());

        // Salvar en BD
        return entrenadorRepository.save(entrenador);


    }

    public void eliminar(Long id) {
        Entrenador entrenador = findById(id);
        entrenadorRepository.delete(entrenador);

        //entrenadorRepository.deleteById(id); // Si borramos directamente por Id sin comprobar si existe...
    }


}
