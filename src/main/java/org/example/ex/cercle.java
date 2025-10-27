package org.example.ex;

public class cercle extends S{
    public int a;
    public int b;
    public cercle(int a, int b){
        this.a = a;
        this.b = b;
    }

    @Override
    public int s() {
        int s = a*b;
        System.out.println("Площадь =" + s);
        return s;
    }
}
