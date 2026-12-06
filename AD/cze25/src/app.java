import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class app {


    private JPanel main;
    private JSlider rSlider;
    private JSlider gSlider;
    private JSlider bSlider;
    private JButton downloadButton;
    private JLabel redLabel;
    private JLabel greenLabel;
    private JLabel blueLabel;
    private JPanel bigWindow;
    private JPanel resultWindow;
    private JLabel result;

    private void handleColorChange() {
        int red = rSlider.getValue();
        int green = gSlider.getValue();
        int blue = bSlider.getValue();

        redLabel.setText(String.valueOf(red));
        greenLabel.setText(String.valueOf(green));
        blueLabel.setText(String.valueOf(blue));

        bigWindow.setBackground(new Color(red, green, blue));
    }

    app() {
        rSlider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                handleColorChange();
            }
        });
        gSlider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                handleColorChange();
            }
        });
        bSlider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                handleColorChange();
            }
        });

        downloadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = rSlider.getValue();
                int green = gSlider.getValue();
                int blue = bSlider.getValue();

                resultWindow.setBackground(new Color(red, green, blue));
                result.setText(red + ", " + green + ", " + blue);
            }
        });
    }



    public static void main(String[] args) {
        JFrame frame = new JFrame("Wzornik kolorów RGB.");
        frame.setContentPane(new app().main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setSize(new Dimension(800, 500));
    }

}
