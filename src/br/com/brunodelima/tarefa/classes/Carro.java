package br.com.brunodelima.tarefa.classes;

public class Carro {

    private String  marca;
    private String  modelo;
    private int     ano;
    private double  velocidade;
    private boolean ligado;

    public Carro(String marca, String modelo, int ano) {
        this.marca      = marca;
        this.modelo     = modelo;
        this.ano        = ano;
        this.velocidade = 0;
        this.ligado     = false;
    }

    public void ligar() {
        this.ligado = true;
        System.out.println("Motor ligado!");
    }

    public void desligar() {
        this.ligado     = false;
        this.velocidade = 0;
        System.out.println("Motor desligado.");
    }

    public void acelerar(double incremento) {
        if (ligado) {
            velocidade += incremento;
            System.out.println("Velocidade: " + velocidade + " km/h");
        } else {
            System.out.println("Ligue o carro primeiro!");
        }
    }

    public String descricao() {
        return marca + " " + modelo + " (" + ano + ")";
    }
}
