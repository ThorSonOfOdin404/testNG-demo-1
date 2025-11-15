import Utils.DataProviderUtil;
import org.testng.annotations.Test;

public class TestDataProvider {
    @Test(
            dataProvider = "credentials",
            dataProviderClass = DataProviderUtil.class
    )
    public void Test(String uName, String password) {
        System.out.println("Running Test case");
        System.out.println("\tUserName : " + uName);
        System.out.println("\tPassword: " + password);
    }
}
