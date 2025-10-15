package arrays_exercises;

import utils.Utility;
import javax.swing.*;

public class Exercise1 {
    public static void execute() {
        int size = 10;
        int[] numeros = Utility.readIntegerArray("Ingrese número ", size);

        int mayor = numeros[0];
        int posicion = 0;

        for (int i = 1; i < size; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posicion = i;
            }
        }

        JOptionPane.showMessageDialog(null,
                "El número mayor es: " + mayor + "\nPosición en el arreglo: " + posicion);
    }
}