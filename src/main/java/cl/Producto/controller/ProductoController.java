package cl.Producto.controller;
import cl.Producto.dto.request.ProductoRequestDTO;
import cl.Producto.dto.response.ProductoResponseDTO;
import cl.Producto.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/producto")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Operaciones relacionadas con los productos")

public class ProductoController {


    @Autowired
    private final ProductoService productoService;

    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto", description = "Obtiene producto por su Id.")
    public ResponseEntity<?> buscar(@PathVariable Long id){
        return ResponseEntity.ok(productoService.buscarPorId(id));
    }

    @GetMapping
    @Operation(summary = "Busca todas los productos", description = "Obtiene toda la lista de productos.")
    public ResponseEntity<?> buscarTodo(){
        return ResponseEntity.ok(productoService.buscarTodo());
    }

    @PostMapping
    @Operation(summary = "Agregar un producto", description = "Agrega un producto.")
    public ResponseEntity<?> agregar(@Valid @RequestBody ProductoRequestDTO dto) {
        return ResponseEntity.status(201).body(productoService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar clase", description = "Elimina un producto por su Id.")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        if (productoService.buscarPorId(id).isEmpty()){
            return ResponseEntity.notFound().build();
        }
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualiza producto", description = "Actualiza un producto por Id.")
    public ResponseEntity<ProductoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ProductoRequestDTO dto) {
        return productoService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/categoria/{id}")
    @Operation(summary = "Buscar producto por id categoria", description = "Busca productos con una Id de la categoria.")
    public ResponseEntity<?> buscarPorIDCategoria(@PathVariable Long id){
        return ResponseEntity.ok(productoService.buscarPorCategoria(id));
    }

}