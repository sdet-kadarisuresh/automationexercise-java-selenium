package com.ae.tests;

import com.ae.framework.pages.AccountDeletedPage;
import com.ae.framework.pages.HomePage;
import com.ae.framework.pages.LoginSignupPage;
import com.ae.framework.pages.SignupFormPage;
import com.ae.framework.utils.RandomData;
import com.ae.tests.base.BaseTest;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Positive, negative, and validation tests covering Registration, Login, Logout, and Account Deletion.
 */
public class AuthenticationTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "TC-01: Register new user and clean up account")
    public void shouldRegisterAndDeleteNewUser() {
        String name = RandomData.uniqueName();
        String email = RandomData.uniqueEmail("reg");

        HomePage home = new HomePage();
        assertThat(home.isHeroVisible()).isTrue();

        LoginSignupPage authPage = home.goToSignupLogin();
        assertThat(authPage.isSignupSectionVisible()).isTrue();

        SignupFormPage form = authPage.startSignup(name, email);
        assertThat(form.isAccountFormVisible()).isTrue();

        form.fillRegistrationDetails(
                "Pass@1234", "Suresh", "Kadari", "QA Corp",
                "Sector 44", "India", "Haryana", "Gurugram", "122002", "0987654321"
        );
        assertThat(form.isAccountCreatedVisible()).isTrue();

        HomePage loggedInHome = form.clickContinueToHome();
        assertThat(loggedInHome.isUserLoggedIn()).isTrue();
        assertThat(loggedInHome.getLoggedInText()).contains(name);

        AccountDeletedPage deletedPage = loggedInHome.deleteAccount();
        assertThat(deletedPage.isAccountDeletedVisible()).isTrue();
        assertThat(deletedPage.getConfirmationHeading()).isEqualToIgnoringCase("ACCOUNT DELETED!");
    }

    @Test(groups = {"smoke", "regression"}, description = "TC-02: Login with valid credentials")
    public void shouldLoginWithValidCredentials() {
        String name = RandomData.uniqueName();
        String email = RandomData.uniqueEmail("validlogin");

        // Provision a fresh user, log out, then verify login works
        HomePage home = registerFreshUser(name, email, "Secret@123");
        LoginSignupPage loginPage = home.logout();

        HomePage loggedBackIn = loginPage.loginWithValidCredentials(email, "Secret@123");
        assertThat(loggedBackIn.isUserLoggedIn()).isTrue();
        assertThat(loggedBackIn.getLoggedInText()).contains(name);

        // Clean up test user
        loggedBackIn.deleteAccount();
    }

    @Test(groups = {"smoke", "regression"}, description = "TC-03: Negative login with wrong email and password")
    public void shouldShowErrorForInvalidLoginCredentials() {
        LoginSignupPage loginPage = new HomePage()
                .goToSignupLogin()
                .submitInvalidLogin("nonexistent.qa@invalid.test", "WrongPass999");

        assertThat(loginPage.isLoginSectionVisible()).isTrue();
        assertThat(loginPage.getLoginErrorMessage())
                .isEqualTo("Your email or password is incorrect!");
    }

    @Test(groups = {"regression"}, description = "TC-04: Negative login with blank email triggers HTML5 validation")
    public void shouldBlockLoginWhenEmailIsBlank() {
        LoginSignupPage loginPage = new HomePage()
                .goToSignupLogin()
                .submitInvalidLogin("", "AnyPass123");

        String validationMsg = loginPage.getLoginEmailValidationMessage();
        assertThat(validationMsg).isNotBlank();
    }

    @Test(groups = {"regression"}, description = "TC-05: Negative signup with already registered email")
    public void shouldRejectSignupWithExistingEmail() {
        String name = RandomData.uniqueName();
        String email = RandomData.uniqueEmail("dup");

        HomePage home = registerFreshUser(name, email, "Pass@1234");
        LoginSignupPage loginPage = home.logout();

        loginPage.submitDuplicateSignup("Duplicate User", email);
        assertThat(loginPage.getSignupErrorMessage())
                .isEqualTo("Email Address already exist!");

        // Clean up original user
        loginPage.loginWithValidCredentials(email, "Pass@1234").deleteAccount();
    }

    @Test(groups = {"regression"}, description = "TC-06: Negative signup with malformed email format")
    public void shouldRejectMalformedEmailOnSignup() {
        LoginSignupPage loginPage = new HomePage()
                .goToSignupLogin()
                .submitDuplicateSignup("Test User", "not-an-email");

        assertThat(loginPage.getSignupEmailValidationMessage()).isNotBlank();
    }

    @Test(groups = {"regression"}, description = "TC-07: Logout clears active user session and redirects to /login")
    public void shouldLogoutAndReturnToLoginPage() {
        String name = RandomData.uniqueName();
        String email = RandomData.uniqueEmail("logout");

        HomePage home = registerFreshUser(name, email, "Pass@1234");
        LoginSignupPage loginPage = home.logout();

        assertThat(loginPage.getCurrentUrl()).contains("/login");
        assertThat(loginPage.isLoginSectionVisible()).isTrue();

        loginPage.loginWithValidCredentials(email, "Pass@1234").deleteAccount();
    }
}
