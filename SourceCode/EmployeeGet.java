/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

/**
 *
 * @author Admin
 */
public class EmployeeGet extends Person {
     
    String address1;
    String address2;
    String address3;
    String city;
    String zipCode;
    String state;
    String email;
    String phonePrimary;
    String phoneSecondary;
  
    byte[] image;
    int personDeleted;
    
    
    String userName; 
    int accountDisabled;
    int accountDeleted;

    public EmployeeGet(String position, String title, String firstName, String middileName, String lastName,
            String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted,
            String userName, int accountDisabled, int accountDeleted) {
        super(position, title, firstName, middileName, lastName, suffix);

        this.address1 = address1;
        this.address2 = address2;
        this.address3 = address3;
        this.city = city;
        this.zipCode = zipCode;
        this.state = state;
        this.email = email;
        this.phonePrimary = phonePrimary;
        this.phoneSecondary = phoneSecondary;
         
        this.image = image;
        this.personDeleted = personDeleted;
        
        this.userName = userName; 
        this.accountDisabled = accountDisabled;
        this.accountDeleted = accountDeleted;

    }
     
//    public String toString() {
//        return String.format("\nPosition: " + position + "\nTitle: " + title + "\nFirstName: " + firstName + "\nMiddileName: " + middileName
//                + "\nLastName: " + lastName + "\nSuffix: " + suffix + "\n Available: " + available);
//    }
     
}
