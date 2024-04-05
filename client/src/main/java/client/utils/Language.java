package client.utils;

import java.util.Locale;

public enum Language {
    EN,
    NL;

    public String getTranslationKey() {
        return switch (this) {
            case EN -> "common.language.en";
            case NL -> "common.language.nl";
        };
    }

    public Locale getLocale() {
        return switch (this) {
            case EN -> Locale.ENGLISH;
            case NL -> new Locale("nl", "NL");
        };
    }
}
