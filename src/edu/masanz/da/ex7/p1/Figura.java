package edu.masanz.da.ex7.p1;

public abstract class Figura {

    protected int x;
    protected int y;
    protected int z;

    public Figura() {
        this.x = 0;
        this.y = 0;
        this.z = 0;
    }

    public Figura(int x, int y) {
        this.x = x;
        this.y = y;
        this.z = 0;
    }

    public Figura(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void move(int ax, int ay){
        move(ax, ay, 0);
    }

    public void move(int ax, int ay, int az){
        x += ax;
        y += ay;
        z += az;
    }

    public int getManhattan() {
        return x + y + z;
    }

    public String toString(){
        return "(" + x + "," + y + "," + z + ")";
    }

}
