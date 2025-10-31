package com.locatorhealer;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;




public class HealerAgent {

    public static WebDriver wrap(WebDriver originalDriver) {
        // Avoid double-wrapping
        if (Proxy.isProxyClass(originalDriver.getClass())) return originalDriver;

        return (WebDriver) Proxy.newProxyInstance(
                originalDriver.getClass().getClassLoader(),
                getAllInterfaces(originalDriver),
                new HealerInvocationHandler(originalDriver)
        );
    }

    // include all common Selenium/Appium interfaces
    private static Class<?>[] getAllInterfaces(WebDriver driver) {
        return new Class<?>[] {
            WebDriver.class,
            TakesScreenshot.class,   // allows getScreenshotAs()
            JavascriptExecutor.class // if your code uses JS execution
        };
    }

    public static class HealerInvocationHandler implements InvocationHandler {
        private final WebDriver originalDriver;

        public HealerInvocationHandler(WebDriver driver) {
            this.originalDriver = driver;
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            try {
                // Pass all calls to real driver
                return method.invoke(originalDriver, args);
            } catch (InvocationTargetException e) {
                Throwable cause = e.getTargetException();

                // If element not found, trigger healing logic
                if (cause instanceof NoSuchElementException) {
                    System.out.println("[LocatorHealer] Healing attempt for: " + args[0]);
                    // your healing code here ...
                }
                throw cause;
            }
        }
    }
}
