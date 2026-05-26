import ui.SmartCampus;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception ignored) {}

            
            JPanel loginPanel = new JPanel(new java.awt.GridLayout(3, 2, 8, 8));

            JTextField userField = new JTextField();

            JPasswordField passField = new JPasswordField();

            JComboBox<String> roleBox =
                new JComboBox<>(new String[]{
                    "Admin",
                    "Teacher",
                    "Student"
                });

            loginPanel.add(new JLabel("Username:"));
            loginPanel.add(userField);

            loginPanel.add(new JLabel("Password:"));
            loginPanel.add(passField);

            loginPanel.add(new JLabel("Role:"));
            loginPanel.add(roleBox);

            int result = JOptionPane.showConfirmDialog(
                null,
                loginPanel,
                "Campus System Login",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION)
                return;

            String user = userField.getText().trim();

            String pass = new String(passField.getPassword());

            String role = (String) roleBox.getSelectedItem();

            boolean ok = false;

            if (role.equals("Admin")
                    && user.equals("admin")
                    && pass.equals("admin123"))
                ok = true;

            if (role.equals("Teacher")
                    && user.equals("teacher")
                    && pass.equals("teacher123"))
                ok = true;

            if (role.equals("Student")
                    && user.equals("student")
                    && pass.equals("student123"))
                ok = true;

            if (!ok) {

                JOptionPane.showMessageDialog(
                    null,
                    "Invalid credentials!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            SmartCampus app = new SmartCampus();

            app.applyRole(role);

            app.setVisible(true);
        });
    }
}