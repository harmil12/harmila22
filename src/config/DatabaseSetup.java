package config;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashSet;
import java.util.Set;
/**
 * Simple initializer para siguradong naa ang mga tables nga gigamit sa app.
 * Gitawag kini gikan sa loginform.
 */
public class DatabaseSetup {

    public static void initProductsAndOrders() {
        config con = new config();

        String createProductTable =
                "CREATE TABLE IF NOT EXISTS tbl_product (" +
                "  p_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "  p_name TEXT NOT NULL," +
                "  p_price REAL NOT NULL," +
                "  p_stock INTEGER NOT NULL DEFAULT 0," +
                "  p_status TEXT NOT NULL DEFAULT 'Available'," +
                "  p_category TEXT DEFAULT 'TV'," +
                "  p_image TEXT" +
                ");";

        con.executeSql(createProductTable);
        ensureColumnExists("tbl_product", "p_category", "TEXT DEFAULT 'TV'");
        ensureColumnExists("tbl_product", "p_image", "TEXT");
        String createOrdersTable =
                "CREATE TABLE IF NOT EXISTS tbl_orders (" +
                "  o_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "  u_id INTEGER NOT NULL," +
                "  p_id INTEGER NOT NULL," +
                "  quantity INTEGER NOT NULL DEFAULT 1," +
                "  created_at TEXT DEFAULT (datetime('now'))" +
                ");";

        con.executeSql(createOrdersTable);
        // Karaan nga DB nga dunay tbl_orders nga lahi ug column names — i-ALTER lang.
        ensureColumnExists("tbl_orders", "u_id", "INTEGER NOT NULL DEFAULT 0");
        ensureColumnExists("tbl_orders", "p_id", "INTEGER NOT NULL DEFAULT 0");
        ensureColumnExists("tbl_orders", "quantity", "INTEGER NOT NULL DEFAULT 1");
        ensureColumnExists("tbl_orders", "created_at", "TEXT DEFAULT (datetime('now'))");
        ensureColumnExists("tbl_orders", "customer_email", "TEXT");
        ensureColumnExists("tbl_orders", "customer_phone", "TEXT");
        ensureColumnExists("tbl_orders", "shipping_address", "TEXT");
        ensureColumnExists("tbl_orders", "order_ref", "TEXT");
        ensureColumnExists("tbl_orders", "unit_price", "REAL DEFAULT 0");
        ensureColumnExists("tbl_orders", "product_name", "TEXT");
        ensureColumnExists("tbl_orders", "line_total", "REAL DEFAULT 0");
        ensureColumnExists("tbl_orders", "total", "REAL DEFAULT 0");
        ensureColumnExists("tbl_orders", "subtotal", "REAL DEFAULT 0");
    }

    /**
     * I-apply ang tama nga schema sa tbl_orders gamit ang parehong Connection nga imong
     * gamiton sa INSERT — mas sigurado kaysa bag-ong connection gikan sa init.
     */
    public static void ensureOrdersSchema(Connection conn) throws SQLException {
        boolean tableExists;
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT 1 FROM sqlite_master WHERE type='table' AND name='tbl_orders'");
             ResultSet rs = ps.executeQuery()) {
            tableExists = rs.next();
        }

        try (Statement st = conn.createStatement()) {
            if (!tableExists) {
                st.executeUpdate(
                        "CREATE TABLE tbl_orders ("
                                + "o_id INTEGER PRIMARY KEY AUTOINCREMENT,"
                                + "u_id INTEGER DEFAULT 0,"
                                + "p_id INTEGER DEFAULT 0,"
                                + "quantity INTEGER DEFAULT 1,"
                                + "created_at TEXT DEFAULT (datetime('now')),"
                                + "customer_email TEXT,"
                                + "customer_phone TEXT,"
                                + "shipping_address TEXT,"
                                + "order_ref TEXT,"
                                + "unit_price REAL DEFAULT 0,"
                                + "product_name TEXT,"
                                + "line_total REAL DEFAULT 0,"
                                + "subtotal REAL DEFAULT 0,"
                                + "total REAL DEFAULT 0"
                                + ")");
                return;
            }
        }

        Set<String> cols = new HashSet<>();
        try (PreparedStatement ps = conn.prepareStatement("PRAGMA table_info(tbl_orders)");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String n = rs.getString("name");
                if (n != null) {
                    cols.add(n.toLowerCase());
                }
            }
        }

        try (Statement st = conn.createStatement()) {
            if (!cols.contains("u_id")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN u_id INTEGER DEFAULT 0");
            }
            if (!cols.contains("p_id")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN p_id INTEGER DEFAULT 0");
            }
            if (!cols.contains("quantity")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN quantity INTEGER DEFAULT 1");
            }
            if (!cols.contains("created_at")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN created_at TEXT");
            }
            if (!cols.contains("customer_email")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN customer_email TEXT");
            }
            if (!cols.contains("customer_phone")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN customer_phone TEXT");
            }
            if (!cols.contains("shipping_address")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN shipping_address TEXT");
            }
            if (!cols.contains("order_ref")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN order_ref TEXT");
            }
            if (!cols.contains("unit_price")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN unit_price REAL DEFAULT 0");
            }
            if (!cols.contains("product_name")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN product_name TEXT");
            }
            if (!cols.contains("line_total")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN line_total REAL DEFAULT 0");
            }
            if (!cols.contains("total")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN total REAL DEFAULT 0");
            }
            if (!cols.contains("subtotal")) {
                st.executeUpdate("ALTER TABLE tbl_orders ADD COLUMN subtotal REAL DEFAULT 0");
            }
        }
    }


    private static void ensureColumnExists(String table, String column, String ddl) {
        if (!hasColumn(table, column)) {
            new config().executeSql("ALTER TABLE " + table + " ADD COLUMN " + column + " " + ddl);
        }
    }

    /**
     * Kung wala pa ang tbl_order_items, buhat og standard nga line-items table.
     */
    public static void ensureOrderItemsTable(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS tbl_order_items ("
                            + "item_id INTEGER PRIMARY KEY AUTOINCREMENT,"
                            + "order_id INTEGER NOT NULL,"
                            + "product_id INTEGER NOT NULL,"
                            + "quantity INTEGER NOT NULL,"
                            + "unit_price REAL NOT NULL,"
                            + "line_total REAL NOT NULL,"
                            + "product_name TEXT"
                            + ")");
        }
    }

    private static boolean hasColumn(String table, String column) {
        try (Connection conn = config.connectDB();
             PreparedStatement pst = conn.prepareStatement("PRAGMA table_info(" + table + ")");
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                String name = rs.getString("name");
                if (name != null && name.equalsIgnoreCase(column)) {
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("PRAGMA Error: " + e.getMessage());
        }
        return false;
    }


}
