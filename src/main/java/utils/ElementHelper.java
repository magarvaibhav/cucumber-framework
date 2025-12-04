package utils;
import org.openqa.selenium.By;

import base.BaseTest;

public class ElementHelper {

    private BaseTest base;

    public ElementHelper(BaseTest base) {
        this.base = base;
    }

    public By getElement(String key) {
    	
        String locator = LocatorReader.getLocator(key);  // e.g., "id~username"
        if (locator == null) throw new RuntimeException("Locator not found: " + key);

        String[] parts = locator.split("~", 2);
        if (parts.length < 2) throw new RuntimeException("Invalid locator format for: " + key);

        String type = parts[0].toLowerCase().trim();
        String value = parts[1].trim();

        switch (type) {
            case "id": return By.id(value);
            case "name": return By.name(value);
            case "xpath": return By.xpath(value);
            case "css": return By.cssSelector(value);
            case "class": return By.className(value);
            case "linktext": return By.linkText(value);
            case "partiallinktext": return By.partialLinkText(value);
            case "tag": return By.tagName(value);
            default: throw new RuntimeException("Unknown locator type: " + type);
        }
    }
}
