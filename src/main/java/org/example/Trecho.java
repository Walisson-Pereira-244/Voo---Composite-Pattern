package org.example;

public abstract class Trecho {

    protected double Preco;
    protected double Tempo;
    protected String nome;



     abstract double getPreco();
     abstract double getTempo();
     abstract void imprimir();
     abstract String getNome();
}
