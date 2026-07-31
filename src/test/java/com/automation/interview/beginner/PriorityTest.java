package com.automation.interview.beginner;

import org.testng.annotations.Test;

public class PriorityTest {


    @Test
    public void methodF() {
        System.out.println("Method F Run");
    }

    @Test(priority = 1)
    public void methodC() {
        System.out.println("Method C Run");
    }

    @Test
    public void methodA() {
        System.out.println("Method A Run");
    }

    @Test(priority = 0)
    public void methodD() {
        System.out.println("Method D Run");
    }

    @Test(priority = 2)
    public void methodH() {
        System.out.println("Method H Run");
    }

    @Test(priority = -1)
    public void methodE() {
        System.out.println("Method E Run");
    }

    @Test(priority = 0)
    public void methodB() {
        System.out.println("Method B Run");
    }

    @Test(priority = -2)
    public void methodG() {
        System.out.println("Method G Run");
    }
}
