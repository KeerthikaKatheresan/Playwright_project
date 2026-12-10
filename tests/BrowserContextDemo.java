import com.microsoft.playwright.*;

public class BrowserContextDemo {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(false)
        );

        // Context 1
        BrowserContext brcx1 = browser.newContext();
        Page p1 = brcx1.newPage();

        p1.navigate("https://example.com");
        System.out.println("Context 1: " + p1.title());

        // Context 2
        BrowserContext brcx2 = browser.newContext();
        Page p2 = brcx2.newPage();

        p2.navigate("https://www.google.com");
        p2.fill("textarea[name='q']", "Playwright Java");
        System.out.println("Context 2: " + p2.title());

        // Context 3
        BrowserContext brcx3 = browser.newContext();
        Page p3 = brcx3.newPage();

        p3.navigate("https://www.wikipedia.org");
        System.out.println("Context 3: " + p3.title());

        // Cleanup
        brcx1.close();
        brcx2.close();
        brcx3.close();

        browser.close();
        playwright.close();
    }
}
