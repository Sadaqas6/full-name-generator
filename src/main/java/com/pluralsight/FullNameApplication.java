package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("---Full Name Application--");

        System.out.print("Enter your First Name: ");
        String firstName = sc.nextLine().trim();

        System.out.print("Enter Middle Name: ");
        String middleName = sc.nextLine().trim();

        System.out.print("Enter your Last Name: ");
        String lastName = sc.nextLine().trim();

        System.out.print("(Optional) Suffix: ");
        String suffix = sc.nextLine().trim();

        System.out.println("Full Name: " + firstName + " "+ middleName + " " + lastName + " " + suffix);

    }
}
