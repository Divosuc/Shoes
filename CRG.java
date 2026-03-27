import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CRG extends JFrame {
    private JTextField cName;
    private JTextField itemA;
    private JTextField qtyA;
    private JTextField priceA;
    private JButton button1;
    private JButton button2;
    private JButton button3;
    private JLabel subTotal;
    private JLabel total;
    private JPanel rod;

    private double subTotalAmount = 0.0;
    private String itemRows = "";

    public CRG() {
        setTitle("Grocery Receipt Generator");
        setSize(400, 400);
        setContentPane(rod);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String itemName = itemA.getText().trim();
                String qtyText = qtyA.getText().trim();
                String priceText = priceA.getText().trim();

                if (itemName.isEmpty() || qtyText.isEmpty() || priceText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill in all item fields.");
                    return;
                }

                try {
                    int quantity = Integer.parseInt(qtyText);
                    double price = Double.parseDouble(priceText);
                    double lineTotal = quantity * price;

                    itemRows += String.format("%-15s %5d %8.2f %10.2f%n",
                            itemName, quantity, price, lineTotal);

                    subTotalAmount += lineTotal;
                    subTotal.setText(String.format("%.2f", subTotalAmount));
                    total.setText(String.format("%.2f", subTotalAmount));

                    itemA.setText("");
                    qtyA.setText("");
                    priceA.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid quantity or price.");
                }
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (itemRows.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No items added yet.");
                    return;
                }

                String customerName = cName.getText().trim();

                String receipt =
                        "Grocery Receipt\n" +
                                "------------------------------------\n" +
                                "Customer Name: " + customerName + "\n" +
                                "====================================\n" +
                                String.format("%-15s %5s %8s %10s%n", "Item", "Qty", "Price", "Subtotal") +
                                "------------------------------------\n" +
                                itemRows +
                                "====================================\n" +
                                String.format("Total Amount: %.2f%n", subTotalAmount);

                JFrame receiptFrame = new JFrame("Receipt");
                receiptFrame.setSize(450, 400);
                receiptFrame.setLocationRelativeTo(null);

                JTextArea textArea = new JTextArea(receipt);
                textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
                textArea.setEditable(false);

                JButton closeButton = new JButton("Close");
                closeButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        receiptFrame.dispose();
                    }
                });

                receiptFrame.setLayout(new BorderLayout());
                receiptFrame.add(new JScrollPane(textArea), BorderLayout.CENTER);
                receiptFrame.add(closeButton, BorderLayout.SOUTH);
                receiptFrame.setVisible(true);
            }
        });

        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cName.setText("");
                itemA.setText("");
                qtyA.setText("");
                priceA.setText("");
                subTotal.setText("0.00");
                total.setText("0.00");
                subTotalAmount = 0.0;
                itemRows = "";
            }
        });
    }

    // Main method inside CRG
    public static void main(String[] args) {
        new CRG();
    }
}