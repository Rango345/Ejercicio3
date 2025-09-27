/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3;

/**
 *
 * @author oeara
 */
public class Triangulo {
     private double base, altura;

    public Triangulo(double base, double altura) { 
        this.base = base; 
        this.altura = altura; 
    }

    public double calcularArea() { 
        return (base * altura) / 2.0; 
    }

    public double calcularPerimetro() { 
        return base + altura + calcularHipotenusa(); 
    }

    public double calcularHipotenusa() { 
        return Math.sqrt(base * base + altura * altura); 
    }

    public String determinarTipo() {
        double a = base, b = altura, c = calcularHipotenusa();
        double eps = 1e-9;
        if (Math.abs(a - b) < eps && Math.abs(b - c) < eps) return "Equilátero";
        if (Math.abs(a - b) < eps || Math.abs(a - c) < eps || Math.abs(b - c) < eps) return "Isósceles";
        return "Escaleno";
    }
    
}
