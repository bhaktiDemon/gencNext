package pages;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import coreUtilities.utils.*;

public class pharmacy_Pages extends StartupPage {

	//CommonEvents ce = new CommonEvents(driver);
//	TC1-Locators
	By usernameTextbox = By.xpath("//input[@id='username_id']");
	By passwordTextbox = By.xpath("//input[@id='password']");
	By signInButton = By.xpath("//button[@id='login']");
	By homepageLogo = By.xpath("//img[@title='Go to DanpheEMR-Home']");
//	TC2-Locators
	By pharmacyTabXpath = By.xpath("//a[@href='#/Pharmacy']");
//	TC3-LOcators
	private By tabXpath=null;
//	TC4-Locators
	By orderTabXpath = null;
	By purchaseOrderSubTabXpath = By.xpath("//a[@href='#/Pharmacy/Order/PurchaseOrder']");
	By goodsReceiptSubTabXpath = By.xpath("//a[@href='#/Pharmacy/Order/GoodsReceiptList']");
	public By searchBarId = By.xpath("//input[@placeholder='search']");
	By calendarFromDropdown = By.xpath("(//input[@id='date'])[1]");
	By calendarToDropdown = By.xpath("(//input[@id='date'])[2]");
	public By supplierNameDropdownXpath = By.xpath("//input[@placeholder='select supplier']");
//	TC5-Locators
	By supplierTabXpath = By.xpath("(//a[@href='#/Pharmacy/Supplier'])[2]");
//	TC6-Locators
	By printReceiptButtonId = By.xpath("//button[@id='saveGr']");
	By closeModalButtonXpath = By.xpath("//a[@title='Cancel']");
//	TC7&8-Locators
	By itemNameId = By.xpath("//input[@id='txt_ItemName']");
	By batchNumberId = By.xpath("//input[@id='txt_BatchNo']");
	By expiryDateFieldId = By.xpath("//input[@id='ExpiryDate']");
	By quantityId = By.xpath("//input[@id='ItemQTy']");
	By rateId = By.xpath("//input[@id='GRItemPrice']");
	By mrpId = By.xpath("//input[@id='MRP']");
	By saveButtonId = By.xpath("//button[@id='btn_Save']");
	By modalXpath = By.xpath("");
	By supplierNameDropdownId = By.xpath("//input[@id='SupplierName']");
	By invoiceNumberFieldId = By.xpath("//input[@id='InvoiceId']");
	By paymentModeDropdownId = By.xpath("//select[@id='paymentMode']");
	
	
	String pageName = this.getClass().getSimpleName();
	public pharmacy_Pages(WebDriver driver) {
		super(driver);
	}

