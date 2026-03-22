/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;

/**
 *
 * @author Admin
 */
public class Label extends JLabel{
    public Label(String text) {
        super(text);
        setFont(new Font("Arial", Font.ITALIC, 25));
        setForeground(Color.WHITE);
    }
}
