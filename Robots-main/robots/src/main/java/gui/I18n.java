package gui;

import java.util.Locale;
import java.util.ResourceBundle;

public final class I18n {
    private static final String BUNDLE_NAME = "I18n.Messages";
    private static Locale currentLocale = getSystemLocale();
    private static ResourceBundle bundle = loadBundle(currentLocale);

    private I18n() { }

    private static Locale getSystemLocale() {
        return normalize(Locale.getDefault());
    }

    private static Locale normalize(Locale locale) {
        if (locale != null && "ru".equals(locale.getLanguage())) {
            return new Locale("ru");
        }
        return Locale.ENGLISH;
    }

    private static ResourceBundle loadBundle(Locale locale) {
        return ResourceBundle.getBundle(
                BUNDLE_NAME, normalize(locale),
                ResourceBundle.Control.getNoFallbackControl(
                        ResourceBundle.Control.FORMAT_DEFAULT));
    }

    public static String get(String key) {
        return bundle.getString(key);
    }
    
    public static String get(Locale locale, String key) {
        return loadBundle(locale).getString(key);
    }

    public static Locale getLocale() {
        return currentLocale;
    }

    public static void setLocale(Locale locale) {
        if (locale == null) return;
        currentLocale = normalize(locale);
        bundle = loadBundle(currentLocale);
    }
}
