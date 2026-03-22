/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

/**
 *
 * @author Admin
 */
public class ItemsChosen {

    String name;
    double price;
    int ammount;
    int available;
    double total;

    public ItemsChosen(String name, double price, int ammount, int available, double total) {

        this.name = name;
        this.price = price;
        this.ammount = ammount;
        this.available = available;
        this.total = total;
    }

    public String toString() {
        return String.format("itemName: " + name + "\nPrice: " + price + "\nAmmount: " + ammount + "\nAvailible: " + available + "\nTotal: " + total);
    }

}
