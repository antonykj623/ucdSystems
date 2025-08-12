package in.centroid.employeeworkmanagement.preferencehelper;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes8.dex */
public class PreferenceHelper {
    Context context;
    SharedPreferences sharedPreferences;

    public PreferenceHelper(Context context) {
        this.context = context;
        this.sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
    }

    public void putIntData(String key, int data) {
        this.sharedPreferences.edit().putInt(key, data).commit();
    }

    public Integer getIntData(String key) {
        return Integer.valueOf(this.sharedPreferences.getInt(key, 0));
    }

    public void putData(String key, String data) {
        this.sharedPreferences.edit().putString(key, data).commit();
    }

    public String getData(String key) {
        return this.sharedPreferences.getString(key, "");
    }

    public void putBooleanData(String key, boolean data) {
        this.sharedPreferences.edit().putBoolean(key, data).commit();
    }

    public boolean getBoolData(String key) {
        return this.sharedPreferences.getBoolean(key, false);
    }

    public void clearData() {
        this.sharedPreferences.edit().clear().commit();
    }
}