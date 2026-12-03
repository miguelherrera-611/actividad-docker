package co.cue.cafeteria.producto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class ResumenInventarioTest {

    @Test
    void calculaElResumenDelMenuInicial() {
        List<Producto> productos = List.of(
                new Producto("Café americano", Categoria.BEBIDA, 3500, 50),
                new Producto("Capuchino", Categoria.BEBIDA, 5500, 40),
                new Producto("Jugo de mora", Categoria.BEBIDA, 6000, 20),
                new Producto("Pandebono", Categoria.PANADERIA, 2500, 30),
                new Producto("Croissant", Categoria.PANADERIA, 4500, 15),
                new Producto("Torta de zanahoria", Categoria.POSTRE, 7000, 4));

        ResumenInventario resumen = ResumenInventario.de(productos);

        assertThat(resumen).isEqualTo(new ResumenInventario(6, 159, 685500, 0));
    }

    @Test
    void conUnaListaVaciaTodoQuedaEnCero() {
        ResumenInventario resumen = ResumenInventario.de(List.of());

        assertThat(resumen).isEqualTo(new ResumenInventario(0, 0, 0, 0));
    }

    @Test
    void elValorDelInventarioNoSeDesborda() {
        Producto carisimo = new Producto("Carísimo", Categoria.POSTRE, 2_000_000_000, 2);

        ResumenInventario resumen = ResumenInventario.de(List.of(carisimo));

        assertThat(resumen.valorInventario()).isEqualTo(4_000_000_000L);
    }
}
