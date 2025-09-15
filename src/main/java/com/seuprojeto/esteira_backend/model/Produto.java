package com.seuprojeto.esteira_backend.model;

import jakarta.persistence.*;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double peso;      // kg
    private double altura;    // m
    private double largura;   // m
    private double volume;    // m³
    private boolean validado;
    private double densidade; // kg/m³

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getLargura() { return largura; }
    public void setLargura(double largura) { this.largura = largura; }

    public double getVolume() { return volume; }
    public void setVolume(double volume) { this.volume = volume; }

    public boolean isValidado() { return validado; }
    public void setValidado(boolean validado) { this.validado = validado; }

    public double getDensidade() { return densidade; }
    public void setDensidade(double densidade) { this.densidade = densidade; }
}
