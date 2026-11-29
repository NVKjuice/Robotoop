package gui;

import javax.swing.JOptionPane;
import java.awt.Component;

public class ConfirmExitDialog {

    public static boolean show(Component parent) {
        Object[] options = { I18n.get("button.yes"), I18n.get("button.no") };
        int result = JOptionPane.showOptionDialog(
                parent,
                I18n.get("dialog.exit.message"),
                I18n.get("dialog.exit.title"),
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        return isConfirmed(result == 0 ? JOptionPane.YES_OPTION
                : result == 1 ? JOptionPane.NO_OPTION : JOptionPane.CLOSED_OPTION);
    }

    public static boolean isConfirmed(int result) {
        return result == JOptionPane.YES_OPTION;
    }
}