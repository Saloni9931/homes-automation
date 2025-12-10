package com.qapitol.jsw.apitest.pojos.order.Response;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "completion_percentage",
        "project_name",
        "total_activities",
        "completed",
        "updated_at",
        "status",
        "job_id",
        "projected_end_date",
        "in_progress",
        "not_started",
        "planned_end_date"
})
@Generated("jsonschema2pojo")
public class CreateActivityScheduleResp {

    @JsonProperty("completion_percentage")
    private Object completionPercentage;
    @JsonProperty("project_name")
    private String projectName;
    @JsonProperty("total_activities")
    private Integer totalActivities;
    @JsonProperty("completed")
    private Integer completed;
    @JsonProperty("updated_at")
    private String updatedAt;
    @JsonProperty("status")
    private Object status;
    @JsonProperty("job_id")
    private String jobId;
    @JsonProperty("projected_end_date")
    private Object projectedEndDate;
    @JsonProperty("in_progress")
    private Integer inProgress;
    @JsonProperty("not_started")
    private Integer notStarted;
    @JsonProperty("planned_end_date")
    private Object plannedEndDate;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("completion_percentage")
    public Object getCompletionPercentage() {
        return completionPercentage;
    }

    @JsonProperty("completion_percentage")
    public void setCompletionPercentage(Object completionPercentage) {
        this.completionPercentage = completionPercentage;
    }

    @JsonProperty("project_name")
    public String getProjectName() {
        return projectName;
    }

    @JsonProperty("project_name")
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    @JsonProperty("total_activities")
    public Integer getTotalActivities() {
        return totalActivities;
    }

    @JsonProperty("total_activities")
    public void setTotalActivities(Integer totalActivities) {
        this.totalActivities = totalActivities;
    }

    @JsonProperty("completed")
    public Integer getCompleted() {
        return completed;
    }

    @JsonProperty("completed")
    public void setCompleted(Integer completed) {
        this.completed = completed;
    }

    @JsonProperty("updated_at")
    public String getUpdatedAt() {
        return updatedAt;
    }

    @JsonProperty("updated_at")
    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    @JsonProperty("status")
    public Object getStatus() {
        return status;
    }

    @JsonProperty("status")
    public void setStatus(Object status) {
        this.status = status;
    }

    @JsonProperty("job_id")
    public String getJobId() {
        return jobId;
    }

    @JsonProperty("job_id")
    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    @JsonProperty("projected_end_date")
    public Object getProjectedEndDate() {
        return projectedEndDate;
    }

    @JsonProperty("projected_end_date")
    public void setProjectedEndDate(Object projectedEndDate) {
        this.projectedEndDate = projectedEndDate;
    }

    @JsonProperty("in_progress")
    public Integer getInProgress() {
        return inProgress;
    }

    @JsonProperty("in_progress")
    public void setInProgress(Integer inProgress) {
        this.inProgress = inProgress;
    }

    @JsonProperty("not_started")
    public Integer getNotStarted() {
        return notStarted;
    }

    @JsonProperty("not_started")
    public void setNotStarted(Integer notStarted) {
        this.notStarted = notStarted;
    }

    @JsonProperty("planned_end_date")
    public Object getPlannedEndDate() {
        return plannedEndDate;
    }

