package in.centroid.employeeworkmanagement.domain.reports;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes14.dex */
public class Datum {

    @SerializedName("projectdetails")
    @Expose
    private List<Projectdetail> projectdetails;

    @SerializedName("report")
    @Expose
    private Report report;

    public Report getReport() {
        return this.report;
    }

    public void setReport(Report report) {
        this.report = report;
    }

    public List<Projectdetail> getProjectdetails() {
        return this.projectdetails;
    }

    public void setProjectdetails(List<Projectdetail> projectdetails) {
        this.projectdetails = projectdetails;
    }
}