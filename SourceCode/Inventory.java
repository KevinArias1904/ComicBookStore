/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

/**
 *
 * @author Admin
 */
public class Inventory {
    
    
    
    String itemName;
    int category;
    double retailPrice;
    int quantity;
    int restock;
    int discontinued;
     
    
    public Inventory(String itemName, int category, double retailPrice, int quantity, int restock, int discontinued){
    
    this.itemName = itemName;
    this.category = category;
    this.retailPrice = retailPrice;
    this.quantity = quantity;
    this.restock = restock;
    this.discontinued = discontinued;
   
    
    }
    
    
    
    
    
    
    
    
}
