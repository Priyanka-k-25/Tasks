package testNG.Task_3;

import org.testng.annotations.Test;

public class GroupingTests {

    @Test(groups = {"Smoke", "Regression", "Functional"})
    public void test1() {}

    @Test(groups = {"Smoke", "Regression"})
    public void test2() {}

    @Test(groups = {"Smoke", "Functional"})
    public void test3() {}

    @Test(groups = {"Regression", "Functional"})
    public void test4() {}

    @Test(groups = {"Smoke"})
    public void test5() {}

    @Test(groups = {"Regression"})
    public void test6() {}

    @Test(groups = {"Functional"})
    public void test7() {}
}
