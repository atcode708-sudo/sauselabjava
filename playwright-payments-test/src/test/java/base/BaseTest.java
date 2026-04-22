package base;

import core.PlaywrightFactory;
import utils.ConfigManager;

import com.microsoft.playwright.*;
import org.testng.annotations.*;

@Listeners(listeners.TestListener.class)
public class BaseTest {

    protected Page page;

    @BeforeMethod
    public void setup() {
        PlaywrightFactory.init();
        page = PlaywrightFactory.getPage();

        // Navigate using .env
        String url = ConfigManager.get("BASE_URL");
        page.navigate(url);
    }

    @AfterMethod
    public void teardown() {
        PlaywrightFactory.tearDown();
    }
}