package config;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * Simple session management para sa admin side.
 * Gigamit sa admin_dashboard package ug loginform.
 */
public class SessionManager {

    private static boolean adminLoggedIn = false;

    public static void loginAdmin() {
        adminLoggedIn = true;
    }

    public static void logoutAdmin() {
        adminLoggedIn = false;
    }

    public static boolean isAdminLoggedIn() {
        return adminLoggedIn;
    }

    /**
     * I-check kung naka-login ang admin. Kung dili, i-redirect ngadto sa login page.
     * @return true kung allowed magpadayon, false kung gi-redirect sa login.
     */
    public static boolean ensureAdmin(JFrame frame) {
        if (!adminLoggedIn) {
            JOptionPane.showMessageDialog(frame, "Login required. Please login as admin first.");
            frame.dispose();

            // Balik sa login form
            hernan.loginform log = new hernan.loginform();
            log.setLocationRelativeTo(null);
            log.setVisible(true);
            return false;
        }
        return true;
    }
}

