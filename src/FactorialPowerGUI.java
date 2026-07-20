
import javax.swing.*;
        import java.awt.*;
        import java.math.BigInteger;

public class FactorialPowerGUI extends JFrame {

    JTextField inputField;
    JTextArea resultArea;
    JButton calculateButton;

    public FactorialPowerGUI() {

        setTitle("Factorial & Power Comparison");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        JLabel label = new JLabel("Enter Value of n:");

        inputField = new JTextField(10);

        calculateButton = new JButton("Calculate");

        resultArea = new JTextArea(15, 40);
        resultArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(label);
        add(inputField);
        add(calculateButton);
        add(scrollPane);

        calculateButton.addActionListener(e -> calculate());

        setVisible(true);
    }

    private void calculate() {

        try {

            int n = Integer.parseInt(inputField.getText());

            if (n < 0) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a positive integer.");
                return;
            }

            BigInteger factorial = factorial(n);
            BigInteger power2 = BigInteger.valueOf(2).pow(n);
            BigInteger power3 = BigInteger.valueOf(3).pow(n);
            BigInteger powerN = BigInteger.valueOf(n).pow(n);

            BigInteger max = factorial;
            String largest = n + "!";

            if (power2.compareTo(max) > 0) {
                max = power2;
                largest = "2^" + n;
            }

            if (power3.compareTo(max) > 0) {
                max = power3;
                largest = "3^" + n;
            }

            if (powerN.compareTo(max) > 0) {
                max = powerN;
                largest = n + "^" + n;
            }

            resultArea.setText("");

            resultArea.append("========== RESULT ==========\n\n");
            resultArea.append("Factorial (" + n + "!) = " + factorial + "\n\n");
            resultArea.append("2^" + n + " = " + power2 + "\n\n");
            resultArea.append("3^" + n + " = " + power3 + "\n\n");
            resultArea.append(n + "^" + n + " = " + powerN + "\n\n");
            resultArea.append("---------------------------------\n");
            resultArea.append("Largest Value : " + largest + "\n");
            resultArea.append("Value : " + max);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Invalid Input!");
        }
    }

    private BigInteger factorial(int n) {

        BigInteger fact = BigInteger.ONE;

        for (int i = 1; i <= n; i++) {
            fact = fact.multiply(BigInteger.valueOf(i));
        }

        return fact;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FactorialPowerGUI::new);
    }
}