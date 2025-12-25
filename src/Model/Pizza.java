package Model;
//Variable
public class Pizza{
    private String pizzaName;
    private double price;
//Constructor
    public Pizza(String pizzaName, double price){
        this.pizzaName=pizzaName;
        this.price=price;
    }
//Getter  Abstraction
public String getPizzaName(){

        return pizzaName;
}
public double getPrice(){

        return price;
}
public double calculateBill(int quantity){

        return quantity * price;
}
//Method
public void updatePrice(double newPrice){
        if(newPrice>0){
            this.price=newPrice;
        }
}
}
