/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

/**
 *
 * @author Admin
 */
public class UpdateItem {
    
    String name;
    String des;
    
    public UpdateItem(String name, String des){ 
       this.name = name;
       this.des = des; 
    }
     
    public String toString() {
        return String.format("Name: " + name + "\nDescription: " + des);
    }
    
}
