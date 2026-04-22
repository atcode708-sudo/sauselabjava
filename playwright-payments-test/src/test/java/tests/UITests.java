package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.annotations.*;
import retry.RetryAnalyzer;
import utils.LoggerUtil;
import org.apache.logging.log4j.Logger;
import utils.ConfigManager;

public class UITests extends BaseTest {
    private static final Logger log = LoggerUtil.getLogger(UITests.class);

    @Test(groups = {"regression"}, retryAnalyzer = RetryAnalyzer.class)
    public void loginTest() {

        LoginPage login = new LoginPage(page);
        log.info("Running login test!!");

        login.login(ConfigManager.get("APP_USERNAME"), ConfigManager.get("APP_PASSWORD"));
        log.info("Successfully logged in!!");
    }
}