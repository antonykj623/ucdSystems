package in.centroid.employeeworkmanagement.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.domain.UserDetails;
import in.centroid.employeeworkmanagement.domain.customer.CustomerStatus;
import in.centroid.employeeworkmanagement.domain.customer.Datum;
import in.centroid.employeeworkmanagement.domain.projects.AddedWorks;
import in.centroid.employeeworkmanagement.domain.reports.ReportStatus;
import in.centroid.employeeworkmanagement.preferencehelper.PreferenceHelper;
import in.centroid.employeeworkmanagement.ui.MainActivity;
import in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity;
import in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity;
import in.centroid.employeeworkmanagement.ui.dialogs.SmallViews;
import in.centroid.employeeworkmanagement.web.CommonApiClient;
import in.centroid.employeeworkmanagement.web.ResponseListener;
import in.centroid.employeeworkmanagement.web.RetrofitClient;
import java.util.Collections;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes7.dex */
public class MainPagerAdapter extends PagerAdapter {
    Context context;
    int from = 0;
    String[] arr = {"Assigned Works", "Finished Works", "Reports", "Snagging Report"};

    public MainPagerAdapter(Context context) {
        this.context = context;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.arr.length;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object o) {
        return o == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        View view = null;
        if (position == 0) {
            view = LayoutInflater.from(this.context).inflate(R.layout.layout_mainpager, container, false);
            RecyclerView recycler = (RecyclerView) view.findViewById(R.id.recycler);
            TextView txtnodata = (TextView) view.findViewById(R.id.txtnodata);
            getProjects(recycler, txtnodata);
        } else if (position == 1) {
            view = LayoutInflater.from(this.context).inflate(R.layout.layout_mainpager, container, false);
            RecyclerView recycler2 = (RecyclerView) view.findViewById(R.id.recycler);
            TextView txtnodata2 = (TextView) view.findViewById(R.id.txtnodata);
            getFinishedWorks(recycler2, txtnodata2);
        } else if (position == 2) {
            view = LayoutInflater.from(this.context).inflate(R.layout.layout_mainreports, container, false);
            final RecyclerView recycler3 = (RecyclerView) view.findViewById(R.id.recycler);
            RadioButton surveyreport = (RadioButton) view.findViewById(R.id.surveyreport);
            RadioButton maintanacereport = (RadioButton) view.findViewById(R.id.maintanacereport);
            surveyreport.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.centroid.employeeworkmanagement.adapter.MainPagerAdapter.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked) {
                        MainPagerAdapter.this.getReports("2", recycler3);
                    }
                }
            });
            maintanacereport.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.centroid.employeeworkmanagement.adapter.MainPagerAdapter.2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked) {
                        MainPagerAdapter.this.getReports("1", recycler3);
                    }
                }
            });
            getReports("2", recycler3);
        } else if (position == 3) {
            View view2 = LayoutInflater.from(this.context).inflate(R.layout.layout_mainwork, container, false);
            final EditText edtwork = (EditText) view2.findViewById(R.id.edtwork);
            final EditText edtlocation = (EditText) view2.findViewById(R.id.edtlocation);
            final EditText edtDescription = (EditText) view2.findViewById(R.id.edtDescription);
            Button btnsubmit = (Button) view2.findViewById(R.id.btnsubmit);
            final Spinner spcustomer = (Spinner) view2.findViewById(R.id.spcustomer);
            RetrofitClient retrofitClient = RetrofitClient.getInstance();
            Call<JsonObject> call = retrofitClient.getMyApi().getAllCustomerList();
            new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.adapter.MainPagerAdapter.3
                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                public void onSuccess(String msg, int code) {
                    try {
                        CustomerStatus workPartsStatus = (CustomerStatus) new GsonBuilder().create().fromJson(msg, CustomerStatus.class);
                        if (workPartsStatus.getStatus().equalsIgnoreCase("1") && workPartsStatus.getData().size() > 0) {
                            CustomerListAdapter customerListAdapter = new CustomerListAdapter(MainPagerAdapter.this.context, workPartsStatus.getData());
                            spcustomer.setAdapter((SpinnerAdapter) customerListAdapter);
                        }
                    } catch (Exception e) {
                    }
                }

                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                public void onFailure(String msg, int code) {
                }
            }).submitRequest();
            btnsubmit.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.MainPagerAdapter.4
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (!edtwork.getText().toString().equalsIgnoreCase("")) {
                        if (!edtlocation.getText().toString().equalsIgnoreCase("")) {
                            if (!edtlocation.getText().toString().equalsIgnoreCase("")) {
                                MainPagerAdapter.this.showConfirmAlert((Datum) spcustomer.getSelectedItem(), edtlocation.getText().toString(), edtwork.getText().toString(), edtDescription.getText().toString());
                                return;
                            } else {
                                SmallViews.showAlertWithSingle(MainPagerAdapter.this.context, "Enter description", null);
                                return;
                            }
                        }
                        SmallViews.showAlertWithSingle(MainPagerAdapter.this.context, "Enter location", null);
                        return;
                    }
                    SmallViews.showAlertWithSingle(MainPagerAdapter.this.context, "Enter work", null);
                }
            });
            view = view2;
        }
        container.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        return this.arr[position];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showConfirmAlert(final Datum dt1, final String location, final String name, final String description) {
        final CharSequence[] choice = {"By Choose photo from gallery", "By typing text"};
        AlertDialog.Builder alert = new AlertDialog.Builder(this.context);
        alert.setTitle("Report type");
        alert.setSingleChoiceItems(choice, -1, new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.MainPagerAdapter.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                CharSequence[] charSequenceArr = choice;
                if (charSequenceArr[which] == "By Choose photo from gallery") {
                    MainPagerAdapter.this.from = 1;
                } else if (charSequenceArr[which] == "By typing text") {
                    MainPagerAdapter.this.from = 2;
                }
            }
        });
        alert.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.MainPagerAdapter.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (MainPagerAdapter.this.from == 0) {
                    SmallViews.showAlertWithSingle(MainPagerAdapter.this.context, "Select one choice", null);
                    return;
                }
                if (MainPagerAdapter.this.from == 1) {
                    in.centroid.employeeworkmanagement.domain.projects.Datum d = new in.centroid.employeeworkmanagement.domain.projects.Datum();
                    d.setCustomerId(dt1.getId());
                    d.setLocationDetails(location);
                    d.setProjectName(name);
                    d.setCustomerId(dt1.getId());
                    d.setDescription(description);
                    Intent i = new Intent(MainPagerAdapter.this.context, (Class<?>) MaintananceReportByImageActivity.class);
                    i.putExtra("id", "0");
                    i.putExtra("data", d);
                    i.putExtra("worktype", "2");
                    i.putExtra("fromanother", "0");
                    i.putExtra("customerid", dt1.getId() + "");
                    MainPagerAdapter.this.context.startActivity(i);
                    return;
                }
                if (MainPagerAdapter.this.from == 2) {
                    Intent i2 = new Intent(MainPagerAdapter.this.context, (Class<?>) SnagReportDetailsActivity.class);
                    if (MainActivity.systemDetails != null) {
                        i2.putExtra("systemdetails", MainActivity.systemDetails);
                    }
                    i2.putExtra("location", location);
                    i2.putExtra("project", name);
                    i2.putExtra("workid", "0");
                    i2.putExtra("customerid", dt1.getId() + "");
                    i2.putExtra("description", description);
                    MainPagerAdapter.this.context.startActivity(i2);
                }
            }
        });
        alert.show();
    }

    public void getReports(String type, final RecyclerView recyclerView) {
        String data = new PreferenceHelper(this.context).getData(Utils.PreferenceKeys.userkey);
        UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getReportByType(type, userDetails.getDetails().getEmployeeId() + "", "0");
        call.enqueue(new Callback<JsonObject>() { // from class: in.centroid.employeeworkmanagement.adapter.MainPagerAdapter.7
            @Override // retrofit2.Callback
            public void onResponse(Call<JsonObject> call2, Response<JsonObject> response) {
                try {
                    ReportStatus reportStatus = (ReportStatus) new GsonBuilder().create().fromJson((JsonElement) response.body(), ReportStatus.class);
                    if (reportStatus.getStatus().equalsIgnoreCase("1")) {
                        List<in.centroid.employeeworkmanagement.domain.reports.Datum> dt = reportStatus.getData();
                        Collections.reverse(dt);
                        recyclerView.setLayoutManager(new LinearLayoutManager(MainPagerAdapter.this.context));
                        recyclerView.setAdapter(new ReportListAdapter(MainPagerAdapter.this.context, dt));
                    } else {
                        recyclerView.setVisibility(8);
                        SmallViews.showSnackBar("No Reports found", MainPagerAdapter.this.context);
                    }
                } catch (Exception e) {
                    SmallViews.showSnackBar("Something went wrong", MainPagerAdapter.this.context);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<JsonObject> call2, Throwable throwable) {
                SmallViews.showSnackBar("No Reports found", MainPagerAdapter.this.context);
            }
        });
    }

    public void getFinishedWorks(final RecyclerView recycler, final TextView txt) {
        String data = new PreferenceHelper(this.context).getData(Utils.PreferenceKeys.userkey);
        UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getcompletedprojects(userDetails.getDetails().getEmployeeId() + "");
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.adapter.MainPagerAdapter.8
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    Log.e("TAAG", msg);
                    AddedWorks works = (AddedWorks) new GsonBuilder().create().fromJson(msg, AddedWorks.class);
                    if (works.getStatus().equals("1")) {
                        recycler.setVisibility(0);
                        txt.setVisibility(8);
                        recycler.setLayoutManager(new LinearLayoutManager(MainPagerAdapter.this.context));
                        recycler.setAdapter(new FinishedWorksAdapter(MainPagerAdapter.this.context, works.getData()));
                    } else {
                        recycler.setVisibility(8);
                        txt.setVisibility(0);
                    }
                } catch (Exception e) {
                    recycler.setVisibility(8);
                    txt.setVisibility(0);
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                recycler.setVisibility(8);
                txt.setVisibility(0);
            }
        }).submitRequest();
    }

    public void getProjects(final RecyclerView recycler, final TextView txt) {
        String data = new PreferenceHelper(this.context).getData(Utils.PreferenceKeys.userkey);
        UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getProjects(userDetails.getDetails().getEmployeeId() + "");
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.adapter.MainPagerAdapter.9
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    Log.e("TAAG", msg);
                    AddedWorks works = (AddedWorks) new GsonBuilder().create().fromJson(msg, AddedWorks.class);
                    if (works.getStatus().equals("1")) {
                        recycler.setVisibility(0);
                        txt.setVisibility(8);
                        recycler.setLayoutManager(new LinearLayoutManager(MainPagerAdapter.this.context));
                        recycler.setAdapter(new FinishedWorksAdapter(MainPagerAdapter.this.context, works.getData()));
                    } else {
                        recycler.setVisibility(8);
                        txt.setVisibility(0);
                    }
                } catch (Exception e) {
                    recycler.setVisibility(8);
                    txt.setVisibility(0);
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                recycler.setVisibility(8);
                txt.setVisibility(0);
            }
        }).submitRequest();
    }
}