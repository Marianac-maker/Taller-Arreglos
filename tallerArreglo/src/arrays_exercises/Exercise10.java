package arrays_exercises;

import utils.Utility;
import javax.swing.*;

public class Exercise10 {
    public static void execute() {
        int n = Utility.readInteger("Enter the number of students (max 50)");
        int[] ids = new int[n];
        int[] genders = new int[n];
        int[] works = new int[n];
        int[] salaries = new int[n];

        for (int i = 0; i < n; i++) {
            ids[i] = Utility.readInteger("ID of student " + (i + 1));
            genders[i] = Utility.readInteger("Gender (1 = Male, 2 = Female)");
            works[i] = Utility.readInteger("Does the student work? (1 = Yes, 2 = No)");
            salaries[i] = Utility.readInteger("Salary of student " + (i + 1));
        }

        int males = 0, females = 0;
        int workingMales = 0, workingFemales = 0;
        int totalMaleSalaries = 0, totalFemaleSalaries = 0;

        for (int i = 0; i < n; i++) {
            if (genders[i] == 1) {
                males++;
                if (works[i] == 1) {
                    workingMales++;
                    totalMaleSalaries += salaries[i];
                }
            } else if (genders[i] == 2) {
                females++;
                if (works[i] == 1) {
                    workingFemales++;
                    totalFemaleSalaries += salaries[i];
                }
            }
        }

        double malePercentage = (males * 100.0) / n;
        double femalePercentage = (females * 100.0) / n;
        double avgMaleSalary = workingMales > 0 ? (totalMaleSalaries / (double) workingMales) : 0;
        double avgFemaleSalary = workingFemales > 0 ? (totalFemaleSalaries / (double) workingFemales) : 0;

        String message =
                "Percentage of males: " + malePercentage + "%\n" +
                        "Percentage of females: " + femalePercentage + "%\n" +
                        "Percentage of working males: " + (workingMales * 100.0 / n) + "%\n" +
                        "Average salary of working males: " + avgMaleSalary + "\n" +
                        "Percentage of working females: " + (workingFemales * 100.0 / n) + "%\n" +
                        "Average salary of working females: " + avgFemaleSalary;

        JOptionPane.showMessageDialog(null, message);
    }
}
