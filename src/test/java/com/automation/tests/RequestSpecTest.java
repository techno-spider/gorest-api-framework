package com.automation.tests;

import com.automation.specs.RequestSpecFactory;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class RequestSpecTest {

    @Test
    public void shouldCreateRequestSpecification() {
        RequestSpecification requestSpec = RequestSpecFactory.getRequestSpec();
        System.out.println(requestSpec);
    }
}
