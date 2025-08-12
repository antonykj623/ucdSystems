package in.centroid.employeeworkmanagement.domain.amc;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public class Data {

    @SerializedName("amc_date")
    @Expose
    private String amcDate;

    @SerializedName("amc_next_date")
    @Expose
    private String amcNextDate;

    @SerializedName("create_at")
    @Expose
    private String createAt;

    @SerializedName("createdby")
    @Expose
    private Integer createdby;

    @SerializedName("employee_id")
    @Expose
    private Object employeeId;

    @SerializedName("finished_at")
    @Expose
    private Object finishedAt;

    @SerializedName("id")
    @Expose
    private Integer id;

    @SerializedName("iscompleted")
    @Expose
    private Integer iscompleted;

    @SerializedName("notification_send_date")
    @Expose
    private String notificationSendDate;

    @SerializedName("project_id")
    @Expose
    private Integer projectId;

    @SerializedName("so_id")
    @Expose
    private Integer soId;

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

    public Integer getSoId() {
        return this.soId;
    }

    public void setSoId(Integer soId) {
        this.soId = soId;
    }

    public Integer getProjectId() {
        return this.projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public Object getEmployeeId() {
        return this.employeeId;
    }

    public void setEmployeeId(Object employeeId) {
        this.employeeId = employeeId;
    }

    public String getAmcDate() {
        return this.amcDate;
    }

    public void setAmcDate(String amcDate) {
        this.amcDate = amcDate;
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

    public String getNotificationSendDate() {
        return this.notificationSendDate;
    }

    public void setNotificationSendDate(String notificationSendDate) {
        this.notificationSendDate = notificationSendDate;
    }

    public String getAmcNextDate() {
        return this.amcNextDate;
    }

    public void setAmcNextDate(String amcNextDate) {
        this.amcNextDate = amcNextDate;
    }

    public Integer getCreatedby() {
        return this.createdby;
    }

    public void setCreatedby(Integer createdby) {
        this.createdby = createdby;
    }

    public String getCreateAt() {
        return this.createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
}