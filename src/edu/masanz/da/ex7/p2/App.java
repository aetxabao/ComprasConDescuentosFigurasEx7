package edu.masanz.da.ex7.p2;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        
        List<LineaCompra> lineasCompra = new ArrayList<>();

        lineasCompra.add(new LineaCompra(
                new Producto(1, "Cafe molido premium", 6.95),
                2,
                new SinDescuento()));
//
//        IDescuento d3x2 = new DescuentoNxM(3, 2);
//        lineasCompra.add(new LineaCompra(
//                new Producto(2, "Refresco de naranja", 1.80),
//                6, d3x2));
//
//        LineaCompra cdc = new LineaCompra(new Producto(4, "Caja de cereales", 3.25), 5, new SinDescuento());
//        IDescuento dRnd = new IDescuento() {
//            @Override
//            public double calcularDescuento(LineaCompra linea) {
//                double porcentaje = Math.random() * 100;
//                return linea.calcularSubtotal() * porcentaje / 100.0;
//            }
//        };
//        cdc.setDescuento(dRnd);
//        lineasCompra.add(cdc);
//
//        LineaCompra lc = new LineaCompra(new Producto(4, "Gel de ducha", 4.50), 5, linea -> {
//            double porcentaje = Math.round(Math.random() * 5) * 10;
//            return linea.calcularSubtotal() * porcentaje / 100.0;
//        });
//        lineasCompra.add(lc);
//
//        double totalCompra = 0;
//
//        System.out.println("Resumen de la compra");
//        System.out.println("--------------------");
//
//        for (LineaCompra linea : lineasCompra) {
//            double subtotal = linea.calcularSubtotal();
//            double descuento = linea.calcularDescuento();
//            double total = linea.calcularTotal();
//            totalCompra += total;
//
//            System.out.println("Producto: " + linea.getProducto().getNombre());
//            System.out.println("Cantidad: " + linea.getCantidad());
//            System.out.printf("Subtotal: %.2f EUR%n", subtotal);
//            System.out.printf("Descuento: %.2f EUR%n", descuento);
//            System.out.printf("Total linea: %.2f EUR%n", total);
//            System.out.println();
//        }
//
//        System.out.printf("Total compra: %.2f EUR%n", totalCompra);

        double dtoTotal = 0;

        System.out.println("Resumen de la compra");
        System.out.println("--------------------");

        for (LineaCompra linea : lineasCompra) {
            dtoTotal += linea.calcularDescuento();
//            dtoTotal += linea.getDescuento().calcularDescuento(this);
            //dtoTotal += linea.calcularTotal() - linea.calcularSubtotal();
//            dtoTotal += new IDescuento() {
//                @Override
//                public double calcularDescuento(LineaCompra linea) {
//                    return linea.calcularTotal() - linea.calcularSubtotal();
//                }
//            }.calcularDescuento(linea);
        }

        System.out.printf("Descuento total compra: %.2f EUR%n", dtoTotal);
    }
}
