package com.example.Bank.Account;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Controller controller = new Controller();

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("\n1- Deposit");
            System.out.println("2- Withdrawal");
            System.out.println("3- Check Balance");
            System.out.println("4- Transaction History");
            System.out.println("5- Search By Type");
            System.out.println("6- Toggle Freeze");
            System.out.println("7- Exit");
            System.out.println("Current frozen status: " + (controller.isFrozenForConsole() ? "نعم" : "لا"));

            int choice = input.nextInt();

            if (choice == 1) {
                System.out.print("ادخل المبلغ: ");
                double amount = input.nextDouble();
                System.out.println(controller.deposit(amount));

            } else if (choice == 2) {
                System.out.print("ادخل المبلغ: ");
                double amount = input.nextDouble();
                System.out.println(controller.withdrawal(amount));

            } else if (choice == 3) {
                System.out.println("الرصيد الحالي: " + controller.getBalance());

            } else if (choice == 4) {
                controller.showHistory();

            } 
            // else if (choice == 5) {
            //     System.out.print("ادخل النوع (DEPOSIT / WITHDRAWAL): ");
            //     String type = input.next();
            //     System.out.println(controller.searchByTypeAsString(type));

            // } 
            else if (choice == 6) {
                boolean nextFrozen = !controller.isFrozenForConsole();
                System.out.println(controller.setFrozenForConsole(nextFrozen));

            } else if (choice == 7) {
                break;

            } else {
                System.out.println("اختيار غير صحيح");
            }
        }

        input.close();
    }
}
