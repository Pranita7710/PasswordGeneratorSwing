import javax.swing.*;
import java.awt.event.*;
import java.util.Random;

public class PasswordGeneratorSwing extends JFrame implements ActionListener {

    JLabel lengthLabel, resultLabel;
    JTextField lengthField, resultField;
    JCheckBox upperCase, lowerCase, numbers, symbols;
    JButton generateButton;

    PasswordGeneratorSwing() {

        
        setTitle("Password Generator");
        setSize(400, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        lengthLabel = new JLabel("Password Length:");
        lengthLabel.setBounds(30, 30, 150, 25);
        add(lengthLabel);

        
        lengthField = new JTextField();
        lengthField.setBounds(180, 30, 150, 25);
        add(lengthField);

        
        upperCase = new JCheckBox("Include Uppercase");
        upperCase.setBounds(30, 70, 200, 25);
        add(upperCase);

        lowerCase = new JCheckBox("Include Lowercase");
        lowerCase.setBounds(30, 100, 200, 25);
        add(lowerCase);

        numbers = new JCheckBox("Include Numbers");
        numbers.setBounds(30, 130, 200, 25);
        add(numbers);

        
        symbols = new JCheckBox("Include Symbols");
        symbols.setBounds(30, 160, 200, 25);
        add(symbols);

        
        generateButton = new JButton("Generate Password");
        generateButton.setBounds(100, 200, 200, 30);
        add(generateButton);

        
        resultLabel = new JLabel("Generated Password:");
        resultLabel.setBounds(30, 240, 200, 25);
        add(resultLabel);

        resultField = new JTextField();
        resultField.setBounds(30, 270, 330, 30);
        resultField.setEditable(false);
        add(resultField);

        generateButton.addActionListener(this);
        setVisible(true);
    }

    
    public void actionPerformed(ActionEvent e) {

        String chars = "";
        int length;

        try {
            length = Integer.parseInt(lengthField.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number");
            return;
        }

        if (upperCase.isSelected())
            chars += "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        if (lowerCase.isSelected())
            chars += "abcdefghijklmnopqrstuvwxyz";
        if (numbers.isSelected())
            chars += "0123456789";
        if (symbols.isSelected())
            chars += "@#$%&*!?";

        if (chars.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select at least one option!");
            return;
        }

        Random random = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            password.append(chars.charAt(random.nextInt(chars.length())));
        }

        resultField.setText(password.toString());
    }

    public static void main(String[] args) {
        new PasswordGeneratorSwing();
    }
}
