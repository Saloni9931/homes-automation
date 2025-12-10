package com.qapitol.jsw.webbdd.stepdefinition;

import com.qapitol.jsw.apitest.apis.impl.ApiMethod;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.junit.Assert;

import java.io.IOException;

public class APISteps {
    private Response response;

    @Given("Verify the Activity Schedule Summary API Details")
    public void userSendsRequestToActivityScheduleSummaryAPI() throws IOException {
        ApiMethod apiMethod= new ApiMethod();
        apiMethod.createActivityScheduleDump();

    }

//    @Then("API should give response")
//    public void apiShouldGiveResponse() {
//        Assert.assertEquals(response, response.getBody());
//    }

    @Then("Response body should not be empty")
    public void responseBodyShouldNotBeEmpty() {
        Assert.assertNotNull(response.getBody());
        Assert.assertFalse(response.getBody().asString().isEmpty());
    }



}




