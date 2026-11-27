package cl.Plato.controller;

import cl.Plato.dto.request.PlatoRequestDTO;
import cl.Plato.dto.response.PlatoResponseDTO;
import cl.Plato.service.PlatoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plato")
@RequiredArgsConstructor
public class PlatoController {

    private final PlatoService platoService;

    @GetMapping
    public ResponseEntity<List<PlatoResponseDTO>> buscarTodo() {
        return ResponseEntity.ok(platoService.buscarTodo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatoResponseDTO> buscarPorId(@PathVariable Long id) {
        return platoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PlatoResponseDTO> guardar(@RequestBody PlatoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(platoService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlatoResponseDTO> actualizar(@PathVariable Long id, @RequestBody PlatoRequestDTO dto) {
        return platoService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        platoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}