package models;

import interfaces.Notifiable;
import javax.swing.*;

public class SecurityService extends ServiceUnit
        implements Notifiable {

    private static final long serialVersionUID = 1L;

    public SecurityService(String id,
                           String name,
                           String loc) {

        super(id, name, loc, 24, 10);
    }

    @Override
    public void sendNotification(String message) {

        JOptionPane.showMessageDialog(
                null,
                "SECURITY ALERT\n\n" + message,
                "Security",
                JOptionPane.WARNING_MESSAGE
        );
    }

    @Override
    public String toString() {

        return name
                + " | Staff: "
                + staffCount
                + " | 24/7";
    }
}