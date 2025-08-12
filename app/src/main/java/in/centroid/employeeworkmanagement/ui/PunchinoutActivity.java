package in.centroid.employeeworkmanagement.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.os.LocaleListCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.adapter.PunchinoutAdapter;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.domain.UserDetails;
import in.centroid.employeeworkmanagement.domain.punchinout.Datum;
import in.centroid.employeeworkmanagement.domain.punchinout.Punchinout;
import in.centroid.employeeworkmanagement.preferencehelper.PreferenceHelper;
import in.centroid.employeeworkmanagement.ui.dialogs.SmallViews;
import in.centroid.employeeworkmanagement.ui.progress.ProgressFragment;
import in.centroid.employeeworkmanagement.web.CommonApiClient;
import in.centroid.employeeworkmanagement.web.ResponseListener;
import in.centroid.employeeworkmanagement.web.RetrofitClient;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import retrofit2.Call;

/* loaded from: classes9.dex */
public class PunchinoutActivity extends AppCompatActivity implements LocationListener {
    ImageView imgadd;
    ImageView imgback;
    ProgressFragment progressFragment;
    RecyclerView recycler;
    String puncin = "";
    String punchout = "";
    boolean isShowpunchin = false;
    LocationManager manager = null;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_punchinout);
      //  getSupportActionBar().hide();
        this.imgadd = (ImageView) findViewById(R.id.imgadd);
        this.imgback = (ImageView) findViewById(R.id.imgback);
        this.recycler = (RecyclerView) findViewById(R.id.recycler);
        this.imgadd.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                PunchinoutActivity punchinoutActivity = PunchinoutActivity.this;
                punchinoutActivity.manager = (LocationManager) punchinoutActivity.getSystemService(Context.LOCATION_SERVICE);
                if (!PunchinoutActivity.this.manager.isProviderEnabled("gps")) {
                    PunchinoutActivity.this.buildAlertMessageNoGps();
                    return;
                }
                if (ContextCompat.checkSelfPermission(PunchinoutActivity.this, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    if (ContextCompat.checkSelfPermission(PunchinoutActivity.this, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        boolean hasGps = PunchinoutActivity.this.manager.isProviderEnabled("gps");
                        boolean hasNetwork = PunchinoutActivity.this.manager.isProviderEnabled("network");
                        if (hasGps) {
                            PunchinoutActivity.this.isShowpunchin = false;
                            PunchinoutActivity.this.progressFragment = null;
                            PunchinoutActivity.this.progressFragment = new ProgressFragment();
                            PunchinoutActivity.this.progressFragment.show(PunchinoutActivity.this.getSupportFragmentManager(), "");
                            PunchinoutActivity.this.manager.requestLocationUpdates("gps", 3000L, 0.0f, PunchinoutActivity.this);

                         //   progressFragment.show(getSupportFragmentManager(), "progress");

// Dismiss after 10 seconds (10000 milliseconds)
                            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                progressFragment.dismiss();
                                isShowpunchin = true;
                                showPuncinoutDialogbox(null, "");
                            }, 10000);





                            return;
                        }
                        if (hasNetwork) {
                            PunchinoutActivity.this.isShowpunchin = false;
                            PunchinoutActivity.this.progressFragment = null;
                            PunchinoutActivity.this.progressFragment = new ProgressFragment();
                            PunchinoutActivity.this.progressFragment.show(PunchinoutActivity.this.getSupportFragmentManager(), "");
                            PunchinoutActivity.this.manager.requestLocationUpdates("gps", 3000L, 0.0f, PunchinoutActivity.this);

                          //  progressFragment.show(getSupportFragmentManager(), "progress");

// Dismiss after 10 seconds (10000 milliseconds)
                            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                progressFragment.dismiss();
                                isShowpunchin = true;
                                showPuncinoutDialogbox(null, "");
                            }, 10000);





                            return;
                        }
                        return;
                    }
                    ActivityCompat.requestPermissions(PunchinoutActivity.this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1);
                    return;
                }
                ActivityCompat.requestPermissions(PunchinoutActivity.this, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, 1);
            }
        });
        this.imgback.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                PunchinoutActivity.this.getOnBackPressedDispatcher().onBackPressed();
            }
        });
        getTimesheetReports();
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (location != null && !this.isShowpunchin) {
            Geocoder geocoder = new Geocoder(this, Locale.getDefault());
            try {
                List<Address> addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                if (addresses != null && addresses.size() > 0) {
                    String place = "";
                    String address = addresses.get(0).getAddressLine(0);
                    String city = addresses.get(0).getLocality();
                    String state = addresses.get(0).getAdminArea();
                    String country = addresses.get(0).getCountryName();
                    String postalCode = addresses.get(0).getPostalCode();
                    String knownName = addresses.get(0).getFeatureName();
                    if (addresses.get(0).getAddressLine(0) != null) {
                        place = "" + address + ",\n";
                    }
                    if (addresses.get(0).getLocality() != null) {
                        place = place + city + ",\n";
                    }
                    if (addresses.get(0).getAdminArea() != null) {
                        place = place + state + ",\n";
                    }
                    if (addresses.get(0).getCountryName() != null) {
                        place = place + country + ",\n";
                    }
                    if (addresses.get(0).getPostalCode() != null) {
                        place = place + postalCode + ",\n";
                    }
                    if (addresses.get(0).getFeatureName() != null) {
                        place = place + knownName + ",\n";
                    }
//                    ProgressFragment progressFragment = this.progressFragment;
//                    if (progressFragment != null && progressFragment.isVisible()) {
//                        this.progressFragment.dismiss();
//                    }

                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(List<Location> locations) {
        super.onLocalesChanged(LocaleListCompat.wrap(locations));
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String provider) {
        LocationListener.super.onProviderEnabled(provider);
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String provider) {
        LocationListener.super.onProviderDisabled(provider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildAlertMessageNoGps() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Your GPS seems to be disabled, do you want to enable it?").setCancelable(false).setPositiveButton("Yes", new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int id) {
                PunchinoutActivity.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            }
        }).setNegativeButton("No", new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int id) {
                dialog.cancel();
            }
        });
        AlertDialog alert = builder.create();
        alert.show();
    }

    public void getTimesheetReports() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        String data = new PreferenceHelper(this).getData(Utils.PreferenceKeys.userkey);
        UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
        Call<JsonObject> call = retrofitClient.getMyApi().getTimesheetdetails(userDetails.getDetails().getEmployeeId() + "");
        new CommonApiClient(true, call, false, this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.5
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    Punchinout punchinout = (Punchinout) new GsonBuilder().create().fromJson(msg, Punchinout.class);
                    if (punchinout.getStatus().equalsIgnoreCase("1")) {
                        List<Datum> d = punchinout.getData();
                        PunchinoutAdapter punchinoutAdapter = new PunchinoutAdapter(PunchinoutActivity.this, d);
                        PunchinoutActivity.this.recycler.setLayoutManager(new LinearLayoutManager(PunchinoutActivity.this));
                        PunchinoutActivity.this.recycler.setAdapter(punchinoutAdapter);
                    } else {
                        SmallViews.showAlertWithSingle(PunchinoutActivity.this, "No data found", null);
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(PunchinoutActivity.this, msg, null);
            }
        }).submitRequest();
    }

    public void showPuncinoutDialogbox(final Datum datum, final String placename) {
        this.puncin = "";
        this.punchout = "";
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int height = displayMetrics.heightPixels;
        int width = displayMetrics.widthPixels;
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.layout_puncinout);
        dialog.setTitle("Punch in/out");
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        int b = (int) (height / 1.3d);
        final TextView txtpunchin = (TextView) dialog.findViewById(R.id.txtpunchin);
        final TextView txtpunchout = (TextView) dialog.findViewById(R.id.txtpunchout);
        TextView txtlocation = (TextView) dialog.findViewById(R.id.txtlocation);
        final EditText edtsite = (EditText) dialog.findViewById(R.id.edtsite);
        txtlocation.setText(placename);
        ImageView imgpclose = (ImageView) dialog.findViewById(R.id.imgpclose);
        Switch swpunchout = (Switch) dialog.findViewById(R.id.swpunchout);
        Switch swpunchin = (Switch) dialog.findViewById(R.id.swpunchin);
        Button btnSubmit = (Button) dialog.findViewById(R.id.btnSubmit);
        swpunchin.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    Calendar mcurrentTime = Calendar.getInstance();
                    int hour = mcurrentTime.get(11);
                    int minute = mcurrentTime.get(12);
                    Datum datum2 = datum;
                    if (datum2 != null) {
                        if (datum2.getInTime() != null) {
                            PunchinoutActivity.this.puncin = datum.getInTime();
                            txtpunchin.setText(PunchinoutActivity.this.puncin);
                        } else {
                            PunchinoutActivity.this.puncin = hour + ":" + minute + ":00";
                            txtpunchin.setText(PunchinoutActivity.this.puncin);
                        }
                    } else {
                        PunchinoutActivity.this.puncin = hour + ":" + minute + ":00";
                        txtpunchin.setText(PunchinoutActivity.this.puncin);
                    }
                    if (!edtsite.getText().toString().equalsIgnoreCase("")) {
                        if (!PunchinoutActivity.this.puncin.isEmpty() || !PunchinoutActivity.this.punchout.isEmpty()) {
                            if (datum == null) {
                                if (PunchinoutActivity.this.manager != null) {
                                    PunchinoutActivity.this.manager.removeUpdates(PunchinoutActivity.this);
                                }
                                RetrofitClient retrofitClient = RetrofitClient.getInstance();
                                String data = new PreferenceHelper(PunchinoutActivity.this).getData(Utils.PreferenceKeys.userkey);
                                UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
//                                placename=edtsite.getText().toString();
                                Call<JsonObject> call = retrofitClient.getMyApi().addTime(edtsite.getText().toString(), userDetails.getDetails().getEmployeeId() + "", PunchinoutActivity.this.puncin, PunchinoutActivity.this.punchout, edtsite.getText().toString());
                                new CommonApiClient(true, call, false, PunchinoutActivity.this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.6.1
                                    @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                    public void onSuccess(String msg, int code) {
                                        try {
                                            JSONObject jsonObject = new JSONObject(msg);
                                            if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                                dialog.dismiss();
                                                SmallViews.showSnackBar(jsonObject.getString("message"), PunchinoutActivity.this);
                                                PunchinoutActivity.this.getTimesheetReports();
                                            }
                                        } catch (Exception e) {
                                        }
                                    }

                                    @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                    public void onFailure(String msg, int code) {
                                        SmallViews.showAlertWithSingle(PunchinoutActivity.this, msg, null);
                                    }
                                }).submitRequest();
                                return;
                            }
                            RetrofitClient retrofitClient2 = RetrofitClient.getInstance();
                            String data2 = new PreferenceHelper(PunchinoutActivity.this).getData(Utils.PreferenceKeys.userkey);
                            UserDetails userDetails2 = (UserDetails) new GsonBuilder().create().fromJson(data2, UserDetails.class);
                            Call<JsonObject> call2 = retrofitClient2.getMyApi().updateTime(edtsite.getText().toString(), userDetails2.getDetails().getEmployeeId() + "", PunchinoutActivity.this.puncin, PunchinoutActivity.this.punchout, datum.getId() + "", placename);
                            new CommonApiClient(true, call2, false, PunchinoutActivity.this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.6.2
                                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                public void onSuccess(String msg, int code) {
                                    try {
                                        JSONObject jsonObject = new JSONObject(msg);
                                        if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                            dialog.dismiss();
                                            SmallViews.showSnackBar(jsonObject.getString("message"), PunchinoutActivity.this);
                                            PunchinoutActivity.this.getTimesheetReports();
                                        }
                                    } catch (Exception e) {
                                    }
                                }

                                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                public void onFailure(String msg, int code) {
                                    SmallViews.showAlertWithSingle(PunchinoutActivity.this, msg, null);
                                }
                            }).submitRequest();
                            return;
                        }
                        SmallViews.showAlertWithSingle(PunchinoutActivity.this, "Select punch in or punch out time", null);
                        return;
                    }
                    SmallViews.showAlertWithSingle(PunchinoutActivity.this, "Enter site name", null);
                    return;
                }
                PunchinoutActivity.this.puncin = "";
                txtpunchin.setText("");
            }
        });
        swpunchout.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    Calendar mcurrentTime = Calendar.getInstance();
                    int hour = mcurrentTime.get(11);
                    int minute = mcurrentTime.get(12);
                    Datum datum2 = datum;
                    if (datum2 != null) {
                        if (datum2.getOutTime() != null) {
                            PunchinoutActivity.this.punchout = datum.getOutTime();
                            txtpunchout.setText(PunchinoutActivity.this.punchout);
                        } else {
                            PunchinoutActivity.this.punchout = hour + ":" + minute + ":00";
                            txtpunchout.setText(PunchinoutActivity.this.punchout);
                        }
                    } else {
                        PunchinoutActivity.this.punchout = hour + ":" + minute + ":00";
                        txtpunchout.setText(PunchinoutActivity.this.punchout);
                    }
                    if (!edtsite.getText().toString().equalsIgnoreCase("")) {
                        if (!PunchinoutActivity.this.puncin.isEmpty() || !PunchinoutActivity.this.punchout.isEmpty()) {
                            if (datum == null) {
                                if (PunchinoutActivity.this.manager != null) {
                                    PunchinoutActivity.this.manager.removeUpdates(PunchinoutActivity.this);
                                }
                                RetrofitClient retrofitClient = RetrofitClient.getInstance();
                                String data = new PreferenceHelper(PunchinoutActivity.this).getData(Utils.PreferenceKeys.userkey);
                                UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
                                Call<JsonObject> call = retrofitClient.getMyApi().addTime(edtsite.getText().toString(), userDetails.getDetails().getEmployeeId() + "", PunchinoutActivity.this.puncin, PunchinoutActivity.this.punchout, edtsite.getText().toString());
                                new CommonApiClient(true, call, false, PunchinoutActivity.this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.7.1
                                    @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                    public void onSuccess(String msg, int code) {
                                        try {
                                            JSONObject jsonObject = new JSONObject(msg);
                                            if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                                dialog.dismiss();
                                                SmallViews.showSnackBar(jsonObject.getString("message"), PunchinoutActivity.this);
                                                PunchinoutActivity.this.getTimesheetReports();
                                            }
                                        } catch (Exception e) {
                                        }
                                    }

                                    @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                    public void onFailure(String msg, int code) {
                                        SmallViews.showAlertWithSingle(PunchinoutActivity.this, msg, null);
                                    }
                                }).submitRequest();
                                return;
                            }
                            RetrofitClient retrofitClient2 = RetrofitClient.getInstance();
                            String data2 = new PreferenceHelper(PunchinoutActivity.this).getData(Utils.PreferenceKeys.userkey);
                            UserDetails userDetails2 = (UserDetails) new GsonBuilder().create().fromJson(data2, UserDetails.class);
                            Call<JsonObject> call2 = retrofitClient2.getMyApi().updateTime(edtsite.getText().toString(), userDetails2.getDetails().getEmployeeId() + "", PunchinoutActivity.this.puncin, PunchinoutActivity.this.punchout, datum.getId() + "", placename);
                            new CommonApiClient(true, call2, false, PunchinoutActivity.this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.7.2
                                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                public void onSuccess(String msg, int code) {
                                    try {
                                        JSONObject jsonObject = new JSONObject(msg);
                                        if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                            dialog.dismiss();
                                            SmallViews.showSnackBar(jsonObject.getString("message"), PunchinoutActivity.this);
                                            PunchinoutActivity.this.getTimesheetReports();
                                        }
                                    } catch (Exception e) {
                                    }
                                }

                                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                public void onFailure(String msg, int code) {
                                    SmallViews.showAlertWithSingle(PunchinoutActivity.this, msg, null);
                                }
                            }).submitRequest();
                            return;
                        }
                        SmallViews.showAlertWithSingle(PunchinoutActivity.this, "Select punch in or punch out time", null);
                        return;
                    }
                    SmallViews.showAlertWithSingle(PunchinoutActivity.this, "Enter site name", null);
                    return;
                }
                PunchinoutActivity.this.punchout = "";
                txtpunchout.setText("");
            }
        });
        imgpclose.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                PunchinoutActivity.this.isShowpunchin = false;
                PunchinoutActivity.this.progressFragment = null;
                if (PunchinoutActivity.this.manager != null) {
                    PunchinoutActivity.this.manager.removeUpdates(PunchinoutActivity.this);
                }
                dialog.dismiss();
            }
        });
        if (datum != null) {
            txtpunchin.setText(datum.getInTime());
            if (datum.getInTime() != null) {
                String inTime = datum.getInTime();
                this.puncin = inTime;
                txtpunchin.setText(inTime);
            } else {
                this.puncin = "";
            }
            if (datum.getOutTime() != null) {
                String outTime = datum.getOutTime();
                this.punchout = outTime;
                txtpunchout.setText(outTime);
            } else {
                this.punchout = "";
            }
            txtpunchout.setText(datum.getOutTime());
            if (datum.getOutTime() != null) {
                swpunchout.setChecked(true);
            }
            if (datum.getInTime() != null) {
                swpunchin.setChecked(true);
            }
        }
        btnSubmit.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (!edtsite.getText().toString().equalsIgnoreCase("")) {
                    if (!PunchinoutActivity.this.puncin.isEmpty() || !PunchinoutActivity.this.punchout.isEmpty()) {
                        if (datum == null) {
                            if (PunchinoutActivity.this.manager != null) {
                                PunchinoutActivity.this.manager.removeUpdates(PunchinoutActivity.this);
                            }
                            RetrofitClient retrofitClient = RetrofitClient.getInstance();
                            String data = new PreferenceHelper(PunchinoutActivity.this).getData(Utils.PreferenceKeys.userkey);
                            UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
                            Call<JsonObject> call = retrofitClient.getMyApi().addTime(edtsite.getText().toString(), userDetails.getDetails().getEmployeeId() + "", PunchinoutActivity.this.puncin, PunchinoutActivity.this.punchout, edtsite.getText().toString());
                            new CommonApiClient(true, call, false, PunchinoutActivity.this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.9.1
                                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                public void onSuccess(String msg, int code) {
                                    try {
                                        JSONObject jsonObject = new JSONObject(msg);
                                        if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                            dialog.dismiss();
                                            SmallViews.showSnackBar(jsonObject.getString("message"), PunchinoutActivity.this);
                                            PunchinoutActivity.this.getTimesheetReports();
                                        }
                                    } catch (Exception e) {
                                    }
                                }

                                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                                public void onFailure(String msg, int code) {
                                    SmallViews.showAlertWithSingle(PunchinoutActivity.this, msg, null);
                                }
                            }).submitRequest();
                            return;
                        }
                        RetrofitClient retrofitClient2 = RetrofitClient.getInstance();
                        String data2 = new PreferenceHelper(PunchinoutActivity.this).getData(Utils.PreferenceKeys.userkey);
                        UserDetails userDetails2 = (UserDetails) new GsonBuilder().create().fromJson(data2, UserDetails.class);
                        Call<JsonObject> call2 = retrofitClient2.getMyApi().updateTime(edtsite.getText().toString(), userDetails2.getDetails().getEmployeeId() + "", PunchinoutActivity.this.puncin, PunchinoutActivity.this.punchout, datum.getId() + "", placename);
                        new CommonApiClient(true, call2, false, PunchinoutActivity.this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.PunchinoutActivity.9.2
                            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                            public void onSuccess(String msg, int code) {
                                try {
                                    JSONObject jsonObject = new JSONObject(msg);
                                    if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                        dialog.dismiss();
                                        SmallViews.showSnackBar(jsonObject.getString("message"), PunchinoutActivity.this);
                                        PunchinoutActivity.this.getTimesheetReports();
                                    }
                                } catch (Exception e) {
                                }
                            }

                            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                            public void onFailure(String msg, int code) {
                                SmallViews.showAlertWithSingle(PunchinoutActivity.this, msg, null);
                            }
                        }).submitRequest();
                        return;
                    }
                    SmallViews.showAlertWithSingle(PunchinoutActivity.this, "Select punch in or punch out time", null);
                    return;
                }
                SmallViews.showAlertWithSingle(PunchinoutActivity.this, "Enter site name", null);
            }
        });
        dialog.getWindow().setLayout(width - 50, b);
        dialog.show();
    }
}