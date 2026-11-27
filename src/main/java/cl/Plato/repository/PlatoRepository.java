package cl.Plato.repository;

import cl.Plato.model.Plato;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PlatoRepository extends JpaRepository<Plato, Long> {
    /*
     * JpaRepository<Entidad, TipoPK> hereda:
     * save()        → INSERT o UPDATE automático
     * findById()    → SELECT WHERE id = ?
     * findAll()     → SELECT * FROM categorias
     * deleteById()  → DELETE WHERE id = ?
     * count()       → SELECT COUNT(*)
     * existsById()  → comprueba si existe un id
     * */

}