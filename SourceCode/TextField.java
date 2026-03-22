/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;

/**
 *
 * @author Admin
 */
public class TextField extends JTextField{
    public TextField() {

        setFont(new Font("Arial", Font.ITALIC, 16));
        String btn = "#969696";
        Color backbtn = Color.decode(btn);
        setBackground(backbtn);
        setForeground(Color.WHITE);
    }
}
