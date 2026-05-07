package br.com.brunodelima.tarefa.classes;

public class Main {

    public static void main(String[] args) {

        Carro meuCarro = new Carro("Toyota", "Corolla", 2023);


        System.out.println(meuCarro.descricao());

        meuCarro.ligar();

        meuCarro.acelerar(60);

        meuCarro.desligar();


    }
}