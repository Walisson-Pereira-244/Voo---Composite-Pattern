package org.example;


public class Sistema {


    public static void main(String[] args) {


    Trecho fl_sp = new TrechoSimples(100, 4, "Floripa_SaoPaulo");

    Trecho sp_mg = new TrechoSimples(60, 2, "SaoPaulo_MinasGerais");

    TrechoComposto composto = new TrechoComposto();

    composto.add(fl_sp);
    composto.add(sp_mg);

composto.imprimir();

    
}


}