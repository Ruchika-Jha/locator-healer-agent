package com.locatorhealer;

import org.openqa.selenium.*;
import java.util.*;
import com.locatorhealer.utils.StringSimilarity;

public class LocatorHealerAgent {

    public static By healLocator(WebDriver driver, By failedLocator) {
        String dom = driver.getPageSource();
        System.out.println("🔧 Healing locator: " + failedLocator);

        List<WebElement> elements = driver.findElements(By.xpath("//*"));
        String targetHint = extractHint(failedLocator.toString());

        for (WebElement el : elements) {
            String id = el.getAttribute("id");
            String name = el.getAttribute("name");
            String text = el.getText();
            if (StringSimilarity.isSimilar(id, targetHint) ||
                StringSimilarity.isSimilar(name, targetHint) ||
                StringSimilarity.isSimilar(text, targetHint)) {

                String newXpath = "//*[@id='" + id + "']";
                HealingStore.saveMapping(failedLocator.toString(), newXpath);
                return By.xpath(newXpath);
            }
        }
        return null;
    }

    private static String extractHint(String locatorText) {
        locatorText = locatorText.toLowerCase();
        if (locatorText.contains("id:")) return locatorText.split("id:")[1].trim();
        if (locatorText.contains("text")) return locatorText.split("text")[1].trim();
        return locatorText;
    }
}
