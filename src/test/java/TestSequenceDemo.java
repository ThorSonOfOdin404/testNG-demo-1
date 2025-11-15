import org.testng.annotations.Test;

public class TestSequenceDemo {
    @Test(groups = {"regression"})
    public void Test2() {
        System.out.println("Test2");
    }
    @Test( groups = {"smoke"} )
    public void Test3() {
        System.out.println("Test3");
    }
    @Test(groups = {"smoke", "regression"})
    public void Test1() {
        System.out.println("Test1");
    }
}
