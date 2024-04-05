package client.utils;

import jakarta.inject.Inject;

import java.io.*;
import java.util.Properties;

public class ConfigReader {

    private Properties prop;

    @Inject
    public ConfigReader(Properties prop) {
        this.prop = prop;
        loadConfig();
    }

    public void loadConfig() {
        try {
            InputStream stream = new FileInputStream("userconfig.properties");
            prop.load(stream);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public String getUsername() {
        return prop.getProperty("username");
    }

    public String getServerUrl() {
        return prop.getProperty("server.url");
    }

    public String getWebsocketUrl() {
        String wsUrl = "";
        wsUrl = prop.getProperty("server.url").replaceFirst("^https?://", "ws://");
        wsUrl += "/websocket";
        System.out.println(wsUrl);
        return wsUrl;
    }

    public String getLanguage() {
        return prop.getProperty("language").toLowerCase();
    }

    public void setUsername(String username) {
        prop.setProperty("username", username);
        saveConfig();
    }

    public void setLanguage(String language) {
        prop.setProperty("language", language);
        saveConfig();
    }

    public void saveConfig() {
        try {
            OutputStream outputStream = new FileOutputStream("userconfig.properties");
            StringBuilder sb = new StringBuilder();
            for (String property : prop.stringPropertyNames()) {
                sb.append(property).append("=").append(prop.getProperty(property)).append("\n");
            }
            outputStream.write(sb.toString().getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



}
