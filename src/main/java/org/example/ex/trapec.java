package org.example.ex;

public class trapec extends S{
    public int a;
    public int h;

    public trapec (int a, int h){
        a = this.a;
        h = this.h;
    }

    @Override
    public int s() {
        int pl = a*h;
        System.out.println("Площадь =" + pl);
        return pl;
    }
}
