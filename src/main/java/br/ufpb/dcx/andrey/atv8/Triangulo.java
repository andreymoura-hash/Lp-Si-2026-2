package br.ufpb.dcx.andrey.atv8;

public class Triangulo implements Figura{
    double base;
    double altura;
    public Triangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }
    public Triangulo(){
        this(0,0);
    }
    @Override
    public double calcularArea() {
        return (base*altura)/2;
    }
    public double getBase(){
        return this.base;
    }
    public void setBase(double base){
        this.base = base;
    }
    public void setAltura(double altura){
        this.altura = altura;
    }
    public double getAltura(){
        return this.altura;
    }

}
