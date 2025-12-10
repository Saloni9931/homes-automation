package com.qapitol.jsw.webbdd.stepdefinition;

import com.qapitol.jsw.apitest.apis.impl.ApiMethod;
import com.qapitol.jsw.apitest.pojos.order.Response.LoginResponse;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import io.restassured.response.Response;


import java.io.IOException;

public class Login_steps {
    private Response response;
    LoginResponse response1;


    @And("Verify the Login API Response Code is {int}")
    public void verifyTheLoginAPIResponseCodeIs(int expectedCode) {
      boolean result=response1.getResult();
      int code= expectedCode;
        Assert.assertTrue(result, "Expected result to be expectedCode");



    }

    @And("Verify the Login API Response Body contains {string}: true")
    public void verifyTheLoginAPIResponseBodyContainsTrue(String sucess_response) {
        String loginResponse= String.valueOf(response1.getResult());
        Assert.assertTrue(response1.getResult(), "Expected result to be sucess_response");

    }

    @Then("Verify that the OTP is generated for user's registered mobile number")
    public void verifyThatTheOTPIsGeneratedForUserSRegisteredMobileNumber() {
        String otp=response1.getData();
        Assert.assertEquals(otp.length(), 4, "OTP should be 4 digits");

    }

    @And("Verify the Login API Response Body contains Request Id")
    public void verifyTheLoginAPIResponseBodyContainsRequestId() {
        int request_id=response1.getRequestId().length();
        Assert.assertTrue(request_id>0, "Request Id should be present");

    }

    @Given("Verify the Login API Details using {string}")
    public void verifyTheLoginAPIDetailsUsing(String login_Payload) throws IOException {
        ApiMethod apiMethod = new ApiMethod();
        response1= apiMethod.LoginApi(login_Payload);
    }
}
