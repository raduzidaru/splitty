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

    private ObjectProperty<ResourceBundle> resources = new SimpleObjectProperty<>();
    public ObjectProperty<ResourceBundle> resourcesProperty() {
        return resources ;
    }
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public final ResourceBundle getResources() {
        return resourcesProperty().get();
    }

    private final void setResources(ResourceBundle resources) {
        resourcesProperty().set(resources);
    }

    private final void setLocale(Locale locale) {
        setResources(ResourceBundle.getBundle("messages", locale));
    }

    public Language getLanguage() {
        return language;
    }

    public final void setLanguage(Language language) {
        Language oldLanguage = this.language;
        setLocale(language.getLocale());
        this.language = language;
        this.pcs.firePropertyChange("language", oldLanguage, language);
    }

    public StringBinding getBinding(String key) {
        return new StringBinding() {
            { bind(resourcesProperty()); }
            @Override
            public String computeValue() {
                return getResources().getString(key);
            }
        };
    }

    public void addLanguageChangeListener(PropertyChangeListener listener) {
        this.pcs.addPropertyChangeListener(listener);
    }

    public void removeLanguageChangeListener(PropertyChangeListener listener) {
        this.pcs.removePropertyChangeListener(listener);
    }
}
