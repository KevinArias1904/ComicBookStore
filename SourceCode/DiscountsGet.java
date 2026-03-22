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
public class DiscountsGet {
    
     int discountid;
    String code;
    String codeDes;
    int level;
    int inventoryID;
//    String name;
    int discountType;
    double discountPercent;
    double discountDollar;
    LocalDate start;
    LocalDate end;
    int disabled;
    

    public DiscountsGet(int discountid, String code, String codeDes, int level, int inventoryID, int discountType, double discountPercent, double discountDollar, LocalDate start, LocalDate end, int disabled) {
        this.discountid = discountid;
        this.code = code;
        this.codeDes = codeDes;
        this.level = level;
//        this.name = name;
        this.inventoryID = inventoryID;
        this.discountType = discountType;
        this.discountPercent = discountPercent;
        this.discountDollar = discountDollar;
        this.start = start;
        this.end = end;
        this.disabled = disabled;
    }

    public String toString() {
        return String.format("DiscountID: " + discountid + "\nCode: " + code + "\nCode Description: " + codeDes + "\nLevel: " + level + "\nInventoryID: " + inventoryID + "\nDiscountType: " + discountType + "\nDiscount: " + discountPercent + "\nDiscountDollar: " + discountDollar + "\nStartDate: " + start + "\nEndDate: " + end + "\nDisabled: " + disabled);
    }
    
}
