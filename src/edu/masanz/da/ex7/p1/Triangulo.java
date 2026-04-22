package edu.masanz.da.ex7.p1;

public class Triangulo extends Cuadrado implements IArea {

    public Triangulo(int width, int height) {
        super(width, height);
        move(width/2, -height);
    }

    @Override
    public int getArea() {
        return width * height / 2;
    }

}
