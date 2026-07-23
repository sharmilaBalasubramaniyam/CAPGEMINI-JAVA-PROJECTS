package com.tableperclass;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        int choice;

        do {

            System.out.println("\n========= ONLINE SHOPPING MENU =========");
            System.out.println("1. Add Electronics");
            System.out.println("2. Add Clothing");
            System.out.println("3. Add Furniture");
            System.out.println("4. View All Products");
            System.out.println("5. Search Product by ID");
            System.out.println("6. Update Electronics Warranty");
            System.out.println("7. Delete Clothing");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Product Name: ");
                sc.nextLine();
                String eName = sc.nextLine();

                System.out.print("Enter Price: ");
                double ePrice = sc.nextDouble();

                System.out.print("Enter Warranty Years: ");
                int warranty = sc.nextInt();

                Electronics electronics = new Electronics(0, eName, ePrice, warranty);
                dao.addElectronics(electronics);

                break;

            case 2:

                System.out.print("Enter Product Name: ");
                sc.nextLine();
                String cName = sc.nextLine();

                System.out.print("Enter Price: ");
                double cPrice = sc.nextDouble();

                System.out.print("Enter Size: ");
                sc.nextLine();
                String size = sc.nextLine();

                Clothing clothing = new Clothing(0, cName, cPrice, size);
                dao.addClothing(clothing);

                break;

            case 3:

                System.out.print("Enter Product Name: ");
                sc.nextLine();
                String fName = sc.nextLine();

                System.out.print("Enter Price: ");
                double fPrice = sc.nextDouble();

                System.out.print("Enter Material: ");
                sc.nextLine();
                String material = sc.nextLine();

                Furniture furniture = new Furniture(0, fName, fPrice, material);
                dao.addFurniture(furniture);

                break;

            case 4:

                dao.viewAllProducts();
                break;

            case 5:

                System.out.print("Enter Product ID: ");
                int searchId = sc.nextInt();

                dao.searchProduct(searchId);

                break;

            case 6:

                System.out.print("Enter Electronics ID: ");
                int updateId = sc.nextInt();

                System.out.print("Enter New Warranty: ");
                int newWarranty = sc.nextInt();

                dao.updateWarranty(updateId, newWarranty);

                break;

            case 7:

                System.out.print("Enter Clothing ID: ");
                int deleteId = sc.nextInt();

                dao.deleteClothing(deleteId);

                break;

            case 8:

                System.out.println("Thank You!");
                break;

            default:

                System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}