package com.hathingan.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    private static boolean loaded = false;

    private ConfigReader() {
        // Khong cho phep tao object ConfigReader
    }

    /**
     * Doc config.properties mot lan.
     * File nam trong src/test/resources.
     */
    public static synchronized void loadConfig() {

        if (loaded) {
            return;
        }

        try (InputStream input =
                     ConfigReader.class.getClassLoader()
                             .getResourceAsStream("config.properties")) {

            // Cho phep dung bien moi truong khi chay CI
            // ma khong bat buoc phai co file config.properties.
            if (input != null) {
                try (InputStreamReader reader =
                             new InputStreamReader(
                                     input,
                                     StandardCharsets.UTF_8
                             )) {
                    PROPERTIES.load(reader);
                }
            }

            loaded = true;

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Khong the doc file config.properties",
                    e
            );
        }
    }

    /**
     * Lay gia tri cau hinh theo key.
     *
     * Uu tien:
     * 1. Java system property (-Dkey=value)
     * 2. Bien moi truong
     * 3. config.properties
     */
    public static String get(String key) {

        loadConfig();

        String value = System.getProperty(key);

        if (isBlank(value)) {
            value = System.getenv(toEnvironmentKey(key));
        }

        if (isBlank(value)) {
            value = PROPERTIES.getProperty(key);
        }

        if (isBlank(value)) {
            throw new IllegalStateException(
                    "Thieu cau hinh: " + key
                            + ". Hay bo sung vao config.properties "
                            + "hoac bien moi truong "
                            + toEnvironmentKey(key)
            );
        }

        return value.trim();
    }

    /**
     * Lay gia tri mac dinh neu key khong ton tai.
     */
    public static String getOrDefault(
            String key,
            String defaultValue
    ) {

        loadConfig();

        String value = System.getProperty(key);

        if (isBlank(value)) {
            value = System.getenv(toEnvironmentKey(key));
        }

        if (isBlank(value)) {
            value = PROPERTIES.getProperty(key);
        }

        return isBlank(value) ? defaultValue : value.trim();
    }

    /**
     * Lay cau hinh dang so nguyen.
     */
    public static int getInt(String key) {

        String value = get(key);

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalStateException(
                    "Gia tri cau hinh '" + key
                            + "' phai la so nguyen: " + value,
                    e
            );
        }
    }

    /**
     * Ghep URL goc voi duong dan trang.
     *
     * Vi du:
     * getUrl("cartPath")
     * -> http://localhost:8080/project/gio-hang
     */
    public static String getUrl(String pathKey) {

        String baseUrl = get("baseUrl");
        String path = get(pathKey);

        baseUrl = baseUrl.replaceAll("/+$", "");
        path = path.replaceAll("^/+", "");

        return baseUrl + "/" + path;
    }

    /**
     * Chuyen key thanh ten bien moi truong.
     *
     * test.username -> TEST_USERNAME
     * vnpay.card.number -> VNPAY_CARD_NUMBER
     * baseUrl -> BASE_URL
     */
    private static String toEnvironmentKey(String key) {

        return key
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .replaceAll("[^A-Za-z0-9]", "_")
                .toUpperCase(Locale.ROOT);
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}