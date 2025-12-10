package com.qapitol.jsw.webbdd.stepdefinition;

import com.qapitol.jsw.apitest.apis.impl.ApiMethod;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.junit.Assert;

import java.io.IOException;

public class Activity_schedule_final_dump_steps {
    private Response response;

    @Given("Verify the activity_schedule_final_dump_API")
    public void successfulresponseshouldfromActivitySchedulefinaldumpAPI () throws IOException {
        ApiMethod apiMethod= new ApiMethod();
        apiMethod.Activity_schedule_final_dump();

    }


    @Then("API should give response")
    public void apishouldgiveresponse() {
        Assert.assertNotNull(response.getBody());
        Assert.assertFalse(response.getBody().asString().isEmpty());

    }
}
