package com.qapitol.jsw.apitest.apis.impl;

import com.qapitol.jsw.apitest.apis.RequestApi;
import com.qapitol.jsw.apitest.pojos.order.Request.ActivityScheduleFinalDump;
import com.qapitol.jsw.apitest.pojos.order.Request.CreateActivitySchedule;
import com.qapitol.jsw.apitest.pojos.order.Request.Login;
import com.qapitol.jsw.apitest.pojos.order.Response.ActivityScheduleFinalDumpResponse;
import com.qapitol.jsw.apitest.pojos.order.Response.CreateActivityScheduleResp;
import com.qapitol.jsw.apitest.pojos.order.Response.LoginResponse;
import com.qapitol.sauron.data.Data;
import org.testng.Assert;

import java.io.IOException;
import java.util.List;

public class ApiMethod extends Baseimpl {


        public void createActivityScheduleDump() throws IOException {

            log.info("Calling Create Activity API");
            CreateActivitySchedule requestPayload = getPayloadJsonFileAsPOJO((String) Data.get().get("CREATE_ACTIVITY_SCHEDULE"), CreateActivitySchedule.class);

            RequestApi requestApi = rdashUrl().create(RequestApi.class);
            List<CreateActivityScheduleResp> response = requestApi.createActivityScheduleAPI( requestPayload);
            Assert.assertNotNull(response);
            System.out.printf("Response list Size: "+response.size());
            //Assert.assertEquals(response.size(), (Integer) Data.get().get("projectCount"));
            for (int i=0; i<response.size(); i++){
                Assert.assertNotNull(response.get(i).getJobId());
                Assert.assertNotNull(response.get(i).getProjectName());
            }


        }

        public void Activity_schedule_final_dump() throws IOException {

            ActivityScheduleFinalDump activityRequest = getPayloadJsonFileAsPOJO((String) Data.get().get("Activity_Schedule_Final_Dump_API"), ActivityScheduleFinalDump.class);
            System.out.println("Loaded payload path: " + Data.get().get("Activity_Schedule_Final_Dump_API"));
            RequestApi activityRequestAPI = rdashUrl().create(RequestApi.class);
            List<ActivityScheduleFinalDumpResponse> response = activityRequestAPI.ActivityScheduleFinalDumpAPI(activityRequest);
            Assert.assertNotNull(response);
            System.out.println("Response list Size: " + response.size());


        }



    public LoginResponse LoginApi(String loginPayload) throws IOException {
        log.info("Calling Login API");
        Login loginRequest = getPayloadJsonFileAsPOJO((String) Data.get().get("Login"), Login.class);
        RequestApi loginrequestApi = Loginurl().create(RequestApi.class);
        LoginResponse response = loginrequestApi.LoginAPI(loginRequest);
        System.out.println(response.getResult());
        Assert.assertNotNull(response);
        System.out.println(response.getRequestId());
        Assert.assertTrue(response.getData().matches("\\d{4}"), "OTP should be 4 digits");

        return response;

    }

}

