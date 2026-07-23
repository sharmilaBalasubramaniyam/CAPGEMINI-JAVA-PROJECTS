package com.mappedsuperclass;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        while (true) {

            System.out.println("\n========= ONLINE SHOPPING MENU =========");
            System.out.println("1. Add Electronics");
            System.out.println("2. Add Clothing");
            System.out.println("3. Add Furniture");
            System.out.println("4. View All Electronics");
            System.out.println("5. View All Clothing");
            System.out.println("6. View All Furniture");
            System.out.println("7. Search Electronics by ID");
            System.out.println("8. Update Electronics Warranty");
            System.out.println("9. Delete Clothing");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                sc.nextLine();

                System.out.print("Enter Product Name: ");
                String ename = sc.nextLine();

                System.out.print("Enter Price: ");
                double eprice = sc.nextDouble();

                System.out.print("Enter Warranty Years: ");
                int warranty = sc.nextInt();

                Electronics e = new Electronics();
                e.setName(ename);
                e.setPrice(eprice);
                e.setWarrantyYears(warranty);

                dao.addElectronics(e);

                break;

            case 2:

                sc.nextLine();

                System.out.print("Enter Product Name: ");
                String cname = sc.nextLine();

                System.out.print("Enter Price: ");
                double cprice = sc.nextDouble();

                sc.nextLine();

                System.out.print("Enter Size: ");
                String size = sc.nextLine();

                Clothing c = new Clothing();
                c.setName(cname);
                c.setPrice(cprice);
                c.setSize(size);

                dao.addClothing(c);

                break;

            case 3:

                sc.nextLine();

                System.out.print("Enter Product Name: ");
                String fname = sc.nextLine();

                System.out.print("Enter Price: ");
                double fprice = sc.nextDouble();

                sc.nextLine();

                System.out.print("Enter Material: ");
                String material = sc.nextLine();

                Furniture f = new Furniture();
                f.setName(fname);
                f.setPrice(fprice);
                f.setMaterial(material);

                dao.addFurniture(f);

                break;

            case 4:

                dao.viewAllElectronics();

                break;

            case 5:

                dao.viewAllClothing();

                break;

            case 6:

                dao.viewAllFurniture();

                break;

            case 7:

                System.out.print("Enter Electronics ID: ");
                int id = sc.nextInt();

                dao.searchElectronics(id);

                break;

            case 8:

                System.out.print("Enter Electronics ID: ");
                int eid = sc.nextInt();

                System.out.print("Enter New Warranty Years: ");
                int years = sc.nextInt();

                dao.updateWarranty(eid, years);

                break;

            case 9:

                System.out.print("Enter Clothing ID: ");
                int cid = sc.nextInt();

                dao.deleteClothing(cid);

                break;

            case 10:

                System.out.println("Thank You!");
                sc.close();
                System.exit(0);

            default:

                System.out.println("Invalid Choice!");
            }
        }
    }
}