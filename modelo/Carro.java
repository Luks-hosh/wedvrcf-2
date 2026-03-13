package com.sgp.modelos;  

public class Carro {
    
    private String modelo;  
    private int ano;  
    private double preco; 

    public Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
        this.preco = 0.0;
    }

    
    public Carro() {
        this.modelo = "Fusca";
        this.ano = 2000;
        this.preco = 15000.0;
    }

   
    public Carro(String modelo, int ano, double preco) {
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
    }

    
    public void exibirInfo() {
        System.out.println("Carro: " + modelo + " | Ano: " + ano + " | Preço: R$ " + preco);
    }

    
    
    
    public String getModelo() {
        return modelo;
    }

    
    public int getAno() {
        return ano;
    }

    
    public double getPreco() {
        return preco;
    }

    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    
    public void setAno(int ano) {
        this.ano = ano;
    }

    
    public void setPreco(double preco) {
        this.preco = preco;
    }

    
    @Override
    public String toString() {
        return "Carro [modelo=" + modelo + ", ano=" + ano + ", preco=" + preco + "]";
    }
}