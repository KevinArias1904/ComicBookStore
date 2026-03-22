/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

import java.time.LocalDate;

/**
 *
 * @author Admin
 */
public class SalesTotal {
    
    String itemName;
    double itemPrice;
    int restock;
    int discontinued;
     
    int amount;
    double total;
    
    
    public SalesTotal(String itemName, double itemPrice, int restock, int discontinued,
    int amount, double total){
    
    this.itemName = itemName;
    this.itemPrice = itemPrice;
    this.restock = restock;
    this.discontinued = discontinued;
   
    this.amount = amount;
    this.total = total; 
    }
    
    
    
    
    
    
    
    
    
    
}
