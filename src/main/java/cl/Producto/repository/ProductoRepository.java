package cl.Producto.repository;

import cl.Producto.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    /*
     * JpaRepository<Entidad, TipoPK> hereda:
     * save()        → INSERT o UPDATE automático
     * findById()    → SELECT WHERE id = ?
     * findAll()     → SELECT * FROM categorias
     * deleteById()  → DELETE WHERE id = ?
     * count()       → SELECT COUNT(*)
     * existsById()  → comprueba si existe un id
     * */
    @Query("SELECT p FROM Producto p WHERE p.categoriaId = :categoriaId")
    List<Producto> findByCategoriaId(@Param("categoriaId")Long categoriaId);
}