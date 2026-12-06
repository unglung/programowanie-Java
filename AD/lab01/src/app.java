import javax.swing.*;
import java.awt.*;

public class app extends JFrame {
    private JPanel contentPane;
    private JButton flowButton;
    private JButton borderButton;
    private JButton gridButton;
    private JButton boxButton;
    private JButton cardButton;
    private JButton gridBagButton;

    public app() {
        setTitle("Layout Managers");
        setContentPane(contentPane);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
        setSize(450, 350);

        flowButton.addActionListener(e -> pokazFlow());
        borderButton.addActionListener(e -> pokazBorder());
        gridButton.addActionListener(e -> pokazGrid());
        boxButton.addActionListener(e -> pokazBox());
        cardButton.addActionListener(e -> pokazCard());
        gridBagButton.addActionListener(e -> pokazGridBag());
    }

    private void pokazFlow() {
        JFrame okno = new JFrame("FlowLayout");
        okno.setSize(500, 300);
        okno.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        okno.setLayout(new FlowLayout());
        okno.add(new JLabel("FlowLayout:"));
        for (int i = 1; i <= 5; i++) okno.add(new JButton("Przycisk " + i));
        okno.setLocationRelativeTo(this);
        okno.setVisible(true);
    }

    private void pokazBorder() {
        JFrame okno = new JFrame("BorderLayout");
        okno.setSize(500, 300);
        okno.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        okno.setLayout(new BorderLayout());
        okno.add(new JButton("NORTH"), BorderLayout.NORTH);
        okno.add(new JButton("SOUTH"), BorderLayout.SOUTH);
        okno.add(new JButton("WEST"), BorderLayout.WEST);
        okno.add(new JButton("EAST"), BorderLayout.EAST);
        okno.add(new JButton("CENTER"), BorderLayout.CENTER);
        okno.setLocationRelativeTo(this);
        okno.setVisible(true);
    }

    private void pokazGrid() {
        JFrame okno = new JFrame("GridLayout");
        okno.setSize(500, 300);
        okno.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        okno.setLayout(new GridLayout(3, 3, 5, 5));
        for (int i = 1; i <= 9; i++) okno.add(new JButton("Pole " + i));
        okno.setLocationRelativeTo(this);
        okno.setVisible(true);
    }

    private void pokazBox() {
        JFrame okno = new JFrame("BoxLayout");
        okno.setSize(500, 300);
        okno.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(Box.createVerticalGlue());
        for (String text : new String[]{"Pierwszy", "Drugi", "Trzeci"}) {
            JButton button = new JButton(text);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(button);
            if (!text.equals("Trzeci")) panel.add(Box.createRigidArea(new Dimension(0, 15)));
        }
        panel.add(Box.createVerticalGlue());
        okno.add(panel);
        okno.setLocationRelativeTo(this);
        okno.setVisible(true);
    }

    private void pokazCard() {
        JFrame okno = new JFrame("CardLayout");
        okno.setSize(500, 300);
        okno.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        CardLayout layout = new CardLayout();
        JPanel panel = new JPanel(layout);
        for (int i = 1; i <= 3; i++) panel.add(new JLabel("Karta " + i, SwingConstants.CENTER), String.valueOf(i));
        JButton next = new JButton("Dalej");
        JButton previous = new JButton("Wstecz");
        next.addActionListener(e -> layout.next(panel));
        previous.addActionListener(e -> layout.previous(panel));
        JPanel przyciski = new JPanel();
        przyciski.add(previous);
        przyciski.add(next);
        okno.setLayout(new BorderLayout());
        okno.add(panel, BorderLayout.CENTER);
        okno.add(przyciski, BorderLayout.SOUTH);
        okno.setLocationRelativeTo(this);
        okno.setVisible(true);
    }

    private void pokazGridBag() {
        JFrame okno = new JFrame("GridBagLayout");
        okno.setSize(500, 300);
        okno.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Login:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(new JTextField(15), gbc);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Hasło:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(new JPasswordField(15), gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.5;
        panel.add(new JButton("Zaloguj"), gbc);
        gbc.gridx = 1;
        panel.add(new JButton("Anuluj"), gbc);
        okno.add(panel);
        okno.setLocationRelativeTo(this);
        okno.setVisible(true);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("app");
        frame.setContentPane(new app().contentPane);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
