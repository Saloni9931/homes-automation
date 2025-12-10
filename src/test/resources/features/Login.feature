Feature: Validate the Login API

    @testCaseId=id-01 @dataFile="login_step.yaml" @Smoke
     Scenario: Validate successful response from Login API
        Given Verify the Login API Details using "Login_API_Request_Body"
       And Verify the Login API Response Code is 200
       And Verify the Login API Response Body contains "success": true
       And Verify the Login API Response Body contains Request Id
       Then Verify that the OTP is generated for user's registered mobile number






