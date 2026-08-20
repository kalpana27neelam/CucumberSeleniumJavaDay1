package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utilities.TestContext;

public class Login_StepDefinitions {

    private final TestContext context;
    private LoginPage loginPage;

    public Login_StepDefinitions(TestContext context)
    {
        this.context=context;
    }

    @Given("the user opens the website {string}")
    public void the_user_opens_the_website(String websiteUrl) {
        loginPage=new LoginPage(context.driver);
        loginPage.openWebsite(websiteUrl);
    }
    @When("the user enters email as {string} and password as {string}")
    public void the_user_enters_email_as_and_password_as(String email, String password) {
        loginPage.setEmailId(email);
        loginPage.setPassword(password);

    }
    @Then("the user login successfully")
    public void the_user_login_successfully() {
        loginPage.clickLoginButton();
    }
    @Then("the url contains {string} and title of page is {string}")
    public void the_url_contains_and_title_of_page_is(String url_content, String pageTitle) {
        loginPage.validateUrlbasedOnContent(url_content);
        loginPage.validatePageTitle(pageTitle);
    }




}
