package co.cue.cafeteria.producto;

import java.util.List;

/** Resumen del estado del inventario: cuántos productos hay, unidades, valor total y agotados. */
public record ResumenInventario(int productos, int unidades, long valorInventario, int agotados) {

    public static ResumenInventario de(List<Producto> lista) {
        int productos = lista.size();
        int unidades = 0;
        long valorInventario = 0;
        int agotados = 0;

        for (Producto p : lista) {
            unidades += p.getStock();
            valorInventario += (long) p.getPrecio() * p.getStock();
            if (p.getStock() == 0) {
                agotados++;
            }
        }

        return new ResumenInventario(productos, unidades, valorInventario, agotados);
    }
}
