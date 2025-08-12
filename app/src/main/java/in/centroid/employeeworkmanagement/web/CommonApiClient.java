package in.centroid.employeeworkmanagement.web;

import android.content.Context;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.JsonObject;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.ui.progress.ProgressFragment;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes7.dex */
public class CommonApiClient {
    Call<JsonObject> call;
    Context context;
    boolean isNeedProgressDialog;
    boolean isNeedToSaveDB;
    ProgressFragment progressFragment;
    ResponseListener responseListener;

    public CommonApiClient(boolean isNeedProgressDialog, Call<JsonObject> call, boolean isNeedToSaveDB, Context context, ResponseListener responseListener) {
        this.isNeedProgressDialog = false;
        this.isNeedToSaveDB = false;
        this.isNeedProgressDialog = isNeedProgressDialog;
        this.call = call;
        this.isNeedToSaveDB = isNeedToSaveDB;
        this.context = context;
        this.responseListener = responseListener;
    }

    public void submitRequest() {
        if (this.isNeedProgressDialog) {
            ProgressFragment progressFragment = new ProgressFragment();
            this.progressFragment = progressFragment;
            progressFragment.show(((AppCompatActivity) this.context).getSupportFragmentManager(), "uhiu");
        }
        Log.e("Current url", this.call.request().url().toString());
        this.call.enqueue(new Callback<JsonObject>() { // from class: in.centroid.employeeworkmanagement.web.CommonApiClient.1
            @Override // retrofit2.Callback
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (CommonApiClient.this.progressFragment != null) {
                    CommonApiClient.this.progressFragment.dismiss();
                }
                switch (response.code()) {
                    case 200:
                        if (CommonApiClient.this.responseListener != null) {
                            CommonApiClient.this.responseListener.onSuccess(response.body().toString(), response.code());
                            break;
                        }
                        break;
                    case 201:
                        if (CommonApiClient.this.responseListener != null) {
                            CommonApiClient.this.responseListener.onSuccess(response.body().toString(), response.code());
                            break;
                        }
                        break;
                    case Utils.ResponseStatus.badrequest /* 400 */:
                        if (CommonApiClient.this.responseListener != null) {
                            CommonApiClient.this.responseListener.onFailure("Something went wrong", response.code());
                            break;
                        }
                        break;
                    case 401:
                        if (CommonApiClient.this.responseListener != null) {
                            CommonApiClient.this.responseListener.onFailure("Unauthorized user", response.code());
                            break;
                        }
                        break;
                    case Utils.ResponseStatus.notfound /* 404 */:
                        if (CommonApiClient.this.responseListener != null) {
                            CommonApiClient.this.responseListener.onFailure("Something went wrong.Request not found", response.code());
                            break;
                        }
                        break;
                    case Utils.ResponseStatus.servererror /* 500 */:
                        if (CommonApiClient.this.responseListener != null) {
                            CommonApiClient.this.responseListener.onFailure("Server Error", response.code());
                            break;
                        }
                        break;
                    case 503:
                        if (CommonApiClient.this.responseListener != null) {
                            CommonApiClient.this.responseListener.onFailure("Server maintanance is ongoing.Please wait....", response.code());
                            break;
                        }
                        break;
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if (CommonApiClient.this.progressFragment != null) {
                    CommonApiClient.this.progressFragment.dismiss();
                }
                if (CommonApiClient.this.responseListener != null) {
                    CommonApiClient.this.responseListener.onFailure(t.toString(), Utils.ResponseStatus.badrequest);
                }
            }
        });
    }
}