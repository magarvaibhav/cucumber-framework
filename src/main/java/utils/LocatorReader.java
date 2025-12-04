package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class LocatorReader {

    // ThreadLocal to store properties per thread
    private static ThreadLocal<Properties> locatorsThreadLocal = ThreadLocal.withInitial(() -> {
        Properties props = new Properties();
        loadProperties(props);
        return props;
    });

    // Load all .properties files from folder into the given Properties object
    private static void loadProperties(Properties props) {
        String folderPath = "src/test/resources/locators/";
        File folder = new File(folderPath);

        if (!folder.exists() || !folder.isDirectory()) {
            throw new RuntimeException("Locator folder not found: " + folderPath);
        }

        File[] files = folder.listFiles((dir, name) -> name.endsWith(".properties"));
        if (files == null || files.length == 0) {
            System.out.println("No properties files found in folder: " + folderPath);
            return;
        }

        for (File file : files) {
            try (FileInputStream fis = new FileInputStream(file)) {
                props.load(fis);
                System.out.println("Loaded locator file: " + file.getName());
            } catch (IOException e) {
                System.err.println("Failed to load file: " + file.getName());
                e.printStackTrace();
            }
        }
    }

    // Get a locator value for current thread
    public static String getLocator(String key) {
        return locatorsThreadLocal.get().getProperty(key);
    }

    // Optional: clear ThreadLocal after thread/test is done
    public static void clear() {
        locatorsThreadLocal.remove();
    }
}
