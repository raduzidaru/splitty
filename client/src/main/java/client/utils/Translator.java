package client.utils;

import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Adapted from
 * <a href="https://stackoverflow.com/questions/32464974/javafx-change-application-language-on-the-run">
 *     this StackOverflow post
 * </a> :)
 */
public class Translator {
    private ObjectProperty<ResourceBundle> resources = new SimpleObjectProperty<>();
    public ObjectProperty<ResourceBundle> resourcesProperty() {
        return resources ;
    }

    public final ResourceBundle getResources() {
        return resourcesProperty().get();
    }

    public final void setResources(ResourceBundle resources) {
        resourcesProperty().set(resources);
    }

    public final void setLocale(Locale locale) {
        setResources(ResourceBundle.getBundle("messages", locale));
    }

    public final void setLanguage(Language language) {
        setLocale(language.getLocale());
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
}
