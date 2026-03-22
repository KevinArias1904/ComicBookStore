/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

/**
 *
 * @author Admin
 */
public class Employee extends Person {

    String address1;
    String address2;
    String address3;
    String city;
    String zipCode;
    String state;
    String email;
    String phonePrimary;
    String phoneSecondary;
    
    String userName;
    String password;
    int q1;
    int q2;
    int q3;
    String q1A;
    String q2A;
    String q3A;
   
 
    public Employee(String position, String title, String firstName, String middileName, String lastName,
            String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, String userName, String password,
            int q1, int q2, int q3, String qA1, String qA2, String qA3) {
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
        
        this.userName = userName;
        this.password = password;
        this.q1 = q1;
        this.q2 = q2;
        this.q3 = q3;
        this.q1A = qA1;
        this.q2A = qA2;
        this.q3A = qA3; 
          
    }
 
}
