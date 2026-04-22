package edu.masanz.da.ex7.p1;

public class Cuadrado extends Figura implements IArea  {

    protected int width;
    protected int height;

    public Cuadrado(int width, int height) {
        super(-width/2, height/2);
        this.width = width;
        this.height = height;
    }

    @Override
    public int getArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }

}
