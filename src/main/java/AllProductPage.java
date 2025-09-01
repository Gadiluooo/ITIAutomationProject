import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AllProductPage {
    WebDriver driver;
    public AllProductPage(WebDriver driver)
    {
        this.driver = driver;
    }
    private By FirstItem_ViewProduct = By.cssSelector("a[href='/product_details/1']");
    private By searchField = By.xpath("//input[@name='search']");
    private By searchButton = By.xpath("//button[@id='submit_search']");
    private By AddToCartFirstItemButton = By.xpath("(//a[@data-product-id='1'])[1]");
    private By AddToCartSecondItemButton = By.xpath("(//a[@data-product-id='2'])[1]");
    private By continueShoppingButton = By.xpath("//button[contains(@class,'btn-success')]");
    private By viewCartButton = By.xpath("(//a[@href='/view_cart'])[2]");
    private By ProcessedToCheckOut =By.xpath("//a[@class=\"btn btn-default check_out\"]");
    private By FinalCheckOut = By.xpath("//a[@class='btn btn-default check_out']");

    //payment
    private By nameField = By.name("name_on_card");
    private By CardNumberField = By.name("card_number");
    private By CvCField = By.name("cvc");
    private By ExpField = By.name("expiry_month");
    private By YearField = By.name("expiry_year");
    private By submitButton = By.xpath("//button[@class='form-control btn btn-primary submit-button']");

    public PDP ClickingOnViewProductButton () {
        Utility.clicking(driver,FirstItem_ViewProduct);
        return new PDP(driver);
    }

    public AllProductPage ProductSearch(String pName)
    {
        Utility.enterText(driver,searchField,pName);
        Utility.clicking(driver,searchButton);
        return new AllProductPage(driver);
    }

    public AllProductPage AddFirstItemToCart()
    {
        Utility.clicking(driver,AddToCartFirstItemButton);
        return new AllProductPage(driver);
    }
    public AllProductPage AddSecondItemToCart()
    {
        Utility.clicking(driver,AddToCartSecondItemButton);
        return new AllProductPage(driver);
    }
    public AllProductPage clickOnContinueShoppingButton()
    {
        Utility.clicking(driver,continueShoppingButton);
        return new AllProductPage(driver);
    }
    public CartPage clickOnViewCartButton()
    {
        Utility.clicking(driver,viewCartButton);
        return new CartPage(driver);
    }
    public AllProductPage clickOnProcessedToCheckOut()
    {
        Utility.clicking(driver,ProcessedToCheckOut);
        return new AllProductPage(driver);
    }
    public AllProductPage clickOnFinalCheckOut()
    {
        Utility.clicking(driver,FinalCheckOut);
        return new AllProductPage(driver);
    }

    // payment
    public AllProductPage setName(String pName)
    {
        Utility.enterText(driver,nameField,pName);
        return new AllProductPage(driver);
    }
    public AllProductPage setCardNum(String cardNum)
    {
        Utility.enterText(driver,CardNumberField,cardNum);
        return new AllProductPage(driver);
    }
    public AllProductPage setCvc(String cvc)
    {
        Utility.enterText(driver,CvCField,cvc);
        return new AllProductPage(driver);
    }
    public AllProductPage setExpire(String expire)
    {
        Utility.enterText(driver,ExpField,expire);
        return new AllProductPage(driver);
    }
    public AllProductPage setYear(String year)
    {
        Utility.enterText(driver,YearField,year);
        return new AllProductPage(driver);
    }
    public AllProductPage clickOnConfirmOrder()
    {
        Utility.clicking(driver,submitButton);
        return new AllProductPage(driver);
    }

}
