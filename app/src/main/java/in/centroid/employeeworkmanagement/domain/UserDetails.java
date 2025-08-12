package in.centroid.employeeworkmanagement.domain;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public class UserDetails {

    @SerializedName("details")
    @Expose
    private Details details = null;

    @SerializedName("message")
    @Expose
    private String message = "";

    public Details getDetails() {
        return this.details;
    }

    public void setDetails(Details details) {
        this.details = details;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}