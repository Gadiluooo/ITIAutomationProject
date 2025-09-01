import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class InvalidLoginTest extends TestBase{

    @Test(priority = 4, dataProvider = "inValid Login Data")
    public void InValidLoginTC(String Email , String Password)
    {
        new HomePage(driver)
                .clickingOnSignUp_logInButton()
                .enterLoginCredentials(Email,Password)
                .clickOnLoginButton();
        String actual = driver.findElement(By.xpath("//p[@style]")).getText();
        String expected = "Your email or password is incorrect!";
        Assert.assertEquals(actual,expected);
    }
    @DataProvider(name = "inValid Login Data")
    public static Object [][] inValidLoginData()
    {
        return new Object[][]{
                {"A.B@g.com","11111"},
                {"Z@t.com","1223344"},
                {"S@B.com","555666777"}
        };
    }

}
