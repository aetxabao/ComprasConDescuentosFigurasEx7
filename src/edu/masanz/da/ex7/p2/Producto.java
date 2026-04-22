package edu.masanz.da.ex7.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Producto implements Comparable<Producto> {
    private final int id;
    private final String nombre;
    private final double precio;

    public Producto(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }


    @Override
    public int compareTo(Producto other) {
        return Double.compare(this.precio, other.precio);
    }

    @Override
    public String toString() {
        return String.format("%d. %s (%.2fE)", id, nombre, precio);
    }

    public static void main() {
        List<Producto> lista = new ArrayList<>();
        lista.add(new Producto(1, "Cafe molido premium", 6.95));
        lista.add(new Producto(2, "Refresco de naranja", 1.80));
        lista.add(new Producto(3, "Caja de cereales", 3.25));
        lista.add(new Producto(4, "Gel de ducha", 4.50));
        Collections.sort(lista);
        for (Producto p : lista) {
            System.out.print(p.id + " ");
        }
    }
}
