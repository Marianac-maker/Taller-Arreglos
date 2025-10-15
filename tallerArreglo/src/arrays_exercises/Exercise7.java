package arrays_exercises;

import utils.Utility;
import javax.swing.*;

public class Exercise7 {
    public static void execute() {
        int size = 10;
        int[] numeros = Utility.readIntegerArray("Ingrese número ", size);

        int maxSumaDigitos = -1;
        int numeroMayorSuma = 0;
        int posicion = 0;

        for (int i = 0; i < size; i++) {
            int suma = Utility.sumDigits(numeros[i]);
            if (suma > maxSumaDigitos) {
                maxSumaDigitos = suma;
                numeroMayorSuma = numeros[i];
                posicion = i;
            }
        }

        JOptionPane.showMessageDialog(null,
                "El número con la mayor suma de dígitos es: " + numeroMayorSuma +
                        "\nSuma de dígitos: " + maxSumaDigitos +
                        "\nPosición: " + posicion);
    }
}
