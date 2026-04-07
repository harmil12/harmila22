package hernan;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class CheckoutDialog extends JDialog {
    private final int userId;
    private final int productId;
    private final String productName;
    private final double price;
    private final int stock;
    private final String imagePath;

    private final JSpinner qtySpinner;
    private final JLabel totalLabel;

    public CheckoutDialog(Frame owner, int userId, int productId, String productName, double price, int stock, Icon photo) {
        this(owner, userId, productId, productName, price, stock, photo, null, 1);
    }

    public CheckoutDialog(Frame owner, int userId, int productId, String productName, double price, int stock, Icon photo, String imagePath, int initialQty) {
        super(owner, "Checkout", true);
        this.userId = userId;
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stock = stock;
        this.imagePath = imagePath;

        setSize(400, 280);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));

        JPanel top = new JPanel(new BorderLayout(10, 10));
        Icon showIcon = buildLargeIcon(photo);
        if (showIcon != null) {
            JLabel img = new JLabel(showIcon);
            img.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
            top.add(img, BorderLayout.WEST);
        }
        JPanel info = new JPanel(new GridLayout(0, 1));
        info.add(new JLabel("Product: " + productName));
        info.add(new JLabel("Price: " + formatMoney(price)));
        info.add(new JLabel("Available: " + stock));
        top.add(info, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new FlowLayout(FlowLayout.LEFT));
        center.add(new JLabel("Quantity:"));
        int max = Math.max(1, stock);
        int init = Math.min(Math.max(1, initialQty), max);
        qtySpinner = new JSpinner(new SpinnerNumberModel(init, 1, max, 1));
        qtySpinner.addChangeListener(e -> updateTotal());
        center.add(qtySpinner);

        center.add(new JLabel("Total:"));
        totalLabel = new JLabel(formatMoney(price * init));
        center.add(totalLabel);
        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addBtn = new JButton("Add to Cart");
        addBtn.addActionListener(e -> onAdd());
        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        bottom.add(addBtn);
        bottom.add(closeBtn);
        add(bottom, BorderLayout.SOUTH);
    }

    private Icon buildLargeIcon(Icon base) {
        try {
            if (imagePath != null && !imagePath.isEmpty()) {
                ImageIcon raw = new ImageIcon(imagePath);
                Image img = raw.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
            if (base instanceof ImageIcon) {
                Image img = ((ImageIcon) base).getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) {}
        return base;
    }

    private void updateTotal() {
        int q = (Integer) qtySpinner.getValue();
        totalLabel.setText(formatMoney(price * q));
    }

    private void onAdd() {
        int q = (Integer) qtySpinner.getValue();
        String line = productName + " x " + q + " = " + formatMoney(price * q);
        CartManager.addItem(line);
        CartManager.addItemDetailed(productId, productName, q, price, imagePath, stock);
        JOptionPane.showMessageDialog(this, "Added to cart:\n" + line);
        dispose();
    }

    private String formatMoney(double v) {
        return new DecimalFormat("#,##0.00").format(v);
    }
}
