/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package admin_dashboard;

import config.config;
import config.SessionManager;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author Shazkee
 */
public class AdminProduct extends javax.swing.JFrame {

    private String imagePath = "";
    private JComboBox<String> categoryCombo;
    private JButton chooseImageBtn;
    private JLabel imagePathLabel;

    public AdminProduct() {
        if (!SessionManager.ensureAdmin(this)) {
            return;
        }

        initComponents();
        setupExtraFields();
        setupSearch();
        getData();
        
        productTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = productTable.getSelectedRow();
                if (row >= 0) {
                    pName.setText(productTable.getValueAt(row, 1).toString());
                    pPrice.setText(productTable.getValueAt(row, 2).toString());
                    pStock.setText(productTable.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void setupSearch() {
        if (jTextField1 != null) {
            jTextField1.getDocument().addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) { searchNow(); }
                public void removeUpdate(DocumentEvent e) { searchNow(); }
                public void changedUpdate(DocumentEvent e) { searchNow(); }
                private void searchNow() {
                    String q = jTextField1.getText().trim();
                    filterData(q);
                }
            });
        }
    }

    private void setupExtraFields() {
        JLabel catLabel = new JLabel("Category:");
        catLabel.setFont(new java.awt.Font("Arial", 0, 18));
        jPanel2.add(catLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 280, -1, -1));

