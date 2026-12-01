package br.ufpb.dcx.andrey.atv8;
public class TestaCaixaDeSom {
    public static void main(String[]args){
    CaixaDeSom caixa = new CaixaDeSom();
    Cachorro cachorro1 = new Cachorro("Rex");
    Cachorro cachorro2 = new Cachorro("Mel");
    Cachorro cachorro3 = new Cachorro("james");
    Tambor tambor1 = new Tambor("22x32", "Nelore");
    Tambor tambor2 = new Tambor("32x22", "Adidas");
    caixa.adicionarEmissor(tambor1);
    caixa.adicionarEmissor(tambor2);
    caixa.adicionarEmissor(cachorro1);
    caixa.adicionarEmissor(cachorro2);
    caixa.adicionarEmissor(cachorro3);
    caixa.tocarTodosOsEmissores();
    }
}
