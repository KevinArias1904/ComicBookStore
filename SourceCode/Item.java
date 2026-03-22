/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

import java.awt.Image;
import javax.swing.JButton;
import javax.swing.JSpinner;

/**
 *
 * @author Admin
 */
public class Item {

    String categoryName;
    String categoryDescription;
    String itemName;
    String itemDescription;
    int categoryID;
    double retailPrice;
    double cost;
    int quantity;
    int restockThreshold;
    byte[] image;
    int available;

    public Item(String categoryName, String categoryDescription, String itemName, String itemDescription, int categoryID, double retailPrice,
             double cost, int quantity, int restockThreshold, byte[] image, int available) {

        this.categoryName = categoryName;
        this.categoryDescription = categoryDescription;
        this.itemName = itemName;
        this.itemDescription = itemDescription;
        this.categoryID = categoryID;
        this.retailPrice = retailPrice;
        this.cost = cost;
        this.quantity = quantity;
        this.restockThreshold = restockThreshold;
        this.image = image;
        this.available = available;
    }

    public String toString() {
        return String.format("\n Category: " + categoryName + "\n CategoryDescription: " + categoryDescription + "\n ItemName: " + itemName + "\n ItemDescription: " + itemDescription
                + "\n RetailePrice: " + retailPrice + "\n Quantity: " + quantity + "\n Available: " + available);
    }

}