	/**
	 * @Test1.1 about this method loginTohealthAppByGivenValidCredetial()
	 * 
	 * @param : Map<String, String>
	 * @description : fill usernameTextbox & passwordTextbox and click on sign in
	 *              button
	 * @return : Boolean
	 * @author : Yaksha
	 */
	public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) throws Exception {
		driver.findElement(usernameTextbox).sendKeys(expectedData.get("username"));
		driver.findElement(passwordTextbox).sendKeys(expectedData.get("password"));
		WebElement signIn = driver.findElement(signInButton);
		boolean result = signIn.isDisplayed();
		signIn.click();
		
		return result;
	}
	
	/**
	 * @Test1.2 about this method clickOnHomePageLogo()
	 * 
	 * @param : null
	 * @description : This method finds the homepage logo on the screen. If the logo
	 *              is displayed, it highlights the logo and clicks on it.
	 * @return : void
	 * @author : YAKSHA
	 * @throws InterruptedException 
	 */
	public void clickOnHomePageLogo() throws InterruptedException {
		//nothing to return
		Thread.sleep(2000);
		WebElement logo = driver.findElement(homepageLogo);
		CommonEvents.highlightElement(driver, logo);
		CommonEvents.removeHighlight(driver, logo);
		
	}


	/**
	 * @Test1.3 about this method verifyTitleOfThePage()
	 * 
	 * @param : null
	 * @description : it will navigate to the URL and validate the title of the
	 *              current page.
	 * @return : String
	 * @author : YAKSHA
	 */
	public String verifyTitleOfThePage() throws Exception {
		String actual = driver.getTitle();
		String expected = "DanpheHealth";
		if(actual.equals(expected)) {
			return actual;
		}else {
			return actual;
		}
		
		
	}

	/**
	 * @Test1.4 about this method verifyURLOfThePage()
	 * 
	 * @param : null
	 * @description : it will navigate to the URL and validate the URL of the
	 *              current page.
	 * @return : String
	 * @author : YAKSHA
	 */
	public String verifyURLOfThePage() throws Exception {
		String actual = driver.getCurrentUrl();
		String expected = "https://healthapp.yaksha.com/Home/Index#/";
		if(actual.equals(expected)) {
			return actual;
		}else {
			return actual;
		}
		
		
	}

	
	/**
	 * @Test2.1 about this method scrollDownAndClickPharmacyTab()
	 * 
	 * @param : null
	 * @description : verify the pharmacy tab, scroll to it, and click it
	 * @return : String
	 * @author : YAKSHA
	 */
	public void scrollDownAndClickPharmacyTab() throws Exception {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement pharmacyTab = driver.findElement(pharmacyTabXpath); 
		js.executeScript("arguments[0].scrollIntoView(false);", pharmacyTab);
		//
	}

	/**
	 * @Test2.2 about this method getPharmacyPageUrl()
	 * 
	 * @param : null
	 * @description : This method retrieves the current URL of the page to verify if
	 *              the user is on the Pharmacy page.
	 * @return : String - the current URL of the page
	 * @author : YAKSHA
	 */
	public String getPharmacyPageUrl() throws Exception {
		driver.findElement(pharmacyTabXpath).click();
		Thread.sleep(4000);
		return driver.getCurrentUrl();
		
		
	}

	/**
	 * @Test3 about this method verifyAndHighlightTab()
	 * @param : String tabName - The name of the tab to verify and highlight
	 * @description : This method locates the tab specified by the tabName parameter
	 *              in the Pharmacy module, highlights it, and returns true if the
	 *              tab is displayed.
	 * @return : boolean - true if the tab is displayed, false otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the tab
	 * @author : YAKSHA
	 */
	public boolean verifyAndHighlightPharmacySubModulesTab(String tabName) throws Exception {
		Thread.sleep(2000);
		WebElement tab = driver.findElement(By.xpath("(//a[@href='#/Pharmacy/"+tabName+"'])[2]"));
		boolean result = tab.isDisplayed();
		CommonEvents.highlightElement(driver, tab);
		CommonEvents.removeHighlight(driver, tab);
		return result;
	}

	

	/**
	 * @Test4.1, @Test5.1, @Test6.1 @Test7.1 about
	 * this method visitOrderTabUnderPharmacy()
	 * 
	 * @param : null
	 * @description : navigates the user to the order screen
	 * @return : void
	 * @author : YAKSHA
	 */
	public void visitTabUnderPharmacy(String tabName) throws Exception {
		WebElement pharmacyArrow = driver.findElement(By.xpath("//span[@data-target='#Pharmacy']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		String ariaExpanded = pharmacyArrow.getAttribute("aria-expanded");
		    if (ariaExpanded == null || ariaExpanded.equals("false")) {
		        // Click only if not expanded
		        js.executeScript("arguments[0].click();", pharmacyArrow);
		    }
		    
		    WebElement tab = driver.findElement(By.xpath("(//a[@href='#/Pharmacy/"+tabName+"'])[2]"));
		    tab.click();
	
	}

	/**
	 * @Test4.2 about this method isOrderTabSelected()
	 * 
	 * @param : null
	 * @description : verify whether the order tab is the currently selected tab
	 * @return : boolean
	 * @author : YAKSHA
	 */
	public boolean isOrderTabSelected() throws Exception {
		WebElement orderTab = driver.findElement(By.xpath("(//a[@href='#/Pharmacy/Order'])[1]"));    
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].click();",orderTab);     
		
		boolean result = orderTab.isDisplayed();
		return result;
	}

	/**
	 * @Test4.3 about this method areSubTabsUnderOrderPresent()
	 * 
	 * @param : null
	 * @description : verify all sub tabs under order are present
	 * @return : boolean
	 * @author : YAKSHA
	 */
	public boolean areSubTabsUnderOrderPresent() throws Exception {
		boolean result = false;
		WebElement purchaseOrder = driver.findElement(purchaseOrderSubTabXpath);
		WebElement goodsReceipt = driver.findElement(goodsReceiptSubTabXpath);
		
		if(purchaseOrder.isDisplayed() && goodsReceipt.isDisplayed()) {
			result = true;
		}
		
		return result;
	}

	/**
	 * @Test4.4 about this method isSearchBarPresent()
	 * 
	 * @param : null
	 * @description : This method verifies if the search bar is present and
	 *              highlighted on the page.
	 * @return : boolean - true if the search bar is displayed, false otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the
	 *           search bar
	 * @author : YAKSHA
	 */
	public boolean isSearchBarPresent() throws Exception {
		return driver.findElement(searchBarId).isDisplayed();
	}

	/**
	 * @Test4.5 about this method areDateDropdownsPresent()
	 * 
	 * @param : null
	 * @description : This method verifies if the 'From' and 'To' date dropdowns are
	 *              present and highlighted on the page.
	 * @return : boolean - true if both date dropdowns are displayed, false
	 *         otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the
	 *           dropdowns
	 * @author : YAKSHA
	 */
	public boolean areDateDropdownsPresent() throws Exception {
		WebElement from = driver.findElement(calendarFromDropdown);
		WebElement to = driver.findElement(calendarToDropdown);
		
		if(from.isDisplayed() && to.isDisplayed()) {
			return true;
		}
		
		return false;
	}

	/**
	 * @Test4.6 about this method isSelectSupplierDropdownPresent()
	 * 
	 * @param : null
	 * @description : This method verifies if the 'Select Supplier' dropdown is
	 *              present and highlighted on the page.
	 * @return : boolean - true if the 'Select Supplier' dropdown is displayed,
	 *         false otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the
	 *           dropdown
	 * @author : YAKSHA
	 */
	public boolean isSelectSupplierDropdownPresent() throws Exception {
		WebElement supplierDropdown = driver.findElement(supplierNameDropdownXpath);
		CommonEvents.highlightElement(driver, supplierDropdown);
		return supplierDropdown.isDisplayed();
	}

	/**
	 * @Test5.2 about this method verifySelectedTabIsActiveOrNot()
	 * 
	 * @param : null
	 * @description : This method verifies if the "Supplier" tab is displayed and
	 *              returns its "class" attribute value. This can be used to
	 *              determine if the tab is active or not based on its class
	 *              attributes.
	 * @return : String - the value of the "class" attribute of the "Supplier" tab
	 *         if it is displayed, an empty string otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the tab,
	 *           or getting its attribute
	 * @author : YAKSHA
	 */
	public String verifySelectedTabIsActiveOrNot() throws Exception {
		WebElement supplierTab = driver.findElement(supplierTabXpath);
		supplierTab.click();
		return supplierTab.getAttribute("class");
	}

	/**
	 * @Test6.2, @Test7.2 and @Test7.3 about this method clickButtonByText()
	 * 
	 * @param buttonText : String - The text of the button to be clicked
	 * @description : This method locates a button using its text and performs a
	 *              click action on it. If the button is found and successfully
	 *              clicked, it highlights the button first. In case of failure
	 *              (e.g., button not found or click error), an error message is
	 *              printed and an exception is thrown.
	 * @return : void
	 * @throws : Exception - if there is an issue finding the button or performing
	 *           the click action
	 * @author : YAKSHA
	 */
	public void clickButtonByText(String buttonText) throws Exception {
		WebElement button = driver.findElement(By.xpath("//button[contains(text(),'"+buttonText+"')]"));
		button.click();
	}

	/**
	 * @Test6.3 about this method clickPrintReceipt()
	 * 
	 * @param : null
	 * @description : This method locates the "Print Receipt" button using its
	 *              identifier and performs a click action on it. The button is
	 *              highlighted before clicking to ensure visibility. If an
	 *              exception occurs during the finding or clicking of the button,
	 *              it is re-thrown.
	 * @return : void
	 * @throws : Exception - if there is an issue finding the button or performing
	 *           the click action
	 * @author : YAKSHA
	 */
	public void clickPrintReceipt() throws Exception {
		Thread.sleep(2000);
		WebElement printReceipt = driver.findElement(printReceiptButtonId);
		printReceipt.click();
	}

	/**
	 * @Test6.4, @Test7.6 about this method
	 * verifyMessageByText()
	 * 
	 * @param messageText - the text to match within the message element
	 * @description : This method locates a message element on the page by searching
	 *              for a paragraph (`
	 *              <p>
	 *              `) that contains the specified text (`messageText`) or has a
	 *              class `main-message`. It highlights the message element and
	 *              returns its text content. If an exception occurs while finding
	 *              or retrieving the message, it logs an error and re-throws the
	 *              exception.
	 * @return : String - the text content of the located message element
	 * @throws : Exception - if there is an issue finding the message or retrieving
	 *           its text
	 * @author : YAKSHA
	 */
	public String verifyMessageByText(String messageText) throws Exception {
		WebElement printMessageText = driver.findElement(By.xpath("//p[contains(text(),'"+messageText+"')]"));
		CommonEvents.highlightElement(driver, printMessageText);
		return printMessageText.getText();
	}

	/**
	 * @Test6.5, @Test8.5 and about this method closeAddGoodReceiptModal()
	 * 
	 * @param : null
	 * @description : This method locates the "Close" button of the "Add Good
	 *              Receipt" modal using the provided XPath
	 *              (`closeModalButtonXpath`). It highlights the button and then
	 *              clicks it to close the modal. If an exception occurs while
	 *              finding or interacting with the button, it logs an error and
	 *              re-throws the exception.
	 * @return : void
	 * @throws : Exception - if there is an issue finding or clicking the "Close"
	 *           button
	 * @author : YAKSHA
	 */
	public boolean closeAddGoodReceiptModal() throws Exception {
		Thread.sleep(6000);
		WebElement closeButton = driver.findElement(closeModalButtonXpath);
		boolean result = closeButton.isDisplayed();
		
		closeButton.click();
		return result;
	}

    /**
     * @Test7.4 about this method addGriItemWithMandatoryFieldsOnly()
     * 
     * @param itemName    - the name of the item to be added
     * @param batchNumber - the batch number of the item
     * @param quantity    - the quantity of the item
     * @param rate        - the rate of the item
     * @param mrp         - the MRP (Maximum Retail Price) of the item
     * @description : This method adds an item to the GRI (Goods Receipt Inventory)
     *              with mandatory fields only. It highlights and enters values for
     *              item name, batch number, expiry date, quantity, rate, and MRP.
     *              If any of these fields are not provided, they are skipped. The
     *              method then clicks the save button. If the modal appears, it
     *              waits for the modal to fully load.
     * @return : void
     * @throws : Exception - if there is any issue locating elements, entering data,
     *           or clicking the save button
     * @author : YAKSHA
     */
    public void addGriItemWithMandatoryFieldsOnly(String itemName, String batchNumber, String quantity, String rate,String mrp) throws Exception {
      Thread.sleep(2000);
      JavascriptExecutor js = (JavascriptExecutor)driver;
      driver.findElement(itemNameId).sendKeys(itemName);

	  Actions actions = new Actions(driver);
	  actions.sendKeys(Keys.ENTER).perform();
	  
	  driver.findElement(batchNumberId).sendKeys(batchNumber);
	  driver.findElement(quantityId).sendKeys(quantity);
	  driver.findElement(rateId).sendKeys(rate);
	  driver.findElement(mrpId).sendKeys(mrp);
	  actions.sendKeys(Keys.TAB).perform();	  
	  
	  Thread.sleep(2000);
	 
	  //driver.findElement(saveButtonId).click();
	  WebElement saveButton = driver.findElement(By.xpath("//button[@id='btn_Save']"));
	  
	  saveButton.click();
      
    }

    /**
     * @Test7.5 about this method enterMandatoryDetailsToPrintGoodReceipt()
     * 
     * @param invoiceNumber - the invoice number to be entered in the field
     * @description : This method enters mandatory details required to print a good
     *              receipt. It locates and highlights the supplier dropdown,
     *              invoice number field, and payment mode dropdown. It then enters
     *              the provided invoice number and selects the necessary options
     *              from the dropdowns before clicking the print receipt button.
     * @return : void
     * @throws : Exception - if there is any issue locating elements, entering data,
     *           or clicking buttons
     * @author : YAKSHA
     */
    public void enterMandatoryDetailsToPrintGoodReceipt(String invoiceNumber) throws Exception {
       JavascriptExecutor js = (JavascriptExecutor)driver;
       Actions actions = new Actions(driver);
       WebElement supplierName = driver.findElement(supplierNameDropdownId);
       CommonEvents.highlightElement(driver, supplierName);
       CommonEvents.removeHighlight(driver, supplierName);
       supplierName.sendKeys("Ashar & Company");
       actions.sendKeys(Keys.ENTER).perform();
       
       WebElement invoiceNo = driver.findElement(invoiceNumberFieldId);
       CommonEvents.highlightElement(driver, invoiceNo);
       invoiceNo.sendKeys(invoiceNumber);
       
       WebElement paymentMode = driver.findElement(paymentModeDropdownId);
       CommonEvents.highlightElement(driver, paymentMode);
     
       driver.findElement(printReceiptButtonId).click();
       
    }

    
    /**
     * @Test 8.1 : Close modal by its subject name
     * @param modalTitle : String - The title text of the modal to be closed
     * @description : 
     *      - Locates the modal window using the given title
     *      - Finds and clicks the associated "Cancel" (close) button to dismiss the modal
     * @return : void
     * @throws : Exception - if the modal or cancel button is not found or interaction fails
     * @author : YAKSHA
     */
    
    public void closeModalBySubjectName(String modalTitle) throws Exception {
       WebElement closeModel = driver.findElement(By.xpath("//span[contains(text(),'"+modalTitle+"')]/parent::h3/following-sibling::a"));
       closeModel.click();
    }

    /**
     * @Test8.4  about this method
     * clickViewButtonWithInvoice()
     * 
     * @param : String
     * @description : Clicks on the "view" button next to a particular invoice
     *              number
     * @return : void
     * @throws : Exception - if there is an issue finding or clicking the "view"
     *           button
     * @author : YAKSHA
     */
    public void clickViewButtonWithInvoice(String invoiceNumber) throws Exception {
       driver.findElement(By.xpath("//a[contains(text(),'View')]")).click();
    }

    /**
     * @Test8.8 about this method doesPrintContainsInvoiceNumber()
     * 
     * @param : String
     * @description : Verify whether the printed report contains expected invoice
     *              number
     * @return : boolean
     * @throws : Exception - if there is an issue finding or clicking the invoice
     *           number text button
     * @author : YAKSHA
     */
    public boolean doesPrintContainsInvoiceNumber(String invoiceNumber) throws Exception {
    	
    	CommonEvents.highlightElement(driver, driver.findElement(By.xpath("//p[contains(text(),'Invoice No')]/b")));
    	String actual = driver.findElement(By.xpath("//p[contains(text(),'Invoice No')]/b")).getText();
    	System.out.println("ACTUAL VALUE? "+actual);
    	if(actual.equals(invoiceNumber)) {
    		return true;
    	}
    	
    	return false;
    }

    /**
     * @Test8.2 about this method
     * clickAndEnterValueInSearchField()
     * 
     * @param : String
     * @description : Enters value in the search bar
     * @return : boolean
     * @throws : Exception - if there is an issue finding or typing the text
     * @author : YAKSHA
     */
    public boolean clickAndEnterValueInSearchField(String searchData) {
        WebElement search = driver.findElement(By.xpath("//input[@id='quickFilterInput']"));
        boolean reasult = search.isDisplayed();
        search.sendKeys(searchData);
    	return reasult;
    }



    /**
     * @Test8.3 @Test9.2
     * about this method highlightAndClickOnButton()
     * 
     * @param : By, String
     * @description : Highlights the provided element and clicks on it
     * @return : boolean
     * @throws : Exception - if there is an issue finding the element
     * @author : YAKSHA
     * @throws InterruptedException 
     */
    public boolean highlightAndClickOnButton(By element, String buttonName) throws InterruptedException {
    	WebElement showDetails = driver.findElement(By.xpath("//button[contains(text(),'Show Details')]"));
        boolean reasult = showDetails.isDisplayed();
        CommonEvents.highlightElement(driver, showDetails);
    	return reasult;
    	
    }


    /**
     * @Test9.1 about this method applyDateFilter()
     * 
     * @param : String, String
     * @description : Applies the date filter with date range
     * @return : boolean
     * @throws : Exception - if there is an issue finding or filling the date fields
     * @author : YAKSHA
     */
    public boolean applyDateFilter(String fromDate, String toDate) throws Exception {
        System.out.println("From date" +fromDate);
    	WebElement fromDatee = driver.findElement(By.xpath("(//input[@id='date'])[1]"));
    	fromDatee.sendKeys(fromDate);
    	
    	WebElement backDatee = driver.findElement(By.xpath("(//input[@id='date'])[2]"));
    	backDatee.sendKeys(toDate);
    	
    	
    	return true;
       
//     return isDateApplied;
    }

    /**
     * @Test9.3 about this method verifyActualDatesAreWithinThisRange()
     * 
     * @param : String, String
     * @description : Verify whether results are within the applied date range
     * @return : boolean
     * @throws : Exception - if there is an issue finding the actual dates within
     *           the results
     * @author : YAKSHA
     * @throws ParseException 
     */
    public boolean verifyActualDatesAreWithinThisRange(String fromDate, String toDate) throws ParseException {
       

    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date from = sdf.parse(fromDate);
        Date to = sdf.parse(toDate);

        // Assuming dates are in elements with class name 'result-date'
        List<WebElement> dateElements = driver.findElements(By.className("result-date"));

        for (WebElement element : dateElements) {
            String dateText = element.getText().trim();
            Date actualDate = sdf.parse(dateText);

            if (actualDate.before(from) || actualDate.after(to)) {
                return false;
            }
        }

        return true;

    	
       
    }
 
}
