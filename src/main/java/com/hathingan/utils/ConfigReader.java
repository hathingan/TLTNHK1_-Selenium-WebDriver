package com.hathingan.utils;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    //đọc file
    public static void loadConfig(){
        properties = new Properties();

        try(InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")){
            if(input == null){
                throw new RuntimeException("Không tìm thấy file config");

            }
            properties.load(input);

        }catch(Exception e){
            throw new RuntimeException("không thể đọc được file config", e);

        }
    }

    public static String get(String key){
        return properties.getProperty(key);
    }

}
