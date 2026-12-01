package br.ufpb.dcx.andrey.atv8;

public class Cachorro implements EmissorDeSom {
    private String nome;
    public Cachorro(String nome){
        this.nome = nome;
    }
    public String emitirSom(){
        return "Au Au";
    }
}
