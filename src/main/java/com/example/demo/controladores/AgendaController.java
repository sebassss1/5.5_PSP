package com.example.demo.controladores;

import org.springframework.web.bind.annotation.*;
import com.example.demo.entidades.Contacto;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/contactos")
public class AgendaController {

    // IMPORTANTE: Usamos ArrayList para poder añadir y borrar elementos
    private List<Contacto> contactos = new ArrayList<>(List.of(
            new Contacto(1L, "Aitor Tilla", "600111222", "aitor@mail.com"),
            new Contacto(2L, "Elena Nito", "600333444", "elena@mail.com")
    ));

    // 1. OBTENER TODOS (GET)
    // Acceso: ADMIN y USER
    @GetMapping
    public List<Contacto> obtenerTodos() {
        return contactos;
    }

    // 2. CREAR NUEVO (POST)
    // Acceso: SOLO ADMIN
    @PostMapping
    public Contacto guardar(@RequestBody Contacto nuevoContacto) {
        // Calculamos el próximo ID disponible
        Long nuevoId = contactos.stream()
                .mapToLong(Contacto::getId)
                .max()
                .orElse(0L) + 1;

        nuevoContacto.setId(nuevoId);
        contactos.add(nuevoContacto);
        return nuevoContacto;
    }

    // 3. MODIFICAR (PUT)
    // Acceso: SOLO ADMIN
    @PutMapping("/{id}")
    public Contacto modificarContacto(@PathVariable Long id, @RequestBody Contacto contactoActualizado) {
        Optional<Contacto> contactoExistente = contactos.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        if (contactoExistente.isPresent()) {
            Contacto c = contactoExistente.get();
            c.setNombre(contactoActualizado.getNombre());
            c.setTelefono(contactoActualizado.getTelefono());
            c.setEmail(contactoActualizado.getEmail());
            return c;
        }
        return null;
    }

    // 4. ELIMINAR (DELETE)
    // Acceso: SOLO ADMIN
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        boolean eliminado = contactos.removeIf(c -> c.getId().equals(id));
        if (eliminado) {
            return "Contacto con ID " + id + " eliminado correctamente.";
        } else {
            return "No se ha encontrado el contacto con ID " + id;
        }
    }
}