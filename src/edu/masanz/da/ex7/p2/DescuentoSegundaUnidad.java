package edu.masanz.da.ex7.p2;

public class DescuentoSegundaUnidad implements IDescuento {
    private final double porcentaje;

    public DescuentoSegundaUnidad(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100.");
        }

        this.porcentaje = porcentaje;
    }

    @Override
    public double calcularDescuento(LineaCompra linea) {
        int unidadesConDescuento = linea.getCantidad() / 2;
        double descuentoUnitario = linea.getProducto().getPrecio() * porcentaje / 100.0;
        return unidadesConDescuento * descuentoUnitario;
    }
}
