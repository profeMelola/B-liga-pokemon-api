package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {
    // -------------- INYECCIÓN POR PROPIEDADES ----------
//    @Autowired
//    private PokemonRepository pokemonRepository;

    // -------------------- INYECCIÓN POR CONSTRUCTOR -----------------------
    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

//    public PokemonService(PokemonRepository pokemonRepository, EntrenadorRepository entrenadorRepository) {
//        this.pokemonRepository = pokemonRepository;
//        this.entrenadorRepository = entrenadorRepository;
//    }
    // ---------------------------------------

    public List<Pokemon> listar() {
        return pokemonRepository.findAll();
    }

    public Pokemon buscarPorId(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Pokémon con id " + id));
    }

    public List<Pokemon> buscarPorEntrenadorId(Long entrenadorId) {
        // REGLAS DE NEGOCIO Y VALIDACIONES
        // 1. Comprobar que el id el entrenador existe
        if (!entrenadorRepository.existsById(entrenadorId)) {
            throw new RecursoNoEncontradoException("No existe el Entrenador con id " + entrenadorId);
        }

        // 2. Obtener del repositorio los datos (lista de pokemon por id de entrenador)
        return pokemonRepository.findByEntrenadorId(entrenadorId);



    }

    // --------------------
    // INSERT DEL POKEMON
    public Pokemon capturar(Pokemon pokemon, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id " + entrenadorId));

        // Añadir datos autocalculados
        pokemon.setFechaCaptura(LocalDate.now());

//        entrenador.getPokemon().add(pokemon); // aumenta la lista de pokemos capturados. Da error por la FK


        entrenador.addPokemon(pokemon);              // helper del paso 2.5
        return pokemonRepository.save(pokemon);
    }

    public Pokemon entrenar(Long id, String apodo, Integer nivel) {
        Pokemon pokemon = buscarPorId(id);           // 404 si no existe (paso 5)
        pokemon.setApodo(apodo);
        pokemon.setNivel(nivel);
        return pokemonRepository.save(pokemon);
    }

    public void liberar(Long id) {
        Pokemon pokemon = buscarPorId(id);           // 404 si no existe (paso 5)
        pokemonRepository.delete(pokemon);
    }


}