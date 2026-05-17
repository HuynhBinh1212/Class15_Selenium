import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class hrmAdminPage {

        //Locator 1
        By byLnkAdmin = By.linkText("Admin");

        //Locator 2
        By byLnkPim = By.linkText("PIM");

        //Locator 3
        By byLnkLeave = By.linkText("Leave");

        //Locator 4
        By byTxtUsername = By.xpath("//div/label[normalize-space()='Username']/ancestor::div/div/input");

        //Locator 5
        By bySelUserRole = By.xpath("//div[./label[text()='User Role']]/following-sibling::div//div[@class='oxd-select-text oxd-select-text--active']");

        //Locator 6
        By bySelAdmin = By.xpath("//div[@role='listbox']//*[contains(text(),'Admin')]");

        //Locator 7
        By bySelESS = By.xpath("//div[@role='listbox']//*[contains(text(),'ESS')]");

        //Locator 8
        By byTxtEmployeeNameItem = By.xpath("//label[text()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input");

        //Locator 9
        By byBtnReset = By.xpath("//button[normalize-space()='Reset']");

        //Locator 10
        By byBtnSearch = By.xpath("//button[normalize-space()='Search']");

        //Locator 11
        By byMenuItemUserManagement = By.xpath("//li/span[normalize-space()='User Management']");

        //Locator 12
        By byLblBala22 = By.xpath(" //div/div[@role='table'][contains(normalize-space(),'Username')]/parent::div/div/div[@role='rowgroup']/div/div/div[.='bala22']");

        //Locator 13
        By byLblESS = By.xpath("(//div/div[@role='table'][contains(normalize-space(),'User Role')]/parent::div/div/div[@role='rowgroup']/div/div/div[.='ESS'])[1]");

        // //Locator 14
        By byBtnBtnTrash = By.xpath("(//button/i[@class='oxd-icon bi-trash'])[2]");

        //Locator 15
        By byBtnBtnEdit = By.xpath("(//button/i[@class='oxd-icon bi-pencil-fill'])[2]");

        //Locator 16
        By byTxtUserRole= By.xpath("//div[@role='columnheader'][text()='User Role']");

        //Locator 17
        By byTxtEmployeeName = By.xpath("//div[@role='columnheader'][text()='Employee Name']");

        //Locator 18
        By byTxtAdminAndUserManagement = By.xpath("//span[@class='oxd-topbar-header-breadcrumb'][contains(.,'Admin') or contains(.,'User Management')]");

        //Locator 19
        By byMenuItemLeft = By.xpath("//button[@class='oxd-icon-button oxd-main-menu-button']/i[@class='oxd-icon bi-chevron-left']");

        //Locator 20
        By byMenuItemUp = By.xpath("//button[@class='oxd-icon-button']/i[@class='oxd-icon bi-caret-up-fill']");


}
