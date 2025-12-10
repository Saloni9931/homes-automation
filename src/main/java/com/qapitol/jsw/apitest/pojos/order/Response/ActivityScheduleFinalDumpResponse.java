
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
    "slack",
    "progress_percentage",
    "dependency_lag",
    "project_name",
    "projected_start_date",
    "dependency_activity",
    "activity",
    "updated_at",
    "actual_duration",
    "status",
    "job_id",
    "dependency_type",
    "projected_end_date",
    "actual_start_date",
    "planned_start_date",
    "wbs",
    "planned_duration",
    "assignee",
    "actual_end_date",
    "organization",
    "planned_end_date"
})
@Generated("jsonschema2pojo")
public class ActivityScheduleFinalDumpResponse {

    @JsonProperty("slack")
    private Integer slack;
    @JsonProperty("progress_percentage")
    private Integer progressPercentage;
    @JsonProperty("dependency_lag")
    private Object dependencyLag;
    @JsonProperty("project_name")
    private String projectName;
    @JsonProperty("projected_start_date")
    private String projectedStartDate;
    @JsonProperty("dependency_activity")
    private Object dependencyActivity;
    @JsonProperty("activity")
    private String activity;
    @JsonProperty("updated_at")
    private String updatedAt;
    @JsonProperty("actual_duration")
    private Integer actualDuration;
    @JsonProperty("status")
    private String status;
    @JsonProperty("job_id")
    private String jobId;
    @JsonProperty("dependency_type")
    private Object dependencyType;
    @JsonProperty("projected_end_date")
    private String projectedEndDate;
    @JsonProperty("actual_start_date")
    private String actualStartDate;
    @JsonProperty("planned_start_date")
    private String plannedStartDate;
    @JsonProperty("wbs")
    private String wbs;
    @JsonProperty("planned_duration")
    private Integer plannedDuration;
    @JsonProperty("assignee")
    private String assignee;
    @JsonProperty("actual_end_date")
    private String actualEndDate;
    @JsonProperty("organization")
    private Object organization;
    @JsonProperty("planned_end_date")
    private String plannedEndDate;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("slack")
    public Integer getSlack() {
        return slack;
    }

    @JsonProperty("slack")
    public void setSlack(Integer slack) {
        this.slack = slack;
    }

    @JsonProperty("progress_percentage")
    public Integer getProgressPercentage() {
        return progressPercentage;
    }

