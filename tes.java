import javax.swing.*;
import java.awt.*;

public class tes {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Collect");
        frame.setLayout(new BorderLayout());
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 80));
        JTextField input = new JTextField(20);
        JButton tombol = new JButton("Login");
        JLabel hasil = new JLabel("");

        frame.add(panel, BorderLayout.CENTER);
        frame.setSize(600, 250);

        tombol.addActionListener(e -> 
            hasil.setText("Halo " + input.getText()));
            
        panel.add(input);
        panel.add(tombol);
        panel.add(hasil);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}