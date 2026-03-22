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
public class Discount {

    int level;
    String name;
    double discount;

    LocalDate start;
    LocalDate end;

    int discountid;
    String code;
    
    int discountType;
    double discountDollar;
    
    int discountDisabled;
    
    

    public Discount(int discountid, String code, int level, String name, double discount, LocalDate start, LocalDate end, int discountType, double discountDollar, int discountDisabled) {
        this.level = level;
        this.name = name;
        this.discount = discount;
        this.start = start;
        this.end = end;
        this.discountid = discountid;
        this.code = code;
        this.discountType = discountType;
        this.discountDollar = discountDollar;
        this.discountDisabled = discountDisabled;
    }

    public String toString() {
        return String.format("DiscountID: " + discountid + "\nCode: " + code + "\nLevel: " + level + "\nName: " + name + "\nDiscount: " + discount + "\nStartDate: " + start + "\nEndDate: " + end + 
                "\nDiscountDisabeld: " + discountDisabled);
    }

}
