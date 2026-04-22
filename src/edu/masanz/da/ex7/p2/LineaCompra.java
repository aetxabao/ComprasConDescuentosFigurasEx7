package edu.masanz.da.ex7.p2;

public class LineaCompra {
    private Producto producto;
    private int cantidad;
    private IDescuento descuento;

    public LineaCompra(Producto producto, int cantidad, IDescuento descuento) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.descuento = descuento;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public IDescuento getDescuento() {
        return descuento;
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public double calcularDescuento() {
        return descuento.calcularDescuento(this);
    }

    public double calcularTotal() {
        return calcularSubtotal() - calcularDescuento();
    }

    public void setDescuento(IDescuento descuento) {
        this.descuento = descuento;
    }
}
