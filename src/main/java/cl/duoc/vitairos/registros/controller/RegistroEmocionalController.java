package cl.duoc.vitairos.registros.controller;

import cl.duoc.vitairos.registros.model.RegistroEmocionalEntity;
import cl.duoc.vitairos.registros.repository.RegistroEmocionalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/registros")
@CrossOrigin(origins = "*")
public class RegistroEmocionalController {

    private final RegistroEmocionalRepository repository;

    public RegistroEmocionalController(RegistroEmocionalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<RegistroEmocionalEntity> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public RegistroEmocionalEntity obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegistroEmocionalEntity crear(@RequestBody RegistroEmocionalEntity registro) {
        registro.setId(null);
        return repository.save(registro);
    }

    @PutMapping("/{id}")
    public RegistroEmocionalEntity actualizar(@PathVariable Long id, @RequestBody RegistroEmocionalEntity datos) {
        RegistroEmocionalEntity existente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        existente.setFecha(datos.getFecha());
        existente.setEmocion(datos.getEmocion());
        existente.setIntensidad(datos.getIntensidad());
        existente.setCategoria(datos.getCategoria());
        existente.setNota(datos.getNota());

        return repository.save(existente);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado");
        }
        repository.deleteById(id);
    }
}