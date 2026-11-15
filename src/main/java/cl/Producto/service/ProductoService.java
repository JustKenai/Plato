package cl.Producto.service;

import cl.Producto.dto.request.ProductoRequestDTO;
import cl.Producto.dto.response.ProductoResponseDTO;
import cl.Producto.model.Producto;
import cl.Producto.repository.ProductoRepository;
import cl.Producto.webclient.CategoriaClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaClient categoriaClient;

    private ProductoResponseDTO mapToDTO(Producto producto) {
        String categoriaNombre = "Sin categoría";

        if (producto.getCategoriaId() != null) {
            try {
                Map<String, Object> categoria = categoriaClient.obtenerCategoriaId(producto.getCategoriaId());
                if (categoria != null && categoria.get("nombreCategoria") != null) {
                    categoriaNombre = categoria.get("nombreCategoria").toString();
                }
            } catch (Exception e) {
                categoriaNombre = "Categoría no disponible";
            }
        }

        Integer precioObj = producto.getPrecio();
        Integer stockObj = producto.getStock();
        int precio = precioObj != null ? precioObj : 0;
        int stock = stockObj != null ? stockObj : 0;

        return new ProductoResponseDTO(
                producto.getId(),
                producto.getNombre(),
                categoriaNombre,
                precio,
                stock
        );
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }

    public List<ProductoResponseDTO> buscarTodo() {
        return productoRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public Optional<ProductoResponseDTO> buscarPorId(Long id) {
        return productoRepository.findById(id).map(this::mapToDTO);
    }

    public ProductoResponseDTO guardar(ProductoRequestDTO dto) {
        Map<String, Object> categoria = categoriaClient.obtenerCategoriaId(dto.getCategoriaId());

        if (categoria == null || categoria.isEmpty()) {
            throw new RuntimeException("Categoria no encontrada");
        }

        Producto producto = new Producto(
                null,
                dto.getNombreProducto(),
                dto.getPrecio(),
                dto.getStock(),
                dto.getCategoriaId()
        );
        return mapToDTO(productoRepository.save(producto));
    }

    public Optional<ProductoResponseDTO> actualizar(Long id, ProductoRequestDTO dto) {
        return productoRepository.findById(id).map(existente -> {
            Map<String, Object> categoria = categoriaClient.obtenerCategoriaId(dto.getCategoriaId());

            if (categoria == null || categoria.isEmpty()) {
                throw new RuntimeException("Categoria no encontrada");
            }

            existente.setNombre(dto.getNombreProducto());
            existente.setPrecio(dto.getPrecio());
            existente.setStock(dto.getStock());
            existente.setCategoriaId(dto.getCategoriaId());
            return mapToDTO(productoRepository.save(existente));
        });
    }

    public List<Producto> buscarPorCategoria(Long id) {
        return productoRepository.findByCategoriaId(id);
    }
}