package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CellPhone cellPhone1 = new CellPhone();

        cellPhone1.setSerialNumber("2597153");
        cellPhone1.setModel("iPhone 15 Pro Max");
        cellPhone1.setCarrier("Verizon");
        cellPhone1.setPhoneNumber("888-555-1234");
        cellPhone1.setOwner("Sandra");
        cellPhone1.display();

        CellPhone cellPhone2 = new CellPhone();

        System.out.println("What is the serial number? ");
        cellPhone2.setSerialNumber(scanner.nextLine());
        System.out.println("What model is the phone? ");
        cellPhone2.setModel(scanner.nextLine());
        System.out.println("Who is the carrier? ");
        cellPhone2.setCarrier(scanner.nextLine());
        System.out.println("What is the phone number? ");
        cellPhone2.setPhoneNumber(scanner.nextLine());
        System.out.println("Who is the owner of the phone? ");
        cellPhone2.setOwner(scanner.nextLine());

        cellPhone2.dial("855-555-2222");

        CellPhone cellPhone3 = new CellPhone("1234", "iPhone4", "Sprint", "012-345-6789", "John Doe");

        System.out.println(cellPhone3);
    }
}
