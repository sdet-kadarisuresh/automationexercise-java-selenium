package com.ae.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.time.Duration;

/**
 * Contact Us Form with File Attachment and Native JS Alert handling (/contact_us).
 */
public class ContactUsPage extends BasePage {

    private final By getInTouchHeading = By.cssSelector(".contact-form h2");
    private final By nameInput         = By.cssSelector("input[data-qa='name']");
    private final By emailInput        = By.cssSelector("input[data-qa='email']");
    private final By subjectInput      = By.cssSelector("input[data-qa='subject']");
    private final By messageInput      = By.cssSelector("textarea[data-qa='message']");
    private final By fileUploadInput   = By.name("upload_file");
    private final By submitButton      = By.cssSelector("input[data-qa='submit-button']");
    private final By successAlert      = By.cssSelector(".contact-form .status.alert-success");
    private final By homeButton        = By.cssSelector(".contact-form a.btn-success");

    public boolean isHeadingVisible() {
        return isVisible(getInTouchHeading);
    }

    public ContactUsPage fillFormAndAttachFile(String name, String email, String subject, String message, Path filePath) {
        type(nameInput, name);
        type(emailInput, email);
        type(subjectInput, subject);
        type(messageInput, message);
        // Send absolute file path directly to <input type="file"> instead of OS file dialogs
        driver().findElement(fileUploadInput).sendKeys(filePath.toAbsolutePath().toString());
        return this;
    }

    public ContactUsPage submitAndAcceptAlert() {
        click(submitButton);
        new WebDriverWait(driver(), Duration.ofSeconds(5))
                .until(ExpectedConditions.alertIsPresent())
                .accept();
        return this;
    }

    public ContactUsPage clickSubmitExpectingValidationError() {
        click(submitButton);
        return this;
    }

    public String getEmailValidationMessage() {
        return getHtml5ValidationMessage(emailInput);
    }

    public String getSuccessMessage() {
        return getText(successAlert);
    }

    public HomePage clickHome() {
        click(homeButton);
        return new HomePage();
    }
}
