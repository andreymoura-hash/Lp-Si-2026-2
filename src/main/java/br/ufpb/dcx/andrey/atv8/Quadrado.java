package br.ufpb.dcx.andrey.atv8;

public class Quadrado implements Figura{
    double lado;
    public Quadrado(double lado){
        this.lado = lado;
    }
    public Quadrado(){
        this(0);
    }
    @Override
    public double calcularArea(){
        return lado*lado;
    }
    public double getLado(){
        return this.lado;
    }
    public void setLado(double lado){
        this.lado = lado;
    }
}