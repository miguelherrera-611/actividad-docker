package co.cue.cafeteria.venta;

/** Total vendido de un producto: cuántas unidades y cuánto dinero sumaron sus ventas. */
public record TotalPorProducto(String producto, long unidades, long total) {
}
