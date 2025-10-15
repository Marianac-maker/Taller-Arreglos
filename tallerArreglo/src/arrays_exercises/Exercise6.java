package arrays_exercises;

import utils.Utility;
import javax.swing.*;

public class Exercise6 {
    public static void execute() {
        int size = 10;
        int[] numeros = Utility.readIntegerArray("Ingrese número ", size);

        double suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        double promedio = suma / size;

        boolean encontrado = false;
        for (int num : numeros) {
            if (num == promedio) {
                encontrado = true;
                break;
            }
        }

        String mensaje = "El promedio es: " + promedio + "\n";
        mensaje += encontrado ? "El promedio está en el arreglo." : "El promedio NO está en el arreglo.";

        JOptionPane.showMessageDialog(null, mensaje);
    }
}