        categoryCombo = new JComboBox<>(new String[]{"TV", "Air Conditioner", "Refrigerator"});
        jPanel2.add(categoryCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 280, 180, 30));

        JLabel imgLabel = new JLabel("Image:");
        imgLabel.setFont(new java.awt.Font("Arial", 0, 18));
        jPanel2.add(imgLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 320, -1, -1));

        chooseImageBtn = new JButton("Choose...");
        chooseImageBtn.addActionListener(e -> onChooseImage());
        jPanel2.add(chooseImageBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 320, 100, 30));

        imagePathLabel = new JLabel("");
        jPanel2.add(imagePathLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 320, 200, 30));
    }

    private void onChooseImage() {
        JFileChooser chooser = new JFileChooser();
        int r = chooser.showOpenDialog(this);
        if (r == JFileChooser.APPROVE_OPTION) {
            java.io.File f = chooser.getSelectedFile();
            imagePath = f.getAbsolutePath();
            imagePathLabel.setText(f.getName());
        }
    }

    private void getData() {
        config con = new config();
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) productTable.getModel();
        model.setRowCount(0);

        try {
            java.sql.ResultSet rs = con.getData("SELECT * FROM tbl_product");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("p_id"),
                    rs.getString("p_name"),
                    rs.getString("p_price"),
                    rs.getString("p_stock")
                });
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading products: " + ex.getMessage());
        }
    }

    private void filterData(String keyword) {
        config con = new config();
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) productTable.getModel();
        model.setRowCount(0);
        String k = (keyword == null) ? "" : keyword.replace("'", "''");
        String sql = "SELECT * FROM tbl_product";
        if (!k.isEmpty()) {
            sql += " WHERE p_name LIKE '%" + k + "%' OR CAST(p_price AS TEXT) LIKE '%" + k + "%' OR CAST(p_stock AS TEXT) LIKE '%" + k + "%' OR IFNULL(p_category,'') LIKE '%" + k + "%'";
        }
        try {
            java.sql.ResultSet rs = con.getData(sql);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("p_id"),
                    rs.getString("p_name"),
                    rs.getString("p_price"),
                    rs.getString("p_stock")
                });
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error searching products: " + ex.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        ADD = new java.awt.Button();
        jScrollPane1 = new javax.swing.JScrollPane();
        productTable = new javax.swing.JTable();
        pName = new javax.swing.JTextField();
        pPrice = new javax.swing.JTextField();
        pStock = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(0, 153, 153));
        jPanel2.setName("jPanel2"); // NOI18N
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(51, 255, 255));
        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setName("jLabel2"); // NOI18N
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, -1, -1));

        jLabel4.setName("jLabel4"); // NOI18N
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, -1, -1));

        jPanel6.setBackground(new java.awt.Color(255, 102, 102));
        jPanel6.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel6.setName("jPanel6"); // NOI18N
        jPanel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel6MouseClicked(evt);
            }
        });
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel5.setText("Logout");
        jLabel5.setName("jLabel5"); // NOI18N
        jPanel6.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));

        jPanel3.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 440, 100, 40));

        jLabel8.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel8.setText("MANAGE");
        jLabel8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel8.setName("jLabel8"); // NOI18N
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel8MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel8MouseExited(evt);
            }
        });
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, 190, 20));

        jLabel12.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel12.setText("ALL USERS");
        jLabel12.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel12.setName("jLabel12"); // NOI18N
        jLabel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel12MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel12MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel12MouseExited(evt);
            }
        });
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, 130, 20));

        jLabel1.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel1.setText("PRODUCT ADMIN");
        jLabel1.setName("jLabel1"); // NOI18N
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 500));

        jLabel3.setFont(new java.awt.Font("Arial", 0, 36)); // NOI18N
        jLabel3.setText("PRODUCT ADMIN");
        jLabel3.setName("jLabel3"); // NOI18N
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, -1, -1));

        jPanel4.setName("jPanel4"); // NOI18N
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel6.setText("Dashboard");
        jLabel6.setName("jLabel6"); // NOI18N
        jPanel4.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 70, 20));

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, 100, 40));

        jLabel9.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel9.setText("Search");
        jLabel9.setName("jLabel9"); // NOI18N
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 90, -1, -1));

        jLabel10.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel10.setText("Price:");
        jLabel10.setName("jLabel10"); // NOI18N
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 140, 50, -1));

        jLabel11.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel11.setText("Stock:");
        jLabel11.setName("jLabel11"); // NOI18N
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 190, 50, -1));

        ADD.setLabel("Save");
        ADD.setName("ADD"); // NOI18N
        ADD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADDActionPerformed(evt);
            }
        });
        jPanel2.add(ADD, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 240, 60, 30));

        jScrollPane1.setName("jScrollPane1"); // NOI18N

        productTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Name", "Price", "Stock"
            }
        ));
        productTable.setName("productTable"); // NOI18N
        jScrollPane1.setViewportView(productTable);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 120, 370, 170));

        pName.setName("pName"); // NOI18N
        jPanel2.add(pName, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 90, 180, 30));

        pPrice.setName("pPrice"); // NOI18N
        pPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pPriceActionPerformed(evt);
            }
        });
        jPanel2.add(pPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 140, 180, 30));

        pStock.setName("pStock"); // NOI18N
        pStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pStockActionPerformed(evt);
            }
        });
        jPanel2.add(pStock, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 190, 180, 30));

        jButton1.setText("ADD");
        jButton1.setName("jButton1"); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 300, -1, -1));

        jButton2.setText("UPDATE");
        jButton2.setName("jButton2"); // NOI18N
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 300, -1, -1));

        jButton3.setText("DELETE");
        jButton3.setName("jButton3"); // NOI18N
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 300, -1, -1));

        jButton4.setText("CLEAR");
        jButton4.setName("jButton4"); // NOI18N
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 300, -1, -1));

        jLabel13.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel13.setText(" Name: ");
        jLabel13.setName("jLabel13"); // NOI18N
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 90, -1, -1));

        jTextField1.setName("jTextField1"); // NOI18N
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 90, 150, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 850, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 22, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jPanel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel6MouseClicked
        // Logout admin session
        SessionManager.logoutAdmin();

        hernan.loginform log = new hernan.loginform();
        log.setLocationRelativeTo(null);
        log.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jPanel6MouseClicked

    private void ADDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADDActionPerformed
        if (pName.getText().trim().isEmpty() ||
            pPrice.getText().trim().isEmpty() ||
            pStock.getText().trim().isEmpty()) {

            javax.swing.JOptionPane.showMessageDialog(this, "Please fill up all fields!");
            return;
        }

        double price;
        long stock;

        try {
            price = Double.parseDouble(pPrice.getText().trim());
            if (price <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Price must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid Price! Please enter a number.");
            return;
        }

        try {
            stock = Long.parseLong(pStock.getText().trim());
            if (stock < 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Stock cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid Stock! Please enter a whole number.");
            return;
        }

        config con = new config();
        String sql = "INSERT INTO tbl_product (p_name, p_price, p_stock, p_status, p_category, p_image) VALUES (?, ?, ?, ?, ?, ?)";

        con.addRecord(sql,
            pName.getText().trim(),
            String.valueOf(price),
            String.valueOf(stock),
            "Available",
            categoryCombo != null ? categoryCombo.getSelectedItem().toString() : "TV",
            imagePath
        );

        getData();
        clearFields();

        javax.swing.JOptionPane.showMessageDialog(this, "Product saved successfully!");
    }//GEN-LAST:event_ADDActionPerformed

    private void clearFields() {
        pName.setText("");
        pPrice.setText("");
        pStock.setText("");
        productTable.clearSelection();
        imagePath = "";
        if (imagePathLabel != null) imagePathLabel.setText("");
        if (categoryCombo != null && categoryCombo.getItemCount() > 0) categoryCombo.setSelectedIndex(0);
    }

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
        admin_dashboard dash = new admin_dashboard();
        dash.setLocationRelativeTo(null);
        dash.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel8MouseClicked

    private void jLabel8MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseEntered
        jLabel5.setForeground(java.awt.Color.BLACK);
        jLabel5.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18)); // Himoon natong Bold
    }//GEN-LAST:event_jLabel8MouseEntered

    private void jLabel8MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseExited
        jLabel5.setForeground(new java.awt.Color(00, 00, 00));
        jLabel5.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18)); // Balik sa Plain
    }//GEN-LAST:event_jLabel8MouseExited

    private void jLabel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseClicked
        // Paghimo og instance sa allusers frame
        allusers usersFrame = new allusers();

        // I-pakita ang allusers window
        usersFrame.setVisible(true);

        // (Optional) I-center ang window kung wala pa nimo na-set sa allusers constructor
        usersFrame.setLocationRelativeTo(null);

        // I-close o i-hide kining admin_dashboard
        this.dispose();
    }//GEN-LAST:event_jLabel12MouseClicked

    private void jLabel12MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseEntered
        jLabel4.setForeground(java.awt.Color.BLACK);
        jLabel4.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18)); // Himoon natong Bold
    }//GEN-LAST:event_jLabel12MouseEntered

    private void jLabel12MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseExited
        jLabel4.setForeground(new java.awt.Color(00, 00, 00));
        jLabel4.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18)); // Balik sa Plain
    }//GEN-LAST:event_jLabel12MouseExited

    private void pStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pStockActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pStockActionPerformed

    private void pPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pPriceActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AdminProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminProduct().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private java.awt.Button ADD;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField pName;
    private javax.swing.JTextField pPrice;
    private javax.swing.JTextField pStock;
    private javax.swing.JTable productTable;
    // End of variables declaration//GEN-END:variables


    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        ADDActionPerformed(evt);
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        updateProduct();
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        deleteProduct();
    }

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
        clearFields();
    }

    private void updateProduct() {
        int row = productTable.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a product in the table.");
            return;
        }

        if (pName.getText().trim().isEmpty() ||
            pPrice.getText().trim().isEmpty() ||
            pStock.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please fill up all fields!");
            return;
        }

        double price;
        long stock;

        try {
            price = Double.parseDouble(pPrice.getText().trim());
            if (price <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Price must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid Price!");
            return;
        }

        try {
            stock = Long.parseLong(pStock.getText().trim());
            if (stock < 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Stock cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid Stock!");
            return;
        }

        String id = productTable.getValueAt(row, 0).toString();
        config con = new config();
        String sql = "UPDATE tbl_product SET p_name = ?, p_price = ?, p_stock = ? WHERE p_id = ?";
        con.updateRecord(sql, pName.getText().trim(), String.valueOf(price), String.valueOf(stock), id);

        getData();
        clearFields();
        javax.swing.JOptionPane.showMessageDialog(this, "Product updated successfully!");
    }
    private void deleteProduct() {
        int row = productTable.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a product in the table.");
            return;
        }

        String id = productTable.getValueAt(row, 0).toString();
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                "Delete selected product?", "Confirm Delete",
                javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }

        config con = new config();
        String sql = "DELETE FROM tbl_product WHERE p_id = ?";
        con.deleteRecord(sql, id);

        getData();
        clearFields();
        javax.swing.JOptionPane.showMessageDialog(this, "Product deleted successfully!");
}
}
