package in.centroid.employeeworkmanagement.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class SurveyReportData {
    String location;
    Map<String, List<SurveyReport>> map = new HashMap();
    String sitename;
    String work;

    public String getWork() {
        return this.work;
    }

    public void setWork(String work) {
        this.work = work;
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSitename() {
        return this.sitename;
    }

    public void setSitename(String sitename) {
        this.sitename = sitename;
    }

    public Map<String, List<SurveyReport>> getMap() {
        return this.map;
    }

    public void setMap(Map<String, List<SurveyReport>> map) {
        this.map = map;
    }
}