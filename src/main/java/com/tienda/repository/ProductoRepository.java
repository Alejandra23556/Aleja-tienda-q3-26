
package com.tienda.repository;

import com.tienda.domain.Producto;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    public List<Producto> findByActivoTrue();

    // Consulta derivada
    public List<Producto> findByPrecioBetweenOrderByPrecioAsc(
            double precioInf, double precioSup);

    // Consulta JPQL
    @Query(value = "SELECT p FROM Producto p "
            + "WHERE p.precio BETWEEN :precioInf AND :precioSup "
            + "ORDER BY p.precio ASC")
    public List<Producto> consultaJPQL(
            @Param("precioInf") double precioInf,
            @Param("precioSup") double precioSup);

    // Consulta SQL nativa
    @Query(nativeQuery = true,
            value = "SELECT * FROM producto p "
            + "WHERE p.precio BETWEEN :precioInf AND :precioSup "
            + "ORDER BY p.precio ASC")
    public List<Producto> consultaSQL(
            @Param("precioInf") double precioInf,
            @Param("precioSup") double precioSup);

    // PRACTICA #2: Consulta ampliada
    // Productos por categoria, rango de precios y existencias
    @Query("SELECT p FROM Producto p "
            + "WHERE p.categoria.idCategoria = :idCategoria "
            + "AND p.precio BETWEEN :precioInf AND :precioSup "
            + "AND p.activo = true "
            + "AND p.existencias > 0 "
            + "ORDER BY p.precio ASC")
    public List<Producto> consultaAmpliada(
            @Param("idCategoria") Integer idCategoria,
            @Param("precioInf") BigDecimal precioInf,
            @Param("precioSup") BigDecimal precioSup);
}
