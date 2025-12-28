import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

public class CalculatorGUI extends JFrame implements ActionListener {
    private JLabel historyLabel;
    private JLabel displayLabel;
    private double num1 = 0, num2 = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    // Renkler (Mavi - Beyaz Tonları)
    Color primaryBlue = new Color(33, 150, 243);
    Color darkBlue = new Color(25, 118, 210);
    Color lightBlue = new Color(232, 244, 255);
    Color white = Color.WHITE;

    public CalculatorGUI() {
        setTitle("Modern Blue Calculator");
        setSize(350, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(white);

        // --- EKRAN PANELİ ---
        JPanel displayPanel = new JPanel();
        displayPanel.setLayout(new GridLayout(2, 1));
        displayPanel.setBackground(lightBlue);
        displayPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        historyLabel = new JLabel("");
        historyLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        historyLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        historyLabel.setForeground(Color.GRAY);

        displayLabel = new JLabel("0");
        displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        displayLabel.setFont(new Font("SansSerif", Font.BOLD, 38));
        displayLabel.setForeground(primaryBlue);

        displayPanel.add(historyLabel);
        displayPanel.add(displayLabel);
        add(displayPanel, BorderLayout.NORTH);

        // --- BUTON PANELİ ---
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(white);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Buton Dizilimi (Görseline Göre)
        String[] buttons = {
                "C", "±", "%", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ",", "Sil", "="
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("SansSerif", Font.BOLD, 18));
            btn.setFocusable(false);
            btn.addActionListener(this);

            // Modern Stil Uygulama
            styleButton(btn, text);
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    private void styleButton(JButton btn, String text) {
        btn.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1));
        if (text.matches("[0-9]") || text.equals(",")) {
            btn.setBackground(white);
            btn.setForeground(Color.DARK_GRAY);
        } else if (text.equals("=")) {
            btn.setBackground(primaryBlue);
            btn.setForeground(white);
        } else if (text.equals("Sil")) {
            btn.setBackground(white);
            btn.setForeground(primaryBlue);
            btn.setText("⌫ Sil"); // Görseldeki gibi simge ekledik
        } else {
            btn.setBackground(lightBlue);
            btn.setForeground(darkBlue);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.contains("Sil")) command = "Sil"; // "⌫ Sil" metnini yakalamak için

        switch (command) {
            case "0": case "1": case "2": case "3": case "4":
            case "5": case "6": case "7": case "8": case "9":
                if (startNewNumber) {
                    displayLabel.setText(command);
                    startNewNumber = false;
                } else {
                    displayLabel.setText(displayLabel.getText() + command);
                }
                break;

            case ",":
                if (!displayLabel.getText().contains(",")) {
                    displayLabel.setText(displayLabel.getText() + ",");
                    startNewNumber = false;
                }
                break;

            case "Sil": // TEK TEK SİLME MANTIĞI
                String currentText = displayLabel.getText();
                if (currentText.length() > 1) {
                    displayLabel.setText(currentText.substring(0, currentText.length() - 1));
                } else {
                    displayLabel.setText("0");
                    startNewNumber = true;
                }
                break;

            case "±":
                double val = Double.parseDouble(displayLabel.getText().replace(",", "."));
                displayLabel.setText(formatResult(val * -1));
                break;

            case "C":
                displayLabel.setText("0");
                historyLabel.setText("");
                num1 = 0;
                operator = "";
                startNewNumber = true;
                break;

            case "=":
                if (!operator.isEmpty()) {
                    num2 = Double.parseDouble(displayLabel.getText().replace(",", "."));
                    double res = calculate(num1, num2, operator);
                    historyLabel.setText(formatResult(num1) + " " + operator + " " + formatResult(num2) + " =");
                    displayLabel.setText(formatResult(res));
                    startNewNumber = true;
                    operator = "";
                }
                break;

            default: // Operatörler (+, -, *, /)
                operator = command;
                num1 = Double.parseDouble(displayLabel.getText().replace(",", "."));
                historyLabel.setText(formatResult(num1) + " " + operator);
                startNewNumber = true;
                break;
        }
    }

    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b != 0 ? a / b : 0;
            case "%": return a * (b / 100);
            default: return 0;
        }
    }

    private String formatResult(double val) {
        DecimalFormat df = new DecimalFormat("###.#######");
        return df.format(val).replace(".", ",");
    }
}