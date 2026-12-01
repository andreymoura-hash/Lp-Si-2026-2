package br.ufpb.dcx.andrey.atv8;


import java.util.ArrayList;

public class CalculadoraDeAreas{

    public static void main(String [] args){
        ArrayList < Figura > figuras = new ArrayList < > ();
        figuras.add(new Quadrado(2));
        figuras.add(new Triangulo(2,3));
        for (Figura f: figuras){
            System.out.printf("Área total: %.1f\n", f.calcularArea());
        }
    }

}
