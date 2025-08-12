package in.centroid.employeeworkmanagement.web;

import com.google.gson.JsonObject;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import in.centroid.employeeworkmanagement.data.LoginPostData;
import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;

/* loaded from: classes7.dex */
public interface Api {
    @POST("addProjectEquipments/{description}/{qty}/{isUsed}/{projectid}")
    Call<JsonObject> addProjectEquipments(@Path(DublinCoreProperties.DESCRIPTION) String str, @Path("qty") String str2, @Path("isUsed") String str3, @Path("projectid") String str4);

    @POST("addProjectReport/{id}/{filepath}/{Report_type}/{customerid}/{employeeid}/{description}")
    Call<JsonObject> addProjectReport(@Path("id") String str, @Path("filepath") String str2, @Path("Report_type") String str3, @Path("customerid") String str4, @Path("employeeid") String str5,@Path("description")String description);

    @FormUrlEncoded
    @POST("addTime")
    Call<JsonObject> addTime(@Field("typed_location") String str, @Field("employee_id") String str2, @Field("in_time") String str3, @Field("out_time") String str4, @Field("location") String str5);

    @POST("deleteProjectEquipments/{id}")
    Call<JsonObject> deleteProjectEquipments(@Path("id") String str);

    @GET("getAllCustomerList")
    Call<JsonObject> getAllCustomerList();

    @GET("getAllMasterJOB")
    Call<JsonObject> getAllMasterJOB();

    @GET("getAllSystemDetails")
    Call<JsonObject> getAllSystemDetails();

    @GET("getAmcDateByProjectID/{id}")
    Call<JsonObject> getAmcDateByProjectID(@Path("id") String str);

    @GET("assignedprojects/{id}")
    Call<JsonObject> getAssignedProjects(@Path("id") String str);

    @GET("getAssignedProjectsBYid/{id}")
    Call<JsonObject> getAssignedProjectsBYid(@Path("id") String str);

    @GET("getCustomerDetailsByID/{id}")
    Call<JsonObject> getCustomerDetailsByID(@Path("id") String str);

    @GET("getProjectDetailsByID/{id}")
    Call<JsonObject> getProjectDetailsByID(@Path("id") String str);

    @GET("getProjectEquipments/{id}")
    Call<JsonObject> getProjectEquipments(@Path("id") String str);

    @GET("getProjects/{id}")
    Call<JsonObject> getProjects(@Path("id") String str);

    @GET("getQuoteBYProjectsbyID/{id}")
    Call<JsonObject> getQuoteBYProjectsbyID(@Path("id") String str);

    @GET("getReportByType/{type}/{customerid}/{workid}")
    Call<JsonObject> getReportByType(@Path(DublinCoreProperties.TYPE) String str, @Path("customerid") String str2, @Path("workid") String str3);

    @GET("getTimesheetdetails/{employeeid}")
    Call<JsonObject> getTimesheetdetails(@Path("employeeid") String str);

    @GET("completedprojects/{id}")
    Call<JsonObject> getcompletedprojects(@Path("id") String str);

    @POST("loginapp")
    Call<JsonObject> login(@Body LoginPostData loginPostData);

    @GET("updateAmcFinishDateProjectID/{id}")
    Call<JsonObject> updateAmcFinishDateProjectID(@Path("id") String str);

    @GET("updateAmcStartDateProjectID/{id}")
    Call<JsonObject> updateAmcStartDateProjectID(@Path("id") String str);

    @GET("updateAssignedFinishDateProjectID/{id}")
    Call<JsonObject> updateAssignedFinishDateProjectID(@Path("id") String str);

    @GET("updateAssignedstartDateProjectID/{id}")
    Call<JsonObject> updateAssignedstartDateProjectID(@Path("id") String str);

    @POST("updateProjectEquipments/{id}/{name}/{qty}/{isused}")
    Call<JsonObject> updateProjectEquipments(@Path("id") String str, @Path("name") String str2, @Path("qty") String str3, @Path("isused") String str4);

    @FormUrlEncoded
    @POST("updateTime/{id}")
    Call<JsonObject> updateTime(@Field("typed_location") String str, @Field("employee_id") String str2, @Field("in_time") String str3, @Field("out_time") String str4, @Path("id") String str5, @Field("location") String str6);

    @POST("uploadFile")
    @Multipart
    Call<JsonObject> uploadFile(@Part MultipartBody.Part part);
}