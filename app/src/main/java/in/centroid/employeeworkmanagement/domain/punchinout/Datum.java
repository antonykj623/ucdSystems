package in.centroid.employeeworkmanagement.domain.punchinout;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes3.dex */
public class Datum {

    @SerializedName("created_at")
    @Expose
    private String createdAt;

    @SerializedName("created_by")
    @Expose
    private Integer createdBy;

    @SerializedName("employee_id")
    @Expose
    private Integer employeeId;

    @SerializedName("id")
    @Expose
    private Integer id;

    @SerializedName("in_time")
    @Expose
    private String inTime;

    @SerializedName("location")
    @Expose
    private String location;

    @SerializedName("out_time")
    @Expose
    private String outTime;

    @SerializedName("typed_location")
    @Expose
    private String typed_location;

    @SerializedName("updated_at")
    @Expose
    private String updatedAt;

    public String getTyped_location() {
        return this.typed_location;
    }

    public void setTyped_location(String typed_location) {
        this.typed_location = typed_location;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getEmployeeId() {
        return this.employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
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

    public String getInTime() {
        return this.inTime;
    }

    public void setInTime(String inTime) {
        this.inTime = inTime;
    }

    public String getOutTime() {
        return this.outTime;
    }

    public void setOutTime(String outTime) {
        this.outTime = outTime;
    }

    public Integer getCreatedBy() {
        return this.createdBy;
    }

    public void setCreatedBy(Integer createdBy) {
        this.createdBy = createdBy;
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}