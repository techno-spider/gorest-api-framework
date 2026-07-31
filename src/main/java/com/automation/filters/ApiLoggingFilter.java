package com.automation.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApiLoggingFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(ApiLoggingFilter.class);

    private static final String SEPARATOR = "================";

    @Override
    public Response filter(FilterableRequestSpecification filterableRequestSpecification,
                           FilterableResponseSpecification filterableResponseSpecification,
                           FilterContext filterContext) {

        long startTime = System.currentTimeMillis();

        //log.info("========== API REQUEST ==========");
        log.info(SEPARATOR);
        log.info("API REQUEST");
        log.info(SEPARATOR);
        log.info("Method  : {}", filterableRequestSpecification.getMethod());
        log.info("URI     : {}", filterableRequestSpecification.getURI());
        log.info("Headers : {}", filterableRequestSpecification.getHeaders());

        Response response = filterContext.next(filterableRequestSpecification, filterableResponseSpecification);

        long executionTime = System.currentTimeMillis() - startTime;

        //log.info("========== API RESPONSE ==========");
        log.info(SEPARATOR);
        log.info("API RESPONSE");
        log.info(SEPARATOR);
        log.info("Status : {}", response.getStatusCode());
        log.info("Time   : {} ms", executionTime);

        return response;
    }
}
