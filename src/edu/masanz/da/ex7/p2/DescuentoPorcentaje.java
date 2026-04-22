package edu.masanz.da.ex7.p2;

public class DescuentoPorcentaje implements IDescuento {
    private final double porcentaje;

    public DescuentoPorcentaje(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100.");
        }

        this.porcentaje = porcentaje;
    }

    @Override
    public double calcularDescuento(LineaCompra linea) {
        return linea.calcularSubtotal() * porcentaje / 100.0;
    }
}
