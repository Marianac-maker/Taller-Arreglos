package arrays_exercises;

import utils.Utility;
import javax.swing.*;

public class Exercise2 {
    public static void execute() {
        int size = 10;
        int[] numeros = Utility.readIntegerArray("Ingrese número ", size);

        int mayorPrimo = -1;
        int posicion = -1;

        for (int i = 0; i < size; i++) {
            if (Utility.Utility(numeros[i])) {
                if (numeros[i] > mayorPrimo) {
                    mayorPrimo = numeros[i];
                    posicion = i;
                }
            }
        }

        if (posicion != -1)
            JOptionPane.showMessageDialog(null,
                    "El mayor número primo es: " + mayorPrimo + "\nPosición: " + posicion);
        else
            JOptionPane.showMessageDialog(null, "No se ingresaron números primos.");
    }
}
