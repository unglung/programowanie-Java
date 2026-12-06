import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class app {
    private JPanel main;
    private JTextField keyInput;
    private JTextArea valueInput;
    private JButton saveButton;
    private JButton cypherButton;
    private JPanel borderedPanel;
    private JLabel result;

    app() {
        borderedPanel.setBorder(
                BorderFactory.createLineBorder(new Color(250, 235, 215), 2, true)
        );

        cypherButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String keyText = keyInput.getText();
                String value = valueInput.getText().toLowerCase();

                if (!keyText.matches("-?\\d+")) {
                    keyText = "0";
                    keyInput.setText("0");
                }

                int key = Integer.parseInt(keyText);
                key %= 26;

                StringBuilder encryptedValue = new StringBuilder();

                for (int i = 0; i < value.length(); i++) {
                    char letter =  value.charAt(i);

                    if (letter == ' ') {
                        encryptedValue.append(" ");
                        continue;
                    }

                    letter += key;

                    if ( letter > 122) {
                        letter -= 26;
                    } else if (letter < 97) {
                        letter += 26;
                    }

                    encryptedValue.append(letter);
                }

                result.setText(encryptedValue.toString());
            }
        });

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JFileChooser chooser = new JFileChooser();

                if (chooser.showSaveDialog(saveButton) == JFileChooser.APPROVE_OPTION) {
                    File file = chooser.getSelectedFile();
                    if (!file.getName().endsWith(".txt")) {
                        file = new File(file.getAbsolutePath() + ".txt");
                    }

                    try (FileWriter writer = new FileWriter(file)) {
                        writer.write(result.getText());
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Szyfrowanie.");
        frame.setContentPane(new app().main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setPreferredSize(new Dimension(600, 300));
        frame.pack();
        frame.setVisible(true);
    }
}
