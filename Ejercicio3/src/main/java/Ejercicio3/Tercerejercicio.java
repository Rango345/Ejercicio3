/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3;
import javax.swing.JOptionPane;


/**
 *
 * @author oeara
 */
public class Tercerejercicio {
  public static void main(String[] args) {
        String menu = "Seleccione una figura:\n"
                + "1. Círculo\n"
                + "2. Rectángulo\n"
                + "3. Cuadrado\n"
                + "4. Triángulo\n"
                + "5. Salir";

        while (true) {
            String opcionStr = JOptionPane.showInputDialog(null, menu, "Menú", JOptionPane.QUESTION_MESSAGE);
            if (opcionStr == null) break; // salir si se cancela la ventana

            int opcion = Integer.parseInt(opcionStr.trim()); // ⚠️ Ojo: si no ponen número, se rompe

            switch (opcion) {
                case 1: {
                    double radio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el radio:"));
                    Circulo c = new Circulo(radio);
                    JOptionPane.showMessageDialog(null,
                            "Área: " + c.calcularArea() + "\nPerímetro: " + c.calcularPerimetro());
                    break;
                }
                case 2: {
                    double base = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la base:"));
                    double altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la altura:"));
                    Rectangulo r = new Rectangulo(base, altura);
                    JOptionPane.showMessageDialog(null,
                            "Área: " + r.calcularArea() + "\nPerímetro: " + r.calcularPerimetro());
                    break;
                }
                case 3: {
                    double lado = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado:"));
                    Cuadrado cu = new Cuadrado(lado);
                    JOptionPane.showMessageDialog(null,
                            "Área: " + cu.calcularArea() + "\nPerímetro: " + cu.calcularPerimetro());
                    break;
                }
                case 4: {
                    double baseT = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la base:"));
                    double alturaT = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la altura:"));
                    Triangulo t = new Triangulo(baseT, alturaT);
                    JOptionPane.showMessageDialog(null,
                            "Área: " + t.calcularArea() +
                                    "\nPerímetro: " + t.calcularPerimetro() +
                                    "\nHipotenusa: " + t.calcularHipotenusa() +
                                    "\nTipo: " + t.determinarTipo());
                    break;
                }
                case 5:
                    JOptionPane.showMessageDialog(null, "Saliendo...");
                    return;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    }
}
    
