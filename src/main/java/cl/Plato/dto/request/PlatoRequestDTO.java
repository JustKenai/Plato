package cl.Plato.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlatoRequestDTO {
    private String nombre;
    private String descripcion;
    private Double precio;
    private Boolean disponible;
}