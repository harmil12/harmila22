package hernan;

import java.awt.BorderLayout;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Simple Cart window nga nagpakita sa items gikan sa CartManager.
 */
public class Cart extends JFrame {

    private final int userId;
    private final JTable table;

    public Cart(int userId) {
        this.userId = userId;
        setTitle("Your Cart");
        setSize(650, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"#", "Photo", "Product", "Qty", "Price", "Total"}
        ) {
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 1 ? javax.swing.Icon.class : Object.class;
            }
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(60);

        refreshTable();

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());

        JButton clearBtn = new JButton("Clear Cart");
        clearBtn.addActionListener(e -> {
            CartManager.clear();
            refreshTable();
        });

        JButton checkoutBtn = new JButton("Checkout Details");
        checkoutBtn.addActionListener(e -> openCheckoutForSelected());

        JPanel bottom = new JPanel();
        bottom.add(checkoutBtn);
        bottom.add(clearBtn);
        bottom.add(closeBtn);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        int idx = 1;
        for (CartItem ci : CartManager.getDetailedItems()) {
            ImageIcon icon = null;
            if (ci.imagePath != null && !ci.imagePath.isEmpty()) {
                ImageIcon raw = new ImageIcon(ci.imagePath);
                Image img = raw.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                icon = new ImageIcon(img);
            }
            model.addRow(new Object[]{
                    idx++,
                    icon,
                    ci.name,
                    ci.quantity,
                    ci.price,
                    ci.total()
            });
        }
        // Backward compatibility: show simple strings if no detailed items
        if (model.getRowCount() == 0) {
            DefaultTableModel simple = new DefaultTableModel(
                    new Object[][]{},
                    new String[]{"#", "Item"}
            );
            table.setModel(simple);
            int i = 1;
            for (String s : CartManager.getItems()) {
                simple.addRow(new Object[]{i++, s});
            }
        }
    }

    private void openCheckoutForSelected() {
        if (CartManager.getDetailedItems().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Your cart is empty. Please add items first.");
            return;
        }
        
        checkout checkoutPage = new checkout(userId);
        checkoutPage.setVisible(true);
        dispose();
    }
}

