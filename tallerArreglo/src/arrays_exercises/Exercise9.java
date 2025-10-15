package arrays_exercises;

import utils.Utility;
import javax.swing.*;

public class Exercise9 {
    public static void execute() {
        int size = 10;
        int[] numeros = Utility.readIntegerArray("Ingrese número ", size);
        StringBuilder resultado = new StringBuilder();

        for (int num : numeros) {
            resultado.append("Números entre 1 y ").append(num).append(":\n");
            for (int i = 1; i <= num; i++) {
                resultado.append(i).append(" ");
            }
            resultado.append("\n\n");
        }

        JOptionPane.showMessageDialog(null, resultado.toString());
    }
}
