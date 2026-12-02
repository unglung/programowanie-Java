import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class app {
    private JPanel main;
    private JButton confirmButton;
    private JPanel left;
    private JPanel right;
    private JButton checkPriceBtn;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JRadioButton postcard;
    private JRadioButton letter;
    private JRadioButton parcel;
    private JLabel price;

    static JFrame frame = new JFrame("app");

    app() {
        checkPriceBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (postcard.isSelected()) {
                    price.setText("Cena: 1zł");
                } else if (letter.isSelected()) {
                    price.setText("Cena: 1,5zł");
                } else if (parcel.isSelected()) {
                    price.setText("Cena: 10zł");
                }
            }
        });

        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String postCode = textField2.getText();

                int l = postCode.length();

                if (l != 5) {
                    JOptionPane.showMessageDialog(frame, "Nieprawidłowa liczba znaków");
                } else if (!postCode.matches("[0-9]+")) {
                    JOptionPane.showMessageDialog(frame, "Nieprawidłowe znaki");
                } else {
                    JOptionPane.showMessageDialog(frame, "Dane przesyłki zostały wprowadzone");
                }
            }
        });

    }

    public static void main(String[] args) {

        frame.setContentPane(new app().main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setPreferredSize(new Dimension(500, 300));
        frame.pack();
        frame.setVisible(true);

    }
}
