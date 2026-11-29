package gui;

import java.util.List;
import java.util.Locale;
import java.util.Properties;

import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class RobotsProgram {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            List<String> profiles = ProfileManager.getProfiles();
            Properties selectedProfile = null;
            String profileName = null;
            boolean restore = false;
            
            Locale systemLocale = Locale.getDefault();
            if (!profiles.isEmpty()) {
                JComboBox<String> profileSelector =
                        new JComboBox<>(profiles.toArray(new String[0]));
                Object[] options = {
                        I18n.get(systemLocale, "button.ok"),
                        I18n.get(systemLocale, "button.cancel")
                };
                int selection = JOptionPane.showOptionDialog(
                        null, profileSelector,
                        I18n.get(systemLocale, "profile.select.title"),
                        JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                        null, options, options[0]);

                if (selection == 0) {
                    profileName = (String) profileSelector.getSelectedItem();
                    if (profileName != null) {
                        selectedProfile = ProfileManager.load(profileName);
                        String savedLanguage = selectedProfile == null
                                ? null : selectedProfile.getProperty("locale");
                        Locale profileLocale = savedLanguage == null
                                ? systemLocale : new Locale(savedLanguage);
                        Object[] restoreOptions = {
                                I18n.get(profileLocale, "button.yes"),
                                I18n.get(profileLocale, "button.no")
                        };
                        int answer = JOptionPane.showOptionDialog(
                                null,
                                I18n.get(profileLocale, "profile.restore.message"),
                                I18n.get(profileLocale, "profile.restore.title"),
                                JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE,
                                null, restoreOptions, restoreOptions[0]);
                        restore = answer == 0;
                    }
                }
            }

            MainApplicationFrame frame =
                    new MainApplicationFrame(selectedProfile, profileName, restore);
            frame.setVisible(true);
        });
    }
}