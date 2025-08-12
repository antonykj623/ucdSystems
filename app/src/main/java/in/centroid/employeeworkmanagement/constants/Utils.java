package in.centroid.employeeworkmanagement.constants;

import in.centroid.employeeworkmanagement.domain.WorkReportForPDF;

/* loaded from: classes12.dex */
public class Utils {
    public static String baseurl = "https://ucd-ss.com/api/";
    public static WorkReportForPDF workReportForPDF;

    public static class PreferenceKeys {
        public static String userkey = "userkey";
    }

    public static class ResponseStatus {
        public static final int badrequest = 400;
        public static final int created = 201;
        public static final int notfound = 404;
        public static final int ok = 200;
        public static final int servererror = 500;
        public static final int servermaintanace = 503;
        public static final int unauthorize = 401;
    }

    public static String getFileExt(String fileName) {
        return fileName.substring(fileName.lastIndexOf(".") + 1, fileName.length());
    }
}