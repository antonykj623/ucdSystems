package in.centroid.employeeworkmanagement.web;

import in.centroid.employeeworkmanagement.constants.Utils;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* loaded from: classes7.dex */
public class RetrofitClient {
    private static RetrofitClient instance = null;
    public static Api myApi;

    private RetrofitClient() {
        OkHttpClient okHttpClient = new OkHttpClient();
        Retrofit retrofit = new Retrofit.Builder().baseUrl(Utils.baseurl).addConverterFactory(GsonConverterFactory.create()).client(okHttpClient).build();
        myApi = (Api) retrofit.create(Api.class);
    }

    public Api getMyApi() {
        return myApi;
    }

    public static RetrofitClient getInstance() {
        RetrofitClient retrofitClient = new RetrofitClient();
        instance = retrofitClient;
        return retrofitClient;
    }
}