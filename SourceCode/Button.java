/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

/**
 *
 * @author Admin
 */
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;

public class Button extends JButton{
    public Button(String text) {
        super(text);
        setFont(new Font("Arial", Font.ITALIC, 20));
        String btn = "#595959";
        Color backbtn = Color.decode(btn);
        setBackground(backbtn);
        setForeground(Color.WHITE);
    }
}
