package arrays_exercises;

import utils.Utility;
import javax.swing.*;

public class Exercise5 {
    public static void execute() {
        int size = 10;
        int[] numeros = Utility.readIntegerArray("Ingrese número ", size);

        int mayor = numeros[0];
        for (int i = 1; i < size; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        int contador = 0;
        for (int numero : numeros) {
            if (numero == mayor) contador++;
        }

        JOptionPane.showMessageDialog(null,
                "El número mayor es: " + mayor + "\nSe repite " + contador + " veces.");
    }
}
