/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

/**
 *
 * @author Admin
 */
public abstract class Person {
    
    //these are the vvariables for the persons table
    String position;
    String title;
    String firstName;
    String middileName;
    String lastName;
    String suffix;
    
    
    //this is the default custructor
    public Person(){
      this.position = "";
      this.title = "";
      this.firstName = "";
      this.middileName = "";
      this.lastName = "";
      this.suffix = "";
    }
    
    //constructor for the person
    public Person(String position, String title, String firstName, String middileName, String lastName, String suffix){
        this.position = position;
        this.title = title;
        this.firstName = firstName;
        this.middileName = middileName;
        this.lastName = lastName;
        this.suffix = suffix;
    }
    

}
