/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package Componentes_principales;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Componentes_principales extends JFrame {

    public Componentes_principales() {
        setTitle("Hola mundo :)");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,2,10,10)); 

        JLabel nameLabel = new JLabel("Nombre:");
        JLabel ageLabel = new JLabel("Edad:");

        JTextField nameField = new JTextField(20);
        JTextArea ageArea = new JTextArea(5, 20);
        ageArea.setBackground(new java.awt.Color(129, 153, 222));
        ageArea.setLineWrap(true);
        ageArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(ageArea); 

        JButton button = new JButton("Enviar");
        
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(ageLabel);
        panel.add(scrollPane);
        
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(button, BorderLayout.SOUTH);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nameText = nameField.getText();
                ageArea.append("Nombre: " + nameText + "\n");
                nameField.setText(""); 
            }
        });
        
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Componentes_principales();
        });
    }
}