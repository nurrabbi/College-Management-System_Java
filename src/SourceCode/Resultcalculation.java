/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SourceCode;

import java.util.Scanner;

/**
 *
 * @author Eftial
 */
public class Resultcalculation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double first, second, third, fourth, fifth, sixth, seventh, last, total, CGPA1, CGPA2, CGPA3, CGPA4, CGPA5, CGPA6, CGPA7, CGPA8, CGPA;
        System.out.println("enter first result");
        first = sc.nextDouble();
        System.out.println("enter second result");
        second = sc.nextDouble();
        System.out.println("enter third result");
        third = sc.nextDouble();
        System.out.println("enter fourth result");
        fourth = sc.nextDouble();
        System.out.println("enter fifth result");
        fifth = sc.nextDouble();
        System.out.println("enter sixth result");
        sixth = sc.nextDouble();
        System.out.println("enter seventh result");
        seventh = sc.nextDouble();
        System.out.println("enter Final result");
        last = sc.nextDouble();
        total = first + second + third + fourth + fifth + sixth + seventh + last;
        System.out.println("Total Result Is " + total);

        CGPA1 = (first * 5) / 100;
        System.out.println("First Result Is " + CGPA1);
        CGPA2 = (second * 5) / 100;
        System.out.println("Second Result Is " + CGPA2);
        CGPA3 = (third * 5) / 100;
        System.out.println("Third Result Is " + CGPA3);
        CGPA4 = (fourth * 10) / 100;
        System.out.println("Fourth Result Is " + CGPA4);
        CGPA5 = (fifth * 15) / 100;
        System.out.println("Fifth Result Is " + CGPA5);
        CGPA6 = (sixth * 15) / 100;
        System.out.println("Sixth Result Is " + CGPA6);
        CGPA7 = (seventh * 25) / 100;
        System.out.println("Seventh Result Is " + CGPA7);
        CGPA8 = (last * 30) / 100;
        System.out.println("Final Result Is " + CGPA8);

        CGPA = (CGPA1 + CGPA2 + CGPA3 + CGPA4 + CGPA5 + CGPA6 + CGPA7 + CGPA8);
        System.out.println("Total CGPA Is " + CGPA);

    }

}
