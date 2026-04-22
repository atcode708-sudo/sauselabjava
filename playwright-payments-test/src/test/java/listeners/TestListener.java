package listeners;

import io.qameta.allure.Allure;
import org.testng.ITestListener;
import org.testng.ITestResult;
import core.PlaywrightFactory;

import java.io.ByteArrayInputStream;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        byte[] screenshot = PlaywrightFactory.getPage()
                .screenshot();

        Allure.addAttachment("Failure Screenshot",
                new ByteArrayInputStream(screenshot));
    }
}