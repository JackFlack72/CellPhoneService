package com.pluralsight;

public class CellPhoneApplication {
    public static void main(String[] args) {
        CellPhone cellPhone = new CellPhone();

        cellPhone.setSerialNumber("2597153");
        cellPhone.setModel("iPhone 15 Pro Max");
        cellPhone.setCarrier("Verizon");
        cellPhone.setPhoneNumber("888-555-1234");
        cellPhone.setOwner("Sandra");

        System.out.println(cellPhone.getSerialNumber());
        System.out.println(cellPhone.getModel());
        System.out.println(cellPhone.getCarrier());
        System.out.println(cellPhone.getPhoneNumber());
        System.out.println(cellPhone.getOwner());

    }
}
