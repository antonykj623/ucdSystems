package in.centroid.employeeworkmanagement.domain.reports;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;

/* loaded from: classes14.dex */
public class Projectdetail {

    @SerializedName("created_at")
    @Expose
    private String createdAt;

    @SerializedName("createdby")
    @Expose
    private Integer createdby;

    @SerializedName("customer_id")
    @Expose
    private Integer customerId;

    @SerializedName(DublinCoreProperties.DESCRIPTION)
    @Expose
    private String description;

    @SerializedName("id")
    @Expose
    private Integer id;

    @SerializedName("location_details")
    @Expose
    private String locationDetails;

    @SerializedName("masterjob_id")
    @Expose
    private Integer masterjobId;

    @SerializedName("project_name")
    @Expose
    private String projectName;

    @SerializedName("updated_at")
    @Expose
    private String updatedAt;

    @SerializedName("workmode_id")
    @Expose
    private Integer workmodeId;

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProjectName() {
        return this.projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Integer getMasterjobId() {
        return this.masterjobId;
    }

    public void setMasterjobId(Integer masterjobId) {
        this.masterjobId = masterjobId;
    }

    public Integer getWorkmodeId() {
        return this.workmodeId;
    }

    public void setWorkmodeId(Integer workmodeId) {
        this.workmodeId = workmodeId;
    }

    public Integer getCustomerId() {
        return this.customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocationDetails() {
        return this.locationDetails;
    }

    public void setLocationDetails(String locationDetails) {
        this.locationDetails = locationDetails;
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