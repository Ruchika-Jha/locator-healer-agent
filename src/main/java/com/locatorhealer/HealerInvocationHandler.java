package com.locatorhealer;

import org.openqa.selenium.*;
import java.lang.reflect.*;

public class HealerInvocationHandler implements InvocationHandler {
    private final WebDriver driver;

    public HealerInvocationHandler(WebDriver driver) {
        this.driver = driver;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        try {
            Object result = method.invoke(driver, args);
            return result;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getTargetException();
            if (cause instanceof NoSuchElementException && method.getName().equals("findElement")) {
                By failedLocator = (By) args[0];
                System.out.println("❌ Locator failed: " + failedLocator);
                By healedLocator = LocatorHealerAgent.healLocator(driver, failedLocator);
                if (healedLocator != null) {
                    System.out.println("✅ Healed locator found: " + healedLocator);
                    return driver.findElement(healedLocator);
                }
            }
            throw cause;
        }
    }
}
