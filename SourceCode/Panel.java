/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

import java.awt.Color;
import javax.swing.JPanel;

/**
 *
 * @author Admin
 */
public class Panel extends JPanel{
    Panel(){
    
        //Customize the componets
        String color = "#262626";
        Color backGround = Color.decode(color);
        setBackground(backGround);
        setLayout(null);
        
    }
         
}
