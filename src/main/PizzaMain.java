package main;

import Model.Pizza;

import java.util.Scanner;

public class PizzaMain {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Pizza pizza = new Pizza("Veg Pizza", 150);
        while(true) {
            System.out.println("-----------MENU----------");
            System.out.println("TO View Menu : 1");
            System.out.println("TO EXIT      : 0");
            System.out.println("Enter your Choice : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Pizza Name  : " +pizza.getPizzaName());
                    System.out.println("Price       : ₹" +pizza.getPrice());
                    System.out.println("Enter quantity : ");
                    int qty=sc.nextInt();
                    double bill= pizza.calculateBill(qty);
                    System.out.println("Total Bill  : ₹" +bill);
                    break;

                case 0:
                    System.out.println("-------------------------------------------------Thank You----------------------------------------");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Please Enter a Valid choice");
            }
        }
    }
}
