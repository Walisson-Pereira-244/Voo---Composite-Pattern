package org.example;

public class TrechoSimples extends Trecho {

    public TrechoSimples(double preco, double tempo, String nome){
        this.Preco = preco;
        this.Tempo = tempo;
        this.nome  = nome;
    }

    @Override
    double getPreco() {
        return this.Preco + (this.Preco * 0.2);
    }

    @Override
    double getTempo() {
        return this.Tempo + 1;
    }

    @Override
    String getNome(){
        return this.nome;
    }

    @Override
    void imprimir() {


        System.out.print("Nome: "+getNome()+" Preco: "+getPreco()+" Tempo: "+getTempo());


    }
}
