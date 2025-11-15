import org.testng.Assert;
import org.testng.annotations.Test;

public class TestDependencyDemo {
    @Test(priority = 0)
    public void isTheBagPreparedAsPerTimeTable() {
        System.out.println("IsTheBagPreparedAsPerTimeTable");
    }

    @Test(priority = 1)
    public void isBreakfastPrepared() {
        System.out.println("IsBreakfastPrepared");
        Assert.fail("Breakfast is not ready");
    }

    @Test(
            priority = 1,
            dependsOnMethods = {"isBreakfastPrepared"}
    )
    public void isBreakfastDone() {
        System.out.println("IsBreakfastDone");
    }

    @Test(priority = 2)
    public void hasSchoolBusArrived() {
        System.out.println("HasSchoolBusArrived");
    }

    @Test(
            priority = 10,
            alwaysRun = true
    )
    public void hasReachedSchool() {
        System.out.println("HasReachedSchool");
    }
}
