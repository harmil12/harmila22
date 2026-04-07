package hernan;

import config.config;
import java.awt.BorderLayout;
import java.awt.Image;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Simple Products window nga nag-load sa products gikan sa tbl_product.
 * Gigamit sa HOME/TV/REFRIGERATOR/AIR CONDITIONER navigation.
 */
public class Products extends JFrame {

    private final int userId;
    private final String category;
    private final JTable table;

    public Products(int userId, String category) {
        this.userId = userId;
        this.category = category;

        setTitle("Products - " + category);
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Photo", "Name", "Price", "Stock", "Status"}
        ) {
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 1 ? javax.swing.Icon.class : Object.class;
            }
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(60);

        JLabel header = new JLabel("Category: " + category, JLabel.CENTER);

        JPanel top = new JPanel(new BorderLayout());
        top.add(header, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadProducts();
    }

    private void loadProducts() {
        config con = new config();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        try {
            String sql = "SELECT * FROM tbl_product";
            if (!"All".equalsIgnoreCase(category)) {
                sql += " WHERE p_category = '" + category.replace("'", "''") + "'";
            }
            ResultSet rs = con.getData(sql);
            while (rs.next()) {
                String path = null;
                try { path = rs.getString("p_image"); } catch (SQLException ex) {}
                ImageIcon icon = null;
                if (path != null && !path.isEmpty()) {
                    ImageIcon raw = new ImageIcon(path);
                    Image img = raw.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                    icon = new ImageIcon(img);
                }
                model.addRow(new Object[]{
                        rs.getInt("p_id"),
                        icon,
                        rs.getString("p_name"),
                        rs.getDouble("p_price"),
                        rs.getInt("p_stock"),
                        rs.getString("p_status")
                });
            }
        } catch (SQLException e) {
            System.out.println("Error loading products: " + e.getMessage());
        }
    }
}

