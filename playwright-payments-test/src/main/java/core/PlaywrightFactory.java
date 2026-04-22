package core;

import com.microsoft.playwright.*;
import utils.ConfigManager;

public class PlaywrightFactory {

    private static ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static ThreadLocal<Page> page = new ThreadLocal<>();

    public static void init() {

        playwright.set(Playwright.create());

        String browserName = ConfigManager.get("BROWSER");

        BrowserType browserType;

        switch (browserName) {
            case "chromium":
                browserType = playwright.get().chromium();
                break;
            case "firefox":
                browserType = playwright.get().firefox();
                break;
            case "webkit":
                browserType = playwright.get().webkit();
                break;
            default:
                browserType = playwright.get().chromium();
        }

        browser.set(browserType.launch(
                new BrowserType.LaunchOptions().setHeadless(false)));

        BrowserContext context = browser.get().newContext();
        page.set(context.newPage());
    }

    public static Page getPage() {
        return page.get();
    }

    public static Playwright getPlaywright() {
    return playwright.get();
}

    public static void tearDown() {
        page.get().close();
        browser.get().close();
        playwright.get().close();
    }
}