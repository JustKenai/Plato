package cl.Plato.service;

import cl.Plato.dto.request.PlatoRequestDTO;
import cl.Plato.dto.response.PlatoResponseDTO;
import cl.Plato.model.Plato;
import cl.Plato.repository.PlatoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlatoService {

    private final PlatoRepository platoRepository;

    private PlatoResponseDTO mapToDTO(Plato plato) {
        Double precioObj = plato.getPrecio();
        Boolean disponibleObj = plato.getDisponible();
        double precio = precioObj != null ? precioObj : 0.0;
        boolean disponible = disponibleObj != null ? disponibleObj : true;

        return new PlatoResponseDTO(
                plato.getId(),
                plato.getNombre(),
                plato.getDescripcion(),
                precio,
                disponible
        );
    }

    public void eliminar(Long id) {
        platoRepository.deleteById(id);
    }

    public List<PlatoResponseDTO> buscarTodo() {
        return platoRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Optional<PlatoResponseDTO> buscarPorId(Long id) {
        return platoRepository.findById(id).map(this::mapToDTO);
    }

    public PlatoResponseDTO guardar(PlatoRequestDTO dto) {
        double precio = dto.getPrecio() != null ? dto.getPrecio() : 0.0;
        boolean disponible = dto.getDisponible() != null ? dto.getDisponible() : true;

        Plato plato = new Plato(
                null,
                dto.getNombre(),
                dto.getDescripcion(),
                precio,
                disponible
        );
        return mapToDTO(platoRepository.save(plato));
    }

    public Optional<PlatoResponseDTO> actualizar(Long id, PlatoRequestDTO dto) {
        return platoRepository.findById(id).map(existente -> {
            existente.setNombre(dto.getNombre());
            existente.setDescripcion(dto.getDescripcion());
            existente.setPrecio(dto.getPrecio() != null ? dto.getPrecio() : existente.getPrecio());
            existente.setDisponible(dto.getDisponible() != null ? dto.getDisponible() : existente.getDisponible());
            return mapToDTO(platoRepository.save(existente));
        });
    }


}