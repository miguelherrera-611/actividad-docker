package co.cue.cafeteria.venta;

import static org.assertj.core.api.Assertions.assertThat;

import co.cue.cafeteria.producto.Categoria;
import co.cue.cafeteria.producto.Producto;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

/** Prueba de la capa de datos: VentaRepository de verdad contra una base H2 en memoria. */
@DataJpaTest
class VentaRepositoryTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private VentaRepository ventas;

    @Test
    void sumaUnidadesYTotalPorProductoOrdenaDelQueMasVendioAlQueMenos() {
        Producto capuchino = new Producto("Capuchino", Categoria.BEBIDA, 5500, 40);
        Producto pandebono = new Producto("Pandebono", Categoria.PANADERIA, 2500, 30);
        entityManager.persist(capuchino);
        entityManager.persist(pandebono);

        ventas.save(new Venta(capuchino, 3, 16500));
        ventas.save(new Venta(capuchino, 2, 11000));
        ventas.save(new Venta(pandebono, 12, 27000));

        assertThat(ventas.totalesPorProducto()).containsExactly(
                new TotalPorProducto("Capuchino", 5, 27500),
                new TotalPorProducto("Pandebono", 12, 27000));
    }
}
