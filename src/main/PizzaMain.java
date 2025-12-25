package main;

import Model.Pizza;

import java.util.ArrayList;
import java.util.Scanner;

public class PizzaMain {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Pizza> pizzaList =new ArrayList<>();
        pizzaList.add(new Pizza("Veg Pizza",150));
        pizzaList.add(new Pizza("Cheese Pizza",180));
        pizzaList.add(new Pizza("Paneer Pizza",200));
        pizzaList.add(new Pizza("Chicken Pizza",300));
        while(true) {
            System.out.println("-----------MENU----------");
            System.out.println("TO View Menu : 1");
            System.out.println("TO EXIT      : 0");
            System.out.println("Enter your Choice : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    double totalbill=0;
                    while(true) {
                        for (int i = 0; i < pizzaList.size(); i++) {
                            System.out.println((i + 1) + ". " + pizzaList.get(i).getPizzaName()
                                    + " - ₹" + pizzaList.get(i).getPrice());
                        }
                        System.out.println("Select Pizza Number: ");
                        int pizzaChoice = sc.nextInt();
                        Pizza selectpizza = pizzaList.get(pizzaChoice - 1);
                        System.out.println("Enter quantity: ");
                        int qty = sc.nextInt();
                        sc.nextLine();
                        double bill = selectpizza.calculateBill(qty);
                        totalbill = totalbill + bill;
                        System.out.println("Add another pizza? (Yes/No): ");
                        String name = sc.nextLine();
                        if (name.equalsIgnoreCase("no")) {
                            break;
                        }
                    }
                    double gst =totalbill * 0.05;
                    double finalBill= totalbill+gst;
                    System.out.println("--------------------------------------------------------");
                        System.out.println("Pizza Bill: ₹" + totalbill);
                        System.out.println("gst (%): ₹" + gst);
                        System.out.println("Total Bill: ₹" + finalBill);
                    System.out.println("--------------------------------------------------------");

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
