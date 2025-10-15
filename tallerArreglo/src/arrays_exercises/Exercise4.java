package arrays_exercises;

import utils.Utility;
import javax.swing.*;

public class Exercise4 {
    public static void execute() {
        int size = 10;
        int[] numeros = Utility.readIntegerArray("Ingrese número ", size);
        String posiciones = "";

        for (int i = 0; i < size; i++) {
            if (numeros[i] % 10 == 4) {
                posiciones += i + " ";
            }
        }

        if (posiciones.isEmpty())
            JOptionPane.showMessageDialog(null, "No hay números terminados en 4.");
        else
            JOptionPane.showMessageDialog(null,
                    "Los números terminados en 4 están en las posiciones: " + posiciones);
    }
}
