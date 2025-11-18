package TestNGExamples;


import org.testng.annotations.Test;

public class TestOrder {


    @Test(priority = 1)
    public void zytest1() {
        System.out.println("This is test Z");
    }

    @Test(priority = 2)
    public void xyztest2() {
        System.out.println("This is test X");
    }

    @Test(priority = 3)
    public void test3() {
        System.out.println("This is test 3");
    }

    @Test(priority = 4)
    public void test4() {
        System.out.println("This is test 4");
    }


}
