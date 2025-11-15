package Utils;

import org.testng.annotations.DataProvider;

public class DataProviderUtil {
    @DataProvider(name = "credentials")
    public Object[][] getCredentials(){
        return new Object[][]{
                {"testmail1@gmail.com","testPass1"},
                {"testmail2@gmail.com","testPass2"},
                {"testmail3@gmail.com","testPass3"},
        };
    }

}
