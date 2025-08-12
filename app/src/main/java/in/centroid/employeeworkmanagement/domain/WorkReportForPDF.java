package in.centroid.employeeworkmanagement.domain;

import android.graphics.Bitmap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class WorkReportForPDF implements Serializable {
    String workid = "0";
    String Description = "";
    String Location = "";
    String Customer = "";
    String nextppm = "";
    String startdate = "";
    String enddate = "";
    String comments = "";
    List<in.centroid.employeeworkmanagement.domain.workparts.Datum> workparts = new ArrayList();
    String reportdata = "";
    Bitmap reportbmp = null;
    List<in.centroid.employeeworkmanagement.domain.systems.Datum> data1 = new ArrayList();
    List<in.centroid.employeeworkmanagement.domain.jobtypes.Datum> data2 = new ArrayList();
    String customername = "";
    String customermobile = "";
    Bitmap customersignature = null;
    String ucdstaffname = "";
    String ucdmobile = "";
    Bitmap ucdsignature = null;
    boolean ispartsused = false;
    Bitmap reportimage = null;
    Bitmap cbimage = null;
    Bitmap systemdetailsimage = null;
    Bitmap jobtype = null;
    String fileformat = "";

    public List<in.centroid.employeeworkmanagement.domain.jobtypes.Datum> getData2() {
        return this.data2;
    }

    public void setData2(List<in.centroid.employeeworkmanagement.domain.jobtypes.Datum> data2) {
        this.data2 = data2;
    }

    public Bitmap getJobtype() {
        return this.jobtype;
    }

    public void setJobtype(Bitmap jobtype) {
        this.jobtype = jobtype;
    }

    public String getFileformat() {
        return this.fileformat;
    }

    public void setFileformat(String fileformat) {
        this.fileformat = fileformat;
    }

    public Bitmap getSystemdetailsimage() {
        return this.systemdetailsimage;
    }

    public void setSystemdetailsimage(Bitmap systemdetailsimage) {
        this.systemdetailsimage = systemdetailsimage;
    }

    public Bitmap getCbimage() {
        return this.cbimage;
    }

    public void setCbimage(Bitmap cbimage) {
        this.cbimage = cbimage;
    }

    public Bitmap getReportimage() {
        return this.reportimage;
    }

    public void setReportimage(Bitmap reportimage) {
        this.reportimage = reportimage;
    }

    public boolean isIspartsused() {
        return this.ispartsused;
    }

    public void setIspartsused(boolean ispartsused) {
        this.ispartsused = ispartsused;
    }

    public String getComments() {
        return this.comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getWorkid() {
        return this.workid;
    }

    public void setWorkid(String workid) {
        this.workid = workid;
    }

    public String getDescription() {
        return this.Description;
    }

    public void setDescription(String description) {
        this.Description = description;
    }

    public String getLocation() {
        return this.Location;
    }

    public void setLocation(String location) {
        this.Location = location;
    }

    public String getCustomer() {
        return this.Customer;
    }

    public void setCustomer(String customer) {
        this.Customer = customer;
    }

    public String getNextppm() {
        return this.nextppm;
    }

    public void setNextppm(String nextppm) {
        this.nextppm = nextppm;
    }

    public String getStartdate() {
        return this.startdate;
    }

    public void setStartdate(String startdate) {
        this.startdate = startdate;
    }

    public String getEnddate() {
        return this.enddate;
    }

    public void setEnddate(String enddate) {
        this.enddate = enddate;
    }

    public List<in.centroid.employeeworkmanagement.domain.workparts.Datum> getWorkparts() {
        return this.workparts;
    }

    public void setWorkparts(List<in.centroid.employeeworkmanagement.domain.workparts.Datum> workparts) {
        this.workparts = workparts;
    }

    public String getReportdata() {
        return this.reportdata;
    }

    public void setReportdata(String reportdata) {
        this.reportdata = reportdata;
    }

    public Bitmap getReportbmp() {
        return this.reportbmp;
    }

    public void setReportbmp(Bitmap reportbmp) {
        this.reportbmp = reportbmp;
    }

    public List<in.centroid.employeeworkmanagement.domain.systems.Datum> getData1() {
        return this.data1;
    }

    public void setData1(List<in.centroid.employeeworkmanagement.domain.systems.Datum> data1) {
        this.data1 = data1;
    }

    public String getCustomername() {
        return this.customername;
    }

    public void setCustomername(String customername) {
        this.customername = customername;
    }

    public String getCustomermobile() {
        return this.customermobile;
    }

    public void setCustomermobile(String customermobile) {
        this.customermobile = customermobile;
    }

    public Bitmap getCustomersignature() {
        return this.customersignature;
    }

    public void setCustomersignature(Bitmap customersignature) {
        this.customersignature = customersignature;
    }

    public String getUcdstaffname() {
        return this.ucdstaffname;
    }

    public void setUcdstaffname(String ucdstaffname) {
        this.ucdstaffname = ucdstaffname;
    }

    public String getUcdmobile() {
        return this.ucdmobile;
    }

    public void setUcdmobile(String ucdmobile) {
        this.ucdmobile = ucdmobile;
    }

    public Bitmap getUcdsignature() {
        return this.ucdsignature;
    }

    public void setUcdsignature(Bitmap ucdsignature) {
        this.ucdsignature = ucdsignature;
    }
}