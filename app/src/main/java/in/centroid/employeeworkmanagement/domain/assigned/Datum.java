package in.centroid.employeeworkmanagement.domain.assigned;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public class Datum {

    @SerializedName("created_at")
    @Expose
    private String createdAt;

    @SerializedName("createdby")
    @Expose
    private Integer createdby;

    @SerializedName("employee_id")
    @Expose
    private Integer employeeId;

    @SerializedName("finished_at")
    @Expose
    private Object finishedAt;

    @SerializedName("id")
    @Expose
    private Integer id;

    @SerializedName("iscompleted")
    @Expose
    private Integer iscompleted;

    @SerializedName("project_id")
    @Expose
    private Integer projectId;

    @SerializedName("started_at")
    @Expose
    private Object startedAt;

    @SerializedName("updated_at")
    @Expose
    private String updatedAt;

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getProjectId() {
        return this.projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public Integer getEmployeeId() {
        return this.employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getIscompleted() {
        return this.iscompleted;
    }

    public void setIscompleted(Integer iscompleted) {
        this.iscompleted = iscompleted;
    }

    public Object getStartedAt() {
        return this.startedAt;
    }

    public void setStartedAt(Object startedAt) {
        this.startedAt = startedAt;
    }

    public Object getFinishedAt() {
        return this.finishedAt;
    }

    public void setFinishedAt(Object finishedAt) {
        this.finishedAt = finishedAt;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Integer getCreatedby() {
        return this.createdby;
    }

    public void setCreatedby(Integer createdby) {
        this.createdby = createdby;
    }
}