    @JsonProperty("progress_percentage")
    public void setProgressPercentage(Integer progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    @JsonProperty("dependency_lag")
    public Object getDependencyLag() {
        return dependencyLag;
    }

    @JsonProperty("dependency_lag")
    public void setDependencyLag(Object dependencyLag) {
        this.dependencyLag = dependencyLag;
    }

    @JsonProperty("project_name")
    public String getProjectName() {
        return projectName;
    }

    @JsonProperty("project_name")
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    @JsonProperty("projected_start_date")
    public String getProjectedStartDate() {
        return projectedStartDate;
    }

    @JsonProperty("projected_start_date")
    public void setProjectedStartDate(String projectedStartDate) {
        this.projectedStartDate = projectedStartDate;
    }

    @JsonProperty("dependency_activity")
    public Object getDependencyActivity() {
        return dependencyActivity;
    }

    @JsonProperty("dependency_activity")
    public void setDependencyActivity(Object dependencyActivity) {
        this.dependencyActivity = dependencyActivity;
    }

    @JsonProperty("activity")
    public String getActivity() {
        return activity;
    }

    @JsonProperty("activity")
    public void setActivity(String activity) {
        this.activity = activity;
    }

    @JsonProperty("updated_at")
    public String getUpdatedAt() {
        return updatedAt;
    }

    @JsonProperty("updated_at")
    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    @JsonProperty("actual_duration")
    public Integer getActualDuration() {
        return actualDuration;
    }

    @JsonProperty("actual_duration")
    public void setActualDuration(Integer actualDuration) {
        this.actualDuration = actualDuration;
    }

    @JsonProperty("status")
    public String getStatus() {
        return status;
    }

    @JsonProperty("status")
    public void setStatus(String status) {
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

    @JsonProperty("dependency_type")
    public Object getDependencyType() {
        return dependencyType;
    }

    @JsonProperty("dependency_type")
    public void setDependencyType(Object dependencyType) {
        this.dependencyType = dependencyType;
    }

    @JsonProperty("projected_end_date")
    public String getProjectedEndDate() {
        return projectedEndDate;
    }

    @JsonProperty("projected_end_date")
    public void setProjectedEndDate(String projectedEndDate) {
        this.projectedEndDate = projectedEndDate;
    }

    @JsonProperty("actual_start_date")
    public String getActualStartDate() {
        return actualStartDate;
    }

    @JsonProperty("actual_start_date")
    public void setActualStartDate(String actualStartDate) {
        this.actualStartDate = actualStartDate;
    }

    @JsonProperty("planned_start_date")
    public String getPlannedStartDate() {
        return plannedStartDate;
    }

    @JsonProperty("planned_start_date")
    public void setPlannedStartDate(String plannedStartDate) {
        this.plannedStartDate = plannedStartDate;
    }

    @JsonProperty("wbs")
    public String getWbs() {
        return wbs;
    }

    @JsonProperty("wbs")
    public void setWbs(String wbs) {
        this.wbs = wbs;
    }

    @JsonProperty("planned_duration")
    public Integer getPlannedDuration() {
        return plannedDuration;
    }

    @JsonProperty("planned_duration")
    public void setPlannedDuration(Integer plannedDuration) {
        this.plannedDuration = plannedDuration;
    }

    @JsonProperty("assignee")
    public String getAssignee() {
        return assignee;
    }

    @JsonProperty("assignee")
    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    @JsonProperty("actual_end_date")
    public String getActualEndDate() {
        return actualEndDate;
    }

    @JsonProperty("actual_end_date")
    public void setActualEndDate(String actualEndDate) {
        this.actualEndDate = actualEndDate;
    }

    @JsonProperty("organization")
    public Object getOrganization() {
        return organization;
    }

    @JsonProperty("organization")
    public void setOrganization(Object organization) {
        this.organization = organization;
    }

    @JsonProperty("planned_end_date")
    public String getPlannedEndDate() {
        return plannedEndDate;
    }

    @JsonProperty("planned_end_date")
    public void setPlannedEndDate(String plannedEndDate) {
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
        sb.append(ActivityScheduleFinalDumpResponse.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("slack");
        sb.append('=');
        sb.append(((this.slack == null)?"<null>":this.slack));
        sb.append(',');
        sb.append("progressPercentage");
        sb.append('=');
        sb.append(((this.progressPercentage == null)?"<null>":this.progressPercentage));
        sb.append(',');
        sb.append("dependencyLag");
        sb.append('=');
        sb.append(((this.dependencyLag == null)?"<null>":this.dependencyLag));
        sb.append(',');
        sb.append("projectName");
        sb.append('=');
        sb.append(((this.projectName == null)?"<null>":this.projectName));
        sb.append(',');
        sb.append("projectedStartDate");
        sb.append('=');
        sb.append(((this.projectedStartDate == null)?"<null>":this.projectedStartDate));
        sb.append(',');
        sb.append("dependencyActivity");
        sb.append('=');
        sb.append(((this.dependencyActivity == null)?"<null>":this.dependencyActivity));
        sb.append(',');
        sb.append("activity");
        sb.append('=');
        sb.append(((this.activity == null)?"<null>":this.activity));
        sb.append(',');
        sb.append("updatedAt");
        sb.append('=');
        sb.append(((this.updatedAt == null)?"<null>":this.updatedAt));
        sb.append(',');
        sb.append("actualDuration");
        sb.append('=');
        sb.append(((this.actualDuration == null)?"<null>":this.actualDuration));
        sb.append(',');
        sb.append("status");
        sb.append('=');
        sb.append(((this.status == null)?"<null>":this.status));
        sb.append(',');
        sb.append("jobId");
        sb.append('=');
        sb.append(((this.jobId == null)?"<null>":this.jobId));
        sb.append(',');
        sb.append("dependencyType");
        sb.append('=');
        sb.append(((this.dependencyType == null)?"<null>":this.dependencyType));
        sb.append(',');
        sb.append("projectedEndDate");
        sb.append('=');
        sb.append(((this.projectedEndDate == null)?"<null>":this.projectedEndDate));
        sb.append(',');
        sb.append("actualStartDate");
        sb.append('=');
        sb.append(((this.actualStartDate == null)?"<null>":this.actualStartDate));
        sb.append(',');
        sb.append("plannedStartDate");
        sb.append('=');
        sb.append(((this.plannedStartDate == null)?"<null>":this.plannedStartDate));
        sb.append(',');
        sb.append("wbs");
        sb.append('=');
        sb.append(((this.wbs == null)?"<null>":this.wbs));
        sb.append(',');
        sb.append("plannedDuration");
        sb.append('=');
        sb.append(((this.plannedDuration == null)?"<null>":this.plannedDuration));
        sb.append(',');
        sb.append("assignee");
        sb.append('=');
        sb.append(((this.assignee == null)?"<null>":this.assignee));
        sb.append(',');
        sb.append("actualEndDate");
        sb.append('=');
        sb.append(((this.actualEndDate == null)?"<null>":this.actualEndDate));
        sb.append(',');
        sb.append("organization");
        sb.append('=');
        sb.append(((this.organization == null)?"<null>":this.organization));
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
        result = ((result* 31)+((this.actualEndDate == null)? 0 :this.actualEndDate.hashCode()));
        result = ((result* 31)+((this.dependencyActivity == null)? 0 :this.dependencyActivity.hashCode()));
        result = ((result* 31)+((this.activity == null)? 0 :this.activity.hashCode()));
        result = ((result* 31)+((this.actualDuration == null)? 0 :this.actualDuration.hashCode()));
        result = ((result* 31)+((this.wbs == null)? 0 :this.wbs.hashCode()));
        result = ((result* 31)+((this.projectedEndDate == null)? 0 :this.projectedEndDate.hashCode()));
        result = ((result* 31)+((this.plannedEndDate == null)? 0 :this.plannedEndDate.hashCode()));
        result = ((result* 31)+((this.jobId == null)? 0 :this.jobId.hashCode()));
        result = ((result* 31)+((this.dependencyType == null)? 0 :this.dependencyType.hashCode()));
        result = ((result* 31)+((this.plannedStartDate == null)? 0 :this.plannedStartDate.hashCode()));
        result = ((result* 31)+((this.slack == null)? 0 :this.slack.hashCode()));
        result = ((result* 31)+((this.organization == null)? 0 :this.organization.hashCode()));
        result = ((result* 31)+((this.dependencyLag == null)? 0 :this.dependencyLag.hashCode()));
        result = ((result* 31)+((this.actualStartDate == null)? 0 :this.actualStartDate.hashCode()));
        result = ((result* 31)+((this.progressPercentage == null)? 0 :this.progressPercentage.hashCode()));
        result = ((result* 31)+((this.plannedDuration == null)? 0 :this.plannedDuration.hashCode()));
        result = ((result* 31)+((this.assignee == null)? 0 :this.assignee.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.projectName == null)? 0 :this.projectName.hashCode()));
        result = ((result* 31)+((this.projectedStartDate == null)? 0 :this.projectedStartDate.hashCode()));
        result = ((result* 31)+((this.updatedAt == null)? 0 :this.updatedAt.hashCode()));
        result = ((result* 31)+((this.status == null)? 0 :this.status.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof ActivityScheduleFinalDumpResponse) == false) {
            return false;
        }
        ActivityScheduleFinalDumpResponse rhs = ((ActivityScheduleFinalDumpResponse) other);
        return (((((((((((((((((((((((this.actualEndDate == rhs.actualEndDate)||((this.actualEndDate!= null)&&this.actualEndDate.equals(rhs.actualEndDate)))&&((this.dependencyActivity == rhs.dependencyActivity)||((this.dependencyActivity!= null)&&this.dependencyActivity.equals(rhs.dependencyActivity))))&&((this.activity == rhs.activity)||((this.activity!= null)&&this.activity.equals(rhs.activity))))&&((this.actualDuration == rhs.actualDuration)||((this.actualDuration!= null)&&this.actualDuration.equals(rhs.actualDuration))))&&((this.wbs == rhs.wbs)||((this.wbs!= null)&&this.wbs.equals(rhs.wbs))))&&((this.projectedEndDate == rhs.projectedEndDate)||((this.projectedEndDate!= null)&&this.projectedEndDate.equals(rhs.projectedEndDate))))&&((this.plannedEndDate == rhs.plannedEndDate)||((this.plannedEndDate!= null)&&this.plannedEndDate.equals(rhs.plannedEndDate))))&&((this.jobId == rhs.jobId)||((this.jobId!= null)&&this.jobId.equals(rhs.jobId))))&&((this.dependencyType == rhs.dependencyType)||((this.dependencyType!= null)&&this.dependencyType.equals(rhs.dependencyType))))&&((this.plannedStartDate == rhs.plannedStartDate)||((this.plannedStartDate!= null)&&this.plannedStartDate.equals(rhs.plannedStartDate))))&&((this.slack == rhs.slack)||((this.slack!= null)&&this.slack.equals(rhs.slack))))&&((this.organization == rhs.organization)||((this.organization!= null)&&this.organization.equals(rhs.organization))))&&((this.dependencyLag == rhs.dependencyLag)||((this.dependencyLag!= null)&&this.dependencyLag.equals(rhs.dependencyLag))))&&((this.actualStartDate == rhs.actualStartDate)||((this.actualStartDate!= null)&&this.actualStartDate.equals(rhs.actualStartDate))))&&((this.progressPercentage == rhs.progressPercentage)||((this.progressPercentage!= null)&&this.progressPercentage.equals(rhs.progressPercentage))))&&((this.plannedDuration == rhs.plannedDuration)||((this.plannedDuration!= null)&&this.plannedDuration.equals(rhs.plannedDuration))))&&((this.assignee == rhs.assignee)||((this.assignee!= null)&&this.assignee.equals(rhs.assignee))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.projectName == rhs.projectName)||((this.projectName!= null)&&this.projectName.equals(rhs.projectName))))&&((this.projectedStartDate == rhs.projectedStartDate)||((this.projectedStartDate!= null)&&this.projectedStartDate.equals(rhs.projectedStartDate))))&&((this.updatedAt == rhs.updatedAt)||((this.updatedAt!= null)&&this.updatedAt.equals(rhs.updatedAt))))&&((this.status == rhs.status)||((this.status!= null)&&this.status.equals(rhs.status))));
    }

}
