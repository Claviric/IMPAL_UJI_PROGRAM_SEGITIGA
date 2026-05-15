/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugas6.kasus_uji_program_segitiga;

/**
 *
 * @author acer
 */
import java.util.Scanner;
import java.util.Locale;
public class TUGAS6Kasus_Uji_Program_Segitiga {

     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);
        System.out.println("Triangle Classifier Program");
        System.out.println("---------------------------");

        System.out.print("Input side a: ");
        double a = input.nextDouble();

        System.out.print("Input side b: ");
        double b = input.nextDouble();

        System.out.print("Input side c: ");
        double c = input.nextDouble();

        String result = TriangleClassifier.classify(a, b, c);

        System.out.println();
        System.out.println("Result: " + result);

        input.close();
    }
}
