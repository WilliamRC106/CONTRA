
package com.mycompany.contra;

import java.util.*;
import java.lang.Math;

public class CONTRA {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int contra1, contador1;

        System.out.println("Digite la contraseña para ingresar");
        contador1 = 0;
        do {
            contra1 = input.nextInt();
            System.out.println("La repetición: " + contador1);
            if (contra1 != 123456) {
                for (contador1 = 1; contador1 <= 3; contador1++) {
                    System.out.println("Intenta otra vez, tus intentos son limitados");
                    contra1 = input.nextInt();
                    System.out.println("La repetición: " + contador1);
                }
            }
        } while (contra1 != 123456);
        System.out.println("Bienvenido Usuario");
    }
}
