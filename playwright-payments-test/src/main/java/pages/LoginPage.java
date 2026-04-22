package pages;

import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {

    private String user = "#user-name";
    private String pass = "#password";
    private String login = "#login-button";

    public LoginPage(Page page) {
        super(page);
    }

    public void login(String uName, String uPassword) {
        type(user, uName);
        type(pass, uPassword);
        click(login);
    }
}