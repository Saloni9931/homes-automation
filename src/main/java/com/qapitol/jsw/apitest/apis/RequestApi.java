package com.qapitol.jsw.apitest.apis;

import com.qapitol.jsw.apitest.pojos.order.Request.ActivityScheduleFinalDump;
import com.qapitol.jsw.apitest.pojos.order.Request.CreateActivitySchedule;
import com.qapitol.jsw.apitest.pojos.order.Request.Login;
import com.qapitol.jsw.apitest.pojos.order.Response.ActivityScheduleFinalDumpResponse;
import com.qapitol.jsw.apitest.pojos.order.Response.CreateActivityScheduleResp;
import com.qapitol.jsw.apitest.pojos.order.Response.LoginResponse;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;

import java.util.List;

import static javax.ws.rs.core.MediaType.APPLICATION_JSON;

@Consumes(APPLICATION_JSON)
public interface RequestApi {

    @POST
    @Path("webhook/activity_schedule_summary_final_dump")
    @Produces(APPLICATION_JSON)
    List<CreateActivityScheduleResp> createActivityScheduleAPI (CreateActivitySchedule test);


    @POST
    @Path("/webhook/activity_schedule_final_dump")
   @Produces(APPLICATION_JSON)
    List<ActivityScheduleFinalDumpResponse> ActivityScheduleFinalDumpAPI (ActivityScheduleFinalDump test);

    @POST
    @Path("/homes-service/v1/login/generate")
    @Produces(APPLICATION_JSON)
    LoginResponse LoginAPI (Login test);

}


