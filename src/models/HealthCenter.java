package models;

import interfaces.Notifiable;
import javax.swing.*;

public class HealthCenter extends ServiceUnit
        implements Notifiable {

    private static final long serialVersionUID = 1L;

    public HealthCenter(String id,
                        String name,
                        String loc) {

        super(id, name, loc, 12, 5);
    }

    @Override
    public void sendNotification(String message) {

        JOptionPane.showMessageDialog(
                null,
                "HEALTH ALERT\n\n" + message,
                "Health Center",
                JOptionPane.ERROR_MESSAGE
        );
    }

    @Override
    public String toString() {

        return name
                + " | Staff: "
                + staffCount
                + " | 12hrs";
    }
}