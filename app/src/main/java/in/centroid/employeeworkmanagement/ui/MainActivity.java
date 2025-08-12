package in.centroid.employeeworkmanagement.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.adapter.CustomerListAdapter;
import in.centroid.employeeworkmanagement.adapter.MainPagerAdapter;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.domain.UserDetails;
import in.centroid.employeeworkmanagement.domain.customer.CustomerStatus;
import in.centroid.employeeworkmanagement.domain.customer.Datum;
import in.centroid.employeeworkmanagement.domain.systems.SystemDetails;
import in.centroid.employeeworkmanagement.preferencehelper.PreferenceHelper;
import in.centroid.employeeworkmanagement.ui.dialogs.SmallViews;
import in.centroid.employeeworkmanagement.web.CommonApiClient;
import in.centroid.employeeworkmanagement.web.ResponseListener;
import in.centroid.employeeworkmanagement.web.RetrofitClient;
import retrofit2.Call;

/* loaded from: classes9.dex */
public class MainActivity extends AppCompatActivity {
    public static SystemDetails systemDetails;
    int from = 0;
    ImageView imgLogout;
    ImageView imgReport;
    ImageView imgperson;
    TabLayout tab_layout;
    TextView txtpunchinout;
    ViewPager view_pager;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
       // getSupportActionBar().hide();
        this.txtpunchinout = (TextView) findViewById(R.id.txtpunchinout);
        this.imgLogout = (ImageView) findViewById(R.id.imgLogout);
        this.imgperson = (ImageView) findViewById(R.id.imgperson);
        this.imgReport = (ImageView) findViewById(R.id.imgReport);
        this.tab_layout = (TabLayout) findViewById(R.id.tab_layout);
        this.view_pager = (ViewPager) findViewById(R.id.view_pager);
        for (int i = 0; i < 4; i++) {
            TabLayout tabLayout = this.tab_layout;
            tabLayout.addTab(tabLayout.newTab());
        }
        this.tab_layout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                MainActivity.this.view_pager.setCurrentItem(tab.getPosition());
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
        this.view_pager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                MainActivity.this.tab_layout.getTabAt(position).select();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }
        });
        this.view_pager.setAdapter(new MainPagerAdapter(this));
        this.tab_layout.setupWithViewPager(this.view_pager);
        this.txtpunchinout.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) PunchinoutActivity.class));
            }
        });
        this.imgReport.setOnClickListener(new AnonymousClass4());
        this.imgperson.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String data = new PreferenceHelper(MainActivity.this).getData(Utils.PreferenceKeys.userkey);
                UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
                DisplayMetrics displayMetrics = new DisplayMetrics();
                MainActivity.this.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int height = displayMetrics.heightPixels;
                int width = displayMetrics.widthPixels;
                Dialog dialog = new Dialog(MainActivity.this);
                dialog.setContentView(R.layout.layout_profile);
                dialog.setTitle("Profile");
                int b = (int) (height / 1.65d);
                TextView txtname = (TextView) dialog.findViewById(R.id.txtname);
                TextView txtemail = (TextView) dialog.findViewById(R.id.txtemail);
                TextView txtempid = (TextView) dialog.findViewById(R.id.txtempid);
                if (userDetails.getDetails() != null) {
                    txtname.setText(userDetails.getDetails().getName());
                    txtemail.setText(userDetails.getDetails().getEmail());
                    txtempid.setText(userDetails.getDetails().getEmployeeId() + "");
                }
                dialog.getWindow().setLayout(width - 50, b);
                dialog.show();
            }
        });
        this.imgLogout.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setMessage("Do you want to logout now ?");
                builder.setCancelable(false);
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.6.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        if (dialogInterface != null) {
                            dialogInterface.dismiss();
                            new PreferenceHelper(MainActivity.this).putData(Utils.PreferenceKeys.userkey, "");
                            System.exit(0);
                        }
                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.6.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        if (dialogInterface != null) {
                            dialogInterface.dismiss();
                        }
                    }
                });
                builder.show();
            }
        });
        getAllSystemDetails();
    }

    /* renamed from: in.centroid.employeeworkmanagement.ui.MainActivity$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            RetrofitClient retrofitClient = RetrofitClient.getInstance();
            Call<JsonObject> call = retrofitClient.getMyApi().getAllCustomerList();
            new CommonApiClient(true, call, false, MainActivity.this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.4.1
                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                public void onSuccess(String msg, int code) {
                    try {
                        CustomerStatus workPartsStatus = (CustomerStatus) new GsonBuilder().create().fromJson(msg, CustomerStatus.class);
                        if (workPartsStatus.getStatus().equalsIgnoreCase("1") && workPartsStatus.getData().size() > 0) {
                            final Dialog dialog = new Dialog(MainActivity.this);
                            dialog.requestWindowFeature(1);
                            dialog.setContentView(R.layout.layout_mainwork);
                            final EditText edtwork = (EditText) dialog.findViewById(R.id.edtwork);
                            final EditText edtlocation = (EditText) dialog.findViewById(R.id.edtlocation);
                            final EditText edtDescription = (EditText) dialog.findViewById(R.id.edtDescription);
                            Button btnsubmit = (Button) dialog.findViewById(R.id.btnsubmit);
                            final Spinner spcustomer = (Spinner) dialog.findViewById(R.id.spcustomer);
                            CustomerListAdapter customerListAdapter = new CustomerListAdapter(MainActivity.this, workPartsStatus.getData());
                            spcustomer.setAdapter((SpinnerAdapter) customerListAdapter);
                            btnsubmit.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.4.1.1
                                @Override // android.view.View.OnClickListener
                                public void onClick(View v2) {
                                    if (!edtwork.getText().toString().equalsIgnoreCase("")) {
                                        if (!edtlocation.getText().toString().equalsIgnoreCase("")) {
                                            if (!edtlocation.getText().toString().equalsIgnoreCase("")) {
                                                dialog.dismiss();
                                                MainActivity.this.showConfirmAlert((Datum) spcustomer.getSelectedItem(), edtlocation.getText().toString(), edtwork.getText().toString(), edtDescription.getText().toString());
                                                return;
                                            } else {
                                                SmallViews.showAlertWithSingle(MainActivity.this, "Enter description", null);
                                                return;
                                            }
                                        }
                                        SmallViews.showAlertWithSingle(MainActivity.this, "Enter location", null);
                                        return;
                                    }
                                    SmallViews.showAlertWithSingle(MainActivity.this, "Enter work", null);
                                }
                            });
                            Window window = dialog.getWindow();
                            WindowManager.LayoutParams wlp = window.getAttributes();
                            wlp.gravity = 17;
                            wlp.flags &= -5;
                            window.setAttributes(wlp);
                            dialog.getWindow().setLayout(-1, -2);
                            dialog.show();
                        }
                    } catch (Exception e) {
                    }
                }

                @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                public void onFailure(String msg, int code) {
                }
            }).submitRequest();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showConfirmAlert(final Datum dt1, final String location, final String name, final String description) {
        final CharSequence[] choice = {"By Choose photo from gallery", "By typing text"};
        AlertDialog.Builder alert = new AlertDialog.Builder(this);
        alert.setTitle("Report type");
        alert.setSingleChoiceItems(choice, -1, new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                CharSequence[] charSequenceArr = choice;
                if (charSequenceArr[which] == "By Choose photo from gallery") {
                    MainActivity.this.from = 1;
                } else if (charSequenceArr[which] == "By typing text") {
                    MainActivity.this.from = 2;
                }
            }
        });
        alert.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (MainActivity.this.from == 0) {
                    SmallViews.showAlertWithSingle(MainActivity.this, "Select one choice", null);
                    return;
                }
                if (MainActivity.this.from == 1) {
                    in.centroid.employeeworkmanagement.domain.projects.Datum d = new in.centroid.employeeworkmanagement.domain.projects.Datum();
                    d.setCustomerId(dt1.getId());
                    d.setLocationDetails(location);
                    d.setProjectName(name);
                    d.setCustomerId(dt1.getId());
                    d.setDescription(description);
                    Intent i = new Intent(MainActivity.this, (Class<?>) MaintananceReportByImageActivity.class);
                    i.putExtra("id", "0");
                    i.putExtra("data", d);
                    i.putExtra("worktype", "2");
                    i.putExtra("fromanother", "0");
                    i.putExtra("customerid", dt1.getId() + "");
                    i.putExtra("description",description);
                    MainActivity.this.startActivity(i);
                    return;
                }
                if (MainActivity.this.from == 2) {
                    Intent i2 = new Intent(MainActivity.this, (Class<?>) SnagReportDetailsActivity.class);
                    if (MainActivity.systemDetails != null) {
                        i2.putExtra("systemdetails", MainActivity.systemDetails);
                    }
                    i2.putExtra("location", location);
                    i2.putExtra("project", name);
                    i2.putExtra("workid", "0");
                    i2.putExtra("customerid", dt1.getId() + "");
                    i2.putExtra("description",description);
                    MainActivity.this.startActivity(i2);
                }
            }
        });
        alert.show();
    }

    public void getAllSystemDetails() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getAllSystemDetails();
        new CommonApiClient(true, call, false, this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.MainActivity.9
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    MainActivity.systemDetails = (SystemDetails) new GsonBuilder().create().fromJson(msg, SystemDetails.class);
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(MainActivity.this, msg, null);
            }
        }).submitRequest();
    }
}