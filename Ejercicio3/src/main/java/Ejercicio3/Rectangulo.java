/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3;

/**
 *
 * @author oeara
 */
public class Rectangulo {
     protected double base, altura;

    public Rectangulo(double base, double altura) { 
        this.base = base; 
        this.altura = altura; 
    }

    public double calcularArea() { 
        return base * altura; 
    }

    public double calcularPerimetro() { 
        return 2 * (base + altura); 
    }
    
}
