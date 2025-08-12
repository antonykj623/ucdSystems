package in.centroid.employeeworkmanagement.domain.quotes;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes11.dex */
public class Datum {

    @SerializedName("created_at")
    @Expose
    private String createdAt;

    @SerializedName("createdby")
    @Expose
    private Integer createdby;

    @SerializedName("currency")
    @Expose
    private String currency;

    @SerializedName("customer_id")
    @Expose
    private Integer customerId;

    @SerializedName("project_id")
    @Expose
    private Integer projectId;

    @SerializedName("quote")
    @Expose
    private Integer quote;

    @SerializedName("quote_date")
    @Expose
    private String quoteDate;

    @SerializedName("quote_number")
    @Expose
    private String quoteNumber;

    @SerializedName("quote_price")
    @Expose
    private String quotePrice;

    @SerializedName("reff")
    @Expose
    private String reff;

    @SerializedName("remarks")
    @Expose
    private Object remarks;

    @SerializedName("scope")
    @Expose
    private String scope;

    @SerializedName("signatireid2")
    @Expose
    private Integer signatireid2;

    @SerializedName("signatureId1")
    @Expose
    private Integer signatureId1;

    @SerializedName("subject")
    @Expose
    private String subject;

    @SerializedName("id")
    @Expose
    private Integer id = 0;

    @SerializedName("lpostatus")
    @Expose
    private Integer lpostatus = 0;

    @SerializedName("updated_at")
    @Expose
    private String updatedAt = "";

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCustomerId() {
        return this.customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public Integer getProjectId() {
        return this.projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public String getSubject() {
        return this.subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getScope() {
        return this.scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getReff() {
        return this.reff;
    }

    public void setReff(String reff) {
        this.reff = reff;
    }

    public Integer getSignatureId1() {
        return this.signatureId1;
    }

    public void setSignatureId1(Integer signatureId1) {
        this.signatureId1 = signatureId1;
    }

    public Integer getQuote() {
        return this.quote;
    }

    public void setQuote(Integer quote) {
        this.quote = quote;
    }

    public String getQuoteNumber() {
        return this.quoteNumber;
    }

    public void setQuoteNumber(String quoteNumber) {
        this.quoteNumber = quoteNumber;
    }

    public String getQuoteDate() {
        return this.quoteDate;
    }

    public void setQuoteDate(String quoteDate) {
        this.quoteDate = quoteDate;
    }

    public String getQuotePrice() {
        return this.quotePrice;
    }

    public void setQuotePrice(String quotePrice) {
        this.quotePrice = quotePrice;
    }

    public String getCurrency() {
        return this.currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getCreatedby() {
        return this.createdby;
    }

    public void setCreatedby(Integer createdby) {
        this.createdby = createdby;
    }

    public Integer getSignatireid2() {
        return this.signatireid2;
    }

    public void setSignatireid2(Integer signatireid2) {
        this.signatireid2 = signatireid2;
    }

    public Object getRemarks() {
        return this.remarks;
    }

    public void setRemarks(Object remarks) {
        this.remarks = remarks;
    }

    public Integer getLpostatus() {
        return this.lpostatus;
    }

    public void setLpostatus(Integer lpostatus) {
        this.lpostatus = lpostatus;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
}