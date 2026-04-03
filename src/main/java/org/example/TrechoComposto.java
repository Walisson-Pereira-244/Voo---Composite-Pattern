package org.example;

import java.util.ArrayList;
import java.util.List;

public class TrechoComposto extends Trecho{

    private List<Trecho> trechos = new ArrayList<>();


    @Override
    double getTempo(){
        return this.Tempo;
    }

    @Override
    double getPreco(){
        return this.Preco;
    }
    @Override
    String getNome(){
        return this.nome;
    }

    public void add(Trecho trecho){
        trechos.add(trecho);
    }

    public void remove(Trecho trecho){
        trechos.remove(trecho);
    }

    public Trecho getTrecho(int index){
        return trechos.get(index);
    }



    @Override
     void imprimir(){
        for(Trecho trecho:trechos){
            trecho.imprimir();
        }
    }

}