    @JsonProperty("planned_end_date")
    public void setPlannedEndDate(Object plannedEndDate) {
        this.plannedEndDate = plannedEndDate;
    }

    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(CreateActivityScheduleResp.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("completionPercentage");
        sb.append('=');
        sb.append(((this.completionPercentage == null)?"<null>":this.completionPercentage));
        sb.append(',');
        sb.append("projectName");
        sb.append('=');
        sb.append(((this.projectName == null)?"<null>":this.projectName));
        sb.append(',');
        sb.append("totalActivities");
        sb.append('=');
        sb.append(((this.totalActivities == null)?"<null>":this.totalActivities));
        sb.append(',');
        sb.append("completed");
        sb.append('=');
        sb.append(((this.completed == null)?"<null>":this.completed));
        sb.append(',');
        sb.append("updatedAt");
        sb.append('=');
        sb.append(((this.updatedAt == null)?"<null>":this.updatedAt));
        sb.append(',');
        sb.append("status");
        sb.append('=');
        sb.append(((this.status == null)?"<null>":this.status));
        sb.append(',');
        sb.append("jobId");
        sb.append('=');
        sb.append(((this.jobId == null)?"<null>":this.jobId));
        sb.append(',');
        sb.append("projectedEndDate");
        sb.append('=');
        sb.append(((this.projectedEndDate == null)?"<null>":this.projectedEndDate));
        sb.append(',');
        sb.append("inProgress");
        sb.append('=');
        sb.append(((this.inProgress == null)?"<null>":this.inProgress));
        sb.append(',');
        sb.append("notStarted");
        sb.append('=');
        sb.append(((this.notStarted == null)?"<null>":this.notStarted));
        sb.append(',');
        sb.append("plannedEndDate");
        sb.append('=');
        sb.append(((this.plannedEndDate == null)?"<null>":this.plannedEndDate));
        sb.append(',');
        sb.append("additionalProperties");
        sb.append('=');
        sb.append(((this.additionalProperties == null)?"<null>":this.additionalProperties));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = ((result* 31)+((this.inProgress == null)? 0 :this.inProgress.hashCode()));
        result = ((result* 31)+((this.notStarted == null)? 0 :this.notStarted.hashCode()));
        result = ((result* 31)+((this.completed == null)? 0 :this.completed.hashCode()));
        result = ((result* 31)+((this.projectedEndDate == null)? 0 :this.projectedEndDate.hashCode()));
        result = ((result* 31)+((this.plannedEndDate == null)? 0 :this.plannedEndDate.hashCode()));
        result = ((result* 31)+((this.completionPercentage == null)? 0 :this.completionPercentage.hashCode()));
        result = ((result* 31)+((this.jobId == null)? 0 :this.jobId.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.projectName == null)? 0 :this.projectName.hashCode()));
        result = ((result* 31)+((this.totalActivities == null)? 0 :this.totalActivities.hashCode()));
        result = ((result* 31)+((this.updatedAt == null)? 0 :this.updatedAt.hashCode()));
        result = ((result* 31)+((this.status == null)? 0 :this.status.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof CreateActivityScheduleResp) == false) {
            return false;
        }
        CreateActivityScheduleResp rhs = ((CreateActivityScheduleResp) other);
        return (((((((((((((this.inProgress == rhs.inProgress)||((this.inProgress!= null)&&this.inProgress.equals(rhs.inProgress)))&&((this.notStarted == rhs.notStarted)||((this.notStarted!= null)&&this.notStarted.equals(rhs.notStarted))))&&((this.completed == rhs.completed)||((this.completed!= null)&&this.completed.equals(rhs.completed))))&&((this.projectedEndDate == rhs.projectedEndDate)||((this.projectedEndDate!= null)&&this.projectedEndDate.equals(rhs.projectedEndDate))))&&((this.plannedEndDate == rhs.plannedEndDate)||((this.plannedEndDate!= null)&&this.plannedEndDate.equals(rhs.plannedEndDate))))&&((this.completionPercentage == rhs.completionPercentage)||((this.completionPercentage!= null)&&this.completionPercentage.equals(rhs.completionPercentage))))&&((this.jobId == rhs.jobId)||((this.jobId!= null)&&this.jobId.equals(rhs.jobId))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.projectName == rhs.projectName)||((this.projectName!= null)&&this.projectName.equals(rhs.projectName))))&&((this.totalActivities == rhs.totalActivities)||((this.totalActivities!= null)&&this.totalActivities.equals(rhs.totalActivities))))&&((this.updatedAt == rhs.updatedAt)||((this.updatedAt!= null)&&this.updatedAt.equals(rhs.updatedAt))))&&((this.status == rhs.status)||((this.status!= null)&&this.status.equals(rhs.status))));
    }

}

