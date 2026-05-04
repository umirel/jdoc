package org.example;

/**
 * Clase que representa una calculadora básica con operaciones aritméticas.
 *
 * @author Germán Gascón
 */
public class Calculadora {

    /**
     * Suma dos números enteros.
     *
     * @param a primer número
     * @param b segundo número
     * @return resultado de la suma
     */
    public int sumar(int a, int b) {
        return a + b;
    }

    /**
     * Divide dos números enteros.
     *
     * @param a dividendo
     * @param b divisor
     * @return resultado de la división
     * @throws ArithmeticException si el divisor es 0
     */
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("División por cero");
        }
        return a / b;
    }
}