package edu.masanz.da.ex7.p2;

public class DescuentoNxM implements IDescuento {
    private final int n;
    private final int m;

    public DescuentoNxM(int n, int m) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser mayor que cero.");
        }
        if (m < 0 || m > n) {
            throw new IllegalArgumentException("m debe estar entre 0 y n.");
        }

        this.n = n;
        this.m = m;
    }

    @Override
    public double calcularDescuento(LineaCompra linea) {
        int gruposCompletos = linea.getCantidad() / n;
        int unidadesGratis = gruposCompletos * (n - m);
        return unidadesGratis * linea.getProducto().getPrecio();
    }
}
