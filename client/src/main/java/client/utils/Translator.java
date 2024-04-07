package client.utils;

import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Adapted from
 * <a href="https://stackoverflow.com/questions/32464974/javafx-change-application-language-on-the-run">
 *     this StackOverflow post
 * </a> :)
 */
public class Translator {
    private Language language;
    private ConfigReader configReader;

    private ObjectProperty<ResourceBundle> resources = new SimpleObjectProperty<>();
    public ObjectProperty<ResourceBundle> resourcesProperty() {
        return resources ;
    }
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public final ResourceBundle getResources() {
        return resourcesProperty().get();
    }

    private void setResources(ResourceBundle resources) {
        resourcesProperty().set(resources);
    }

    private void setLocale(Locale locale) {
        setResources(ResourceBundle.getBundle("messages", locale));
    }

    public Language getLanguage() {
        return language;
    }

    public final void setLanguage(Language language, ConfigReader configReader) {
        Language oldLanguage = this.language;
        setLocale(language.getLocale());
        this.language = language;
        this.configReader = configReader;
        if (language.equals(Language.NL)) {
            configReader.setLanguage("Dutch");
        } else if (language.equals(Language.EN)){
            configReader.setLanguage("English");
        } else {
            configReader.setLanguage("Romanian");
        }
        this.pcs.firePropertyChange("language", oldLanguage, language);
    }

    /**
     * Generate a string binding that is updated every time the language
     * gets changed. Bind this to a string property to automatically translate
     * its value.
     * @param key The key to translate
     * @return A string binding
     */
    public StringBinding getBinding(String key) {
        return new StringBinding() {
            { bind(resourcesProperty()); }
            @Override
            public String computeValue() {
                return translate(key);
            }
        };
    }

    /**
     * Get the translation for a given key using the currently
     * active language.
     * @param key The key to translate
     * @return A string in the current language
     */
    public String translate(String key) {
        return getResources().getString(key);
    }

    /**
     * Have a class that implements the PropertyChangeListener interface listen for
     * updates to the language.
     * @param listener The class that wants to listen for language updates
     */
    public void addLanguageChangeListener(PropertyChangeListener listener) {
        this.pcs.addPropertyChangeListener(listener);
    }

    public void removeLanguageChangeListener(PropertyChangeListener listener) {
        this.pcs.removePropertyChangeListener(listener);
    }
}
