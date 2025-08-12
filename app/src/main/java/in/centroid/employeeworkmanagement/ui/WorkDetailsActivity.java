package in.centroid.employeeworkmanagement.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.github.gcacace.signaturepad.views.SignaturePad;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.itextpdf.text.Annotation;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.adapter.JobtypeAdapter;
import in.centroid.employeeworkmanagement.adapter.SystemDetailsAdapter;
import in.centroid.employeeworkmanagement.adapter.WorkPartsAdapter;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.domain.CustomerDetails;
import in.centroid.employeeworkmanagement.domain.UserDetails;
import in.centroid.employeeworkmanagement.domain.WorkReportForPDF;
import in.centroid.employeeworkmanagement.domain.amc.AmcDateStatus;
import in.centroid.employeeworkmanagement.domain.assigned.AssignedProjectStatus;
import in.centroid.employeeworkmanagement.domain.jobtypes.JobTypes;
import in.centroid.employeeworkmanagement.domain.systems.SystemDetails;
import in.centroid.employeeworkmanagement.domain.workparts.Datum;
import in.centroid.employeeworkmanagement.domain.workparts.WorkPartsStatus;
import in.centroid.employeeworkmanagement.pdfutils.PDFWorkReport;
import in.centroid.employeeworkmanagement.preferencehelper.PreferenceHelper;
import in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener;
import in.centroid.employeeworkmanagement.ui.dialogs.SmallViews;
import in.centroid.employeeworkmanagement.ui.progress.ProgressFragment;
import in.centroid.employeeworkmanagement.web.CommonApiClient;
import in.centroid.employeeworkmanagement.web.PDFListener;
import in.centroid.employeeworkmanagement.web.ResponseListener;
import in.centroid.employeeworkmanagement.web.RetrofitClient;
import java.io.File;
import java.io.FileInputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;

/* loaded from: classes9.dex */
public class WorkDetailsActivity extends AppCompatActivity {
    Button btnaddCustomerSignature;
    Button btnaddUCDSignature;
    Button btnpartsrequired;
    Button btnreportimage;
    Button btnsubmit;
    CheckBox cbRequired;
    CheckBox cbused;
    Context context;
    EditText edtCustomerComments;
    EditText edtCustomerusermobile;
    EditText edtCustomerusername;
    EditText edtReportRemarks;
    EditText edtucdmobile;
    EditText edtucdname;
    FloatingActionButton fab;
    GridLayout idGVCourses;
    ImageView imgCustomerSignature;
    ImageView imgUCDSignature;
    ImageView imgback;
    ImageView imgworkreport;
    JobtypeAdapter jobtypeAdapter;
    LinearLayout layout_cbs;
    LinearLayout layout_nxtppm;
    LinearLayout layout_workparts;
    LinearLayout llhead;
    LinearLayout llsystemsdata;
    LinearLayout lltypeofjob;
    ProgressFragment progressFragment;
    RecyclerView recycler;
    RecyclerView recyclerjob;
    RecyclerView recyclersystem;
    TextView txtCustomer;
    TextView txtEndDate;
    TextView txtEndDateChange;
    TextView txtNxtppm;
    TextView txtStartDate;
    TextView txtStartDateChange;
    TextView txtcreate;
    TextView txtdscription;
    TextView txtlocation;
    TextView txtqhead;
    TextView txtwork;
    TextView txtworkName;
    List<Datum> workparts;
    String workid = "";
    String fromanother = "0";
    String fileformat = "jpg";
    SystemDetails systemDetails = null;
    String projectname = "";
    String location = "";
    String customerid = "";
    String[] arraymonth = {"JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"};
    boolean isAMC = false;
    Bitmap bmpselected = null;
    int from = 0;
    SystemDetailsAdapter systemDetailsAdapter = null;
    boolean issignaturecustomer = false;
    boolean issignatureUCd = false;
    CustomerDetails customer = null;
    boolean isSignedin = false;
    Bitmap bmpcustomersignature = null;
    Bitmap bmpucdsignature = null;
    String nexppm = "";
    in.centroid.employeeworkmanagement.domain.projects.Datum datum = null;
    List<in.centroid.employeeworkmanagement.domain.systems.Datum> d = new ArrayList();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_work_details);
        //getSupportActionBar().hide();
        this.context = this;
        this.workid = getIntent().getStringExtra("id");
        this.fromanother = getIntent().getStringExtra("fromanother");
        this.customerid = getIntent().getStringExtra("customerid");
        this.workparts = new ArrayList();
        this.lltypeofjob = (LinearLayout) findViewById(R.id.lltypeofjob);
        this.recyclerjob = (RecyclerView) findViewById(R.id.recyclerjob);
        this.idGVCourses = (GridLayout) findViewById(R.id.idGVCourses);
        this.layout_cbs = (LinearLayout) findViewById(R.id.layout_cbs);
        this.llsystemsdata = (LinearLayout) findViewById(R.id.llsystemsdata);
        this.imgback = (ImageView) findViewById(R.id.imgback);
        this.edtucdname = (EditText) findViewById(R.id.edtucdname);
        this.edtucdmobile = (EditText) findViewById(R.id.edtucdmobile);
        this.edtCustomerusername = (EditText) findViewById(R.id.edtCustomerusername);
        this.edtCustomerusermobile = (EditText) findViewById(R.id.edtCustomerusermobile);
        this.edtReportRemarks = (EditText) findViewById(R.id.edtReportRemarks);
        this.imgUCDSignature = (ImageView) findViewById(R.id.imgUCDSignature);
        this.imgCustomerSignature = (ImageView) findViewById(R.id.imgCustomerSignature);
        this.layout_workparts = (LinearLayout) findViewById(R.id.layout_workparts);
        this.btnpartsrequired = (Button) findViewById(R.id.btnpartsrequired);
        this.cbused = (CheckBox) findViewById(R.id.cbused);
        this.cbRequired = (CheckBox) findViewById(R.id.cbRequired);
        this.fab = (FloatingActionButton) findViewById(R.id.fab);
        this.recycler = (RecyclerView) findViewById(R.id.recycler);
        this.recyclersystem = (RecyclerView) findViewById(R.id.recyclersystem);
        this.txtworkName = (TextView) findViewById(R.id.txtworkName);
        this.txtdscription = (TextView) findViewById(R.id.txtdscription);
        this.txtlocation = (TextView) findViewById(R.id.txtlocation);
        this.txtCustomer = (TextView) findViewById(R.id.txtCustomer);
        this.edtCustomerComments = (EditText) findViewById(R.id.edtCustomerComments);
        this.llhead = (LinearLayout) findViewById(R.id.llhead);
        this.btnaddCustomerSignature = (Button) findViewById(R.id.btnaddCustomerSignature);
        this.btnaddUCDSignature = (Button) findViewById(R.id.btnaddUCDSignature);
        this.txtwork = (TextView) findViewById(R.id.txtwork);
        this.txtcreate = (TextView) findViewById(R.id.txtcreate);
        this.btnsubmit = (Button) findViewById(R.id.btnsubmit);
        this.layout_nxtppm = (LinearLayout) findViewById(R.id.layout_nxtppm);
        this.txtNxtppm = (TextView) findViewById(R.id.txtNxtppm);
        this.txtStartDate = (TextView) findViewById(R.id.txtStartDate);
        this.txtEndDate = (TextView) findViewById(R.id.txtEndDate);
        this.txtStartDateChange = (TextView) findViewById(R.id.txtStartDateChange);
        this.txtEndDateChange = (TextView) findViewById(R.id.txtEndDateChange);
        this.btnreportimage = (Button) findViewById(R.id.btnreportimage);
        this.imgworkreport = (ImageView) findViewById(R.id.imgworkreport);
        this.txtwork.append("# " + this.workid);
        this.cbused.setChecked(true);
        this.btnaddUCDSignature.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                WorkDetailsActivity.this.showSignaturebox(false);
            }
        });
        this.btnaddCustomerSignature.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                WorkDetailsActivity.this.showSignaturebox(true);
            }
        });
        this.cbused.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    WorkDetailsActivity.this.cbRequired.setChecked(false);
                } else {
                    WorkDetailsActivity.this.cbRequired.setChecked(true);
                }
            }
        });
        this.cbRequired.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    WorkDetailsActivity.this.cbused.setChecked(false);
                } else {
                    WorkDetailsActivity.this.cbused.setChecked(true);
                }
            }
        });
        if (this.fromanother.equalsIgnoreCase("1")) {
            this.txtcreate.setVisibility(8);
        } else {
            this.txtcreate.setVisibility(0);
        }
        getProjectDetails();
        getCustomerDetails();
        getNextPPM();
        getWorkParts();
        this.imgback.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                WorkDetailsActivity.this.getOnBackPressedDispatcher().onBackPressed();
            }
        });
        this.fab.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                WorkDetailsActivity.this.addWorkParts();
            }
        });
        this.btnpartsrequired.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                WorkDetailsActivity.this.addWorkParts();
            }
        });
        this.txtStartDateChange.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (WorkDetailsActivity.this.isAMC) {
                    RetrofitClient retrofitClient = RetrofitClient.getInstance();
                    Call<JsonObject> call = retrofitClient.getMyApi().updateAmcStartDateProjectID(WorkDetailsActivity.this.workid);
                    new CommonApiClient(true, call, false, WorkDetailsActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.8.1
                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onSuccess(String msg, int code) {
                            try {
                                JSONObject jsonObject = new JSONObject(msg);
                                if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, jsonObject.getString("data"), null);
                                    WorkDetailsActivity.this.getNextPPM();
                                }
                            } catch (Exception e) {
                            }
                        }

                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onFailure(String msg, int code) {
                        }
                    }).submitRequest();
                } else {
                    RetrofitClient retrofitClient2 = RetrofitClient.getInstance();
                    Call<JsonObject> call2 = retrofitClient2.getMyApi().updateAssignedstartDateProjectID(WorkDetailsActivity.this.workid);
                    new CommonApiClient(true, call2, false, WorkDetailsActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.8.2
                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onSuccess(String msg, int code) {
                            try {
                                JSONObject jsonObject = new JSONObject(msg);
                                if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, jsonObject.getString("data"), null);
                                    WorkDetailsActivity.this.AssignedProjectDetails();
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
        });
        this.txtEndDateChange.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (WorkDetailsActivity.this.isAMC) {
                    RetrofitClient retrofitClient = RetrofitClient.getInstance();
                    Call<JsonObject> call = retrofitClient.getMyApi().updateAmcFinishDateProjectID(WorkDetailsActivity.this.workid);
                    new CommonApiClient(true, call, false, WorkDetailsActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.9.1
                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onSuccess(String msg, int code) {
                            try {
                                JSONObject jsonObject = new JSONObject(msg);
                                if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, jsonObject.getString("data"), null);
                                    WorkDetailsActivity.this.getNextPPM();
                                }
                            } catch (Exception e) {
                            }
                        }

                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onFailure(String msg, int code) {
                        }
                    }).submitRequest();
                } else {
                    RetrofitClient retrofitClient2 = RetrofitClient.getInstance();
                    Call<JsonObject> call2 = retrofitClient2.getMyApi().updateAssignedFinishDateProjectID(WorkDetailsActivity.this.workid);
                    new CommonApiClient(true, call2, false, WorkDetailsActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.9.2
                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onSuccess(String msg, int code) {
                            try {
                                JSONObject jsonObject = new JSONObject(msg);
                                if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, jsonObject.getString("data"), null);
                                    WorkDetailsActivity.this.AssignedProjectDetails();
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
        });
        this.txtcreate.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                WorkDetailsActivity.this.showConfirmAlert();
            }
        });
        this.btnsubmit.setOnClickListener(new AnonymousClass11());
        this.btnreportimage.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.12
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                String permission;
                String permission1;
                if (Build.VERSION.SDK_INT >= 33) {
                    permission = "android.permission.READ_MEDIA_IMAGES";
                    permission1 = "android.permission.READ_MEDIA_IMAGES";
                } else {
                    permission = "android.permission.WRITE_EXTERNAL_STORAGE";
                    permission1 = "android.permission.WRITE_EXTERNAL_STORAGE";
                }
                if (ContextCompat.checkSelfPermission(WorkDetailsActivity.this, permission) != 0) {
                    ActivityCompat.requestPermissions(WorkDetailsActivity.this, new String[]{permission}, 111);
                } else if (ContextCompat.checkSelfPermission(WorkDetailsActivity.this, permission1) != 0) {
                    ActivityCompat.requestPermissions(WorkDetailsActivity.this, new String[]{permission1}, 1111);
                } else {
                    WorkDetailsActivity workDetailsActivity = WorkDetailsActivity.this;
                    workDetailsActivity.chooseImage(workDetailsActivity);
                }
            }
        });
        getAllSystemDetails();
        getAllTypeJobs();
    }

    /* renamed from: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity$11, reason: invalid class name */
    class AnonymousClass11 implements View.OnClickListener {
        AnonymousClass11() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) throws NumberFormatException {
            String permission;
            String permission1;
            if (WorkDetailsActivity.this.systemDetailsAdapter.getSelectedSystemDetails().size() > 0) {
                if (WorkDetailsActivity.this.jobtypeAdapter.getSelectedJobs().size() > 0) {
                    if (!WorkDetailsActivity.this.edtReportRemarks.getText().toString().equalsIgnoreCase("") || WorkDetailsActivity.this.bmpselected != null) {
                        if (!WorkDetailsActivity.this.edtCustomerComments.getText().toString().equalsIgnoreCase("")) {
                            if (WorkDetailsActivity.this.workparts.size() > 0) {
                                if (!WorkDetailsActivity.this.edtCustomerusername.getText().toString().equalsIgnoreCase("")) {
                                    if (!WorkDetailsActivity.this.edtCustomerusermobile.getText().toString().equalsIgnoreCase("")) {
                                        if (WorkDetailsActivity.this.bmpcustomersignature != null) {
                                            if (!WorkDetailsActivity.this.edtucdname.getText().toString().equalsIgnoreCase("")) {
                                                if (!WorkDetailsActivity.this.edtucdmobile.getText().toString().equalsIgnoreCase("")) {
                                                    if (WorkDetailsActivity.this.bmpucdsignature != null) {
                                                        if (Build.VERSION.SDK_INT >= 33) {
                                                            permission = "android.permission.READ_MEDIA_IMAGES";
                                                            permission1 = "android.permission.READ_MEDIA_IMAGES";
                                                        } else {
                                                            permission = "android.permission.WRITE_EXTERNAL_STORAGE";
                                                            permission1 = "android.permission.WRITE_EXTERNAL_STORAGE";
                                                        }
                                                        if (ContextCompat.checkSelfPermission(WorkDetailsActivity.this, permission) != 0) {
                                                            ActivityCompat.requestPermissions(WorkDetailsActivity.this, new String[]{permission}, 111);
                                                            return;
                                                        }
                                                        if (ContextCompat.checkSelfPermission(WorkDetailsActivity.this, permission1) != 0) {
                                                            ActivityCompat.requestPermissions(WorkDetailsActivity.this, new String[]{permission1}, 1111);
                                                            return;
                                                        }
                                                        WorkDetailsActivity workDetailsActivity = WorkDetailsActivity.this;
                                                        Bitmap b = workDetailsActivity.getBitmapFromView(workDetailsActivity.layout_cbs);
                                                        WorkDetailsActivity workDetailsActivity2 = WorkDetailsActivity.this;
                                                        Bitmap b1 = workDetailsActivity2.getBitmapFromView(workDetailsActivity2.llsystemsdata);
                                                        WorkReportForPDF workReportForPDF = new WorkReportForPDF();
                                                        workReportForPDF.setWorkid(WorkDetailsActivity.this.workid);
                                                        workReportForPDF.setData1(WorkDetailsActivity.this.systemDetailsAdapter.getSelectedSystemDetails());
                                                        workReportForPDF.setSystemdetailsimage(b1);
                                                        workReportForPDF.setComments(WorkDetailsActivity.this.edtCustomerComments.getText().toString());
                                                        workReportForPDF.setDescription(WorkDetailsActivity.this.txtdscription.getText().toString());
                                                        if (WorkDetailsActivity.this.isAMC) {
                                                            if (WorkDetailsActivity.this.txtNxtppm.getText().toString().contains("-")) {
                                                                String[] a = WorkDetailsActivity.this.txtNxtppm.getText().toString().split("-");
                                                                if (a.length > 0) {
                                                                    String bb = a[1];
                                                                    int index = Integer.parseInt(bb);
                                                                    String mnth = WorkDetailsActivity.this.arraymonth[index - 1];
                                                                    String nxtppm = mnth + "-" + a[2];
                                                                    workReportForPDF.setNextppm(nxtppm);
                                                                } else {
                                                                    workReportForPDF.setNextppm(WorkDetailsActivity.this.txtNxtppm.getText().toString());
                                                                }
                                                            } else {
                                                                workReportForPDF.setNextppm(WorkDetailsActivity.this.txtNxtppm.getText().toString());
                                                            }
                                                        } else {
                                                            workReportForPDF.setNextppm("");
                                                        }
                                                        workReportForPDF.setData2(WorkDetailsActivity.this.jobtypeAdapter.getSelectedJobs());
                                                        workReportForPDF.setReportdata(WorkDetailsActivity.this.edtReportRemarks.getText().toString());
                                                        workReportForPDF.setReportbmp(WorkDetailsActivity.this.bmpselected);
                                                        workReportForPDF.setWorkparts(WorkDetailsActivity.this.workparts);
                                                        workReportForPDF.setCustomer(WorkDetailsActivity.this.edtCustomerusername.getText().toString());
                                                        workReportForPDF.setCustomermobile(WorkDetailsActivity.this.edtCustomerusermobile.getText().toString());
                                                        WorkDetailsActivity workDetailsActivity3 = WorkDetailsActivity.this;
                                                        workDetailsActivity3.bmpcustomersignature = workDetailsActivity3.getBitmapFromView(workDetailsActivity3.imgCustomerSignature);
                                                        workReportForPDF.setCustomersignature(WorkDetailsActivity.this.bmpcustomersignature);
                                                        workReportForPDF.setUcdmobile(WorkDetailsActivity.this.edtucdmobile.getText().toString());
                                                        workReportForPDF.setUcdstaffname(WorkDetailsActivity.this.edtucdname.getText().toString());
                                                        WorkDetailsActivity workDetailsActivity4 = WorkDetailsActivity.this;
                                                        workDetailsActivity4.bmpucdsignature = workDetailsActivity4.getBitmapFromView(workDetailsActivity4.imgUCDSignature);
                                                        workReportForPDF.setUcdsignature(WorkDetailsActivity.this.bmpucdsignature);
                                                        workReportForPDF.setFileformat(WorkDetailsActivity.this.fileformat);
                                                        if (WorkDetailsActivity.this.cbused.isChecked()) {
                                                            workReportForPDF.setIspartsused(true);
                                                        } else {
                                                            workReportForPDF.setIspartsused(false);
                                                        }
                                                        workReportForPDF.setCbimage(b);
                                                        Long tsLong = Long.valueOf(System.currentTimeMillis() / 1000);
                                                        String ts = tsLong.toString();
                                                        String path = WorkDetailsActivity.this.getExternalCacheDir() + "/Snagreport_" + ts + ".pdf";
                                                        ExecutorService executor = Executors.newSingleThreadExecutor();
                                                        Handler handler = new Handler(Looper.getMainLooper());
                                                        executor.execute(new AnonymousClass1(handler, v, workReportForPDF, path));
                                                        return;
                                                    }
                                                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please put a signature of UCD safety system staff", null);
                                                    return;
                                                }
                                                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please enter UCD staff mobile number", null);
                                                return;
                                            }
                                            SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please enter UCD Staff name", null);
                                            return;
                                        }
                                        SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please put a signature", null);
                                        return;
                                    }
                                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please enter customer mobile number", null);
                                    return;
                                }
                                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please enter customer name", null);
                                return;
                            }
                            SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please add parts used or required", null);
                            return;
                        }
                        SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please enter Customer's comments ", null);
                        return;
                    }
                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please enter Report or upload report image", null);
                    return;
                }
                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please select jobtypes", null);
                return;
            }
            SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Please select system data", null);
        }

        /* renamed from: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity$11$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ Handler val$handler;
            final /* synthetic */ String val$path;
            final /* synthetic */ View val$v;
            final /* synthetic */ WorkReportForPDF val$workReportForPDF;

            AnonymousClass1(Handler handler, View view, WorkReportForPDF workReportForPDF, String str) {
                this.val$handler = handler;
                this.val$v = view;
                this.val$workReportForPDF = workReportForPDF;
                this.val$path = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.val$handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.11.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            WorkDetailsActivity.this.progressFragment = new ProgressFragment();
                            WorkDetailsActivity.this.progressFragment.show(getSupportFragmentManager(), "uhiu");
                        }
                    });
                    PDFWorkReport pdfWorkReport = new PDFWorkReport();
                    pdfWorkReport.createPdf(this.val$workReportForPDF, this.val$v.getContext(), new PDFListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.11.1.2
                        @Override // in.centroid.employeeworkmanagement.web.PDFListener
                        public void onPDFDocumentClose(File file) {
                            AnonymousClass1.this.val$handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.11.1.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (WorkDetailsActivity.this.progressFragment != null) {
                                        WorkDetailsActivity.this.progressFragment.dismiss();
                                    }
                                }
                            });
                            WorkDetailsActivity.this.uploadFileToServer(file);
                        }
                    }, WorkDetailsActivity.this.getSampleData(), this.val$path, true);
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.e("TAG", "Error Creating Pdf");
                    Toast.makeText(this.val$v.getContext(), "Error Creating Pdf", 0).show();
                }
            }
        }
    }

    public void getAllTypeJobs() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getAllMasterJOB();
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.13
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    JobTypes jobTypes = (JobTypes) new GsonBuilder().create().fromJson(msg, JobTypes.class);
                    if (jobTypes.getStatus().equalsIgnoreCase("1")) {
                        WorkDetailsActivity.this.recyclerjob.setLayoutManager(new GridLayoutManager(WorkDetailsActivity.this.context, 3));
                        WorkDetailsActivity.this.jobtypeAdapter = new JobtypeAdapter(WorkDetailsActivity.this, jobTypes.getData());
                        WorkDetailsActivity.this.recyclerjob.setAdapter(WorkDetailsActivity.this.jobtypeAdapter);
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                WorkDetailsActivity.this.llhead.setVisibility(View.GONE);
                WorkDetailsActivity.this.recycler.setVisibility(View.GONE);
                WorkDetailsActivity.this.layout_workparts.setVisibility(View.GONE);
                WorkDetailsActivity.this.btnpartsrequired.setVisibility(View.VISIBLE);
            }
        }).submitRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showConfirmAlert() {
        final CharSequence[] choice = {"By Choose photo from gallery", "By typing text"};
        AlertDialog.Builder alert = new AlertDialog.Builder(this.context);
        alert.setTitle("Report type");
        alert.setSingleChoiceItems(choice, -1, new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.14
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                CharSequence[] charSequenceArr = choice;
                if (charSequenceArr[which] == "By Choose photo from gallery") {
                    WorkDetailsActivity.this.from = 1;
                } else if (charSequenceArr[which] == "By typing text") {
                    WorkDetailsActivity.this.from = 2;
                }
            }
        });
        alert.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.15
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (WorkDetailsActivity.this.from == 0) {
                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Select one choice", null);
                    return;
                }
                if (WorkDetailsActivity.this.datum != null) {
                    if (WorkDetailsActivity.this.from == 1) {
                        Intent i = new Intent(WorkDetailsActivity.this.context, (Class<?>) MaintananceReportByImageActivity.class);
                        i.putExtra("id", WorkDetailsActivity.this.workid + "");
                        i.putExtra("data", WorkDetailsActivity.this.datum);
                        i.putExtra("worktype", "1");
                        i.putExtra("fromanother", "0");
                        i.putExtra("customerid", WorkDetailsActivity.this.datum.getCustomerId() + "");
                        WorkDetailsActivity.this.context.startActivity(i);
                        return;
                    }
                    if (WorkDetailsActivity.this.from == 2) {
                        Intent i2 = new Intent(WorkDetailsActivity.this, (Class<?>) SnagReportDetailsActivity.class);
                        if (WorkDetailsActivity.this.systemDetails != null) {
                            i2.putExtra("systemdetails", WorkDetailsActivity.this.systemDetails);
                        }
                        i2.putExtra("location", WorkDetailsActivity.this.location);
                        i2.putExtra("project", WorkDetailsActivity.this.projectname);
                        i2.putExtra("workid", WorkDetailsActivity.this.workid);
                        if (WorkDetailsActivity.this.customer != null) {
                            i2.putExtra("customerid", WorkDetailsActivity.this.customer.getId() + "");
                        } else {
                            i2.putExtra("customerid", "0");
                        }
                        WorkDetailsActivity.this.startActivity(i2);
                        return;
                    }
                    return;
                }
                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Customer Details not found", null);
            }
        });
        alert.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSignaturebox(final boolean isCustomer) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.layout_signaturepad);
        Button btnsubmit = (Button) dialog.findViewById(R.id.btnsubmit);
        final SignaturePad signaturePad = (SignaturePad) dialog.findViewById(R.id.signaturePad);
        signaturePad.setOnSignedListener(new SignaturePad.OnSignedListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.16
            @Override // com.github.gcacace.signaturepad.views.SignaturePad.OnSignedListener
            public void onStartSigning() {
            }

            @Override // com.github.gcacace.signaturepad.views.SignaturePad.OnSignedListener
            public void onSigned() {
                WorkDetailsActivity.this.isSignedin = true;
            }

            @Override // com.github.gcacace.signaturepad.views.SignaturePad.OnSignedListener
            public void onClear() {
            }
        });
        btnsubmit.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.17
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (WorkDetailsActivity.this.isSignedin) {
                    dialog.dismiss();
                    if (isCustomer) {
                        WorkDetailsActivity.this.bmpcustomersignature = signaturePad.getSignatureBitmap();
                        WorkDetailsActivity.this.imgCustomerSignature.setVisibility(0);
                        WorkDetailsActivity.this.imgCustomerSignature.setImageBitmap(WorkDetailsActivity.this.bmpcustomersignature);
                        return;
                    }
                    WorkDetailsActivity.this.bmpucdsignature = signaturePad.getSignatureBitmap();
                    WorkDetailsActivity.this.imgUCDSignature.setVisibility(0);
                    WorkDetailsActivity.this.imgUCDSignature.setImageBitmap(WorkDetailsActivity.this.bmpucdsignature);
                    return;
                }
                SmallViews.showAlertWithSingle(WorkDetailsActivity.this, "Please put a signature", null);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseImage(Context context) {
        final CharSequence[] optionsMenu = {"Take Photo", "Choose from Gallery"};
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setItems(optionsMenu, new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.18
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (optionsMenu[i].equals("Take Photo")) {
                    Intent takePicture = new Intent("android.media.action.IMAGE_CAPTURE");
                    WorkDetailsActivity.this.startActivityForResult(takePicture, 0);
                } else if (optionsMenu[i].equals("Choose from Gallery")) {
                    Intent pickPhoto = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    WorkDetailsActivity.this.startActivityForResult(pickPhoto, 1);
                }
            }
        });
        builder.show();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Cursor cursor;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != 0) {
            switch (requestCode) {
                case 0:
                    if (resultCode == -1 && data != null) {
                        Bitmap converetdImage = getResizedBitmap((Bitmap) data.getExtras().get("data"), 300);
                        this.bmpselected = converetdImage;
                        this.fileformat = ".png";
                        this.imgworkreport.setImageBitmap(converetdImage);
                        this.imgworkreport.setVisibility(0);
                        break;
                    }
                    break;
                case 1:
                    if (resultCode == -1 && data != null) {
                        Uri selectedImage = data.getData();
                        String[] filePathColumn = {"_data"};
                        if (selectedImage != null && (cursor = getContentResolver().query(selectedImage, filePathColumn, null, null, null)) != null) {
                            cursor.moveToFirst();
                            int columnIndex = cursor.getColumnIndex(filePathColumn[0]);
                            String picturePath = cursor.getString(columnIndex);
                            try {
                                this.fileformat = Utils.getFileExt(picturePath);
                                File f = new File(picturePath);
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                Bitmap bitmap = BitmapFactory.decodeStream(new FileInputStream(f), null, options);
                                this.bmpselected = getResizedBitmap(bitmap, 300);
                                this.imgworkreport.setImageBitmap(bitmap);
                                this.imgworkreport.setVisibility(0);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            cursor.close();
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap getBitmapFromView(View view) {
        Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        view.draw(canvas);
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getWorkParts() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getProjectEquipments(this.workid);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.19
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    WorkPartsStatus workPartsStatus = (WorkPartsStatus) new GsonBuilder().create().fromJson(msg, WorkPartsStatus.class);
                    if (workPartsStatus.getStatus().equals(1) && workPartsStatus.getData().size() > 0) {
                        WorkDetailsActivity.this.workparts.clear();
                        WorkDetailsActivity.this.workparts.addAll(workPartsStatus.getData());
                        WorkDetailsActivity.this.llhead.setVisibility(0);
                        WorkDetailsActivity.this.layout_workparts.setVisibility(0);
                        WorkDetailsActivity.this.recycler.setVisibility(0);
                        WorkDetailsActivity.this.btnpartsrequired.setVisibility(8);
                        WorkDetailsActivity.this.recycler.setLayoutManager(new LinearLayoutManager(WorkDetailsActivity.this));
                        RecyclerView recyclerView = WorkDetailsActivity.this.recycler;
                        WorkDetailsActivity workDetailsActivity = WorkDetailsActivity.this;
                        recyclerView.setAdapter(new WorkPartsAdapter(workDetailsActivity, workDetailsActivity.workparts));
                    } else {
                        WorkDetailsActivity.this.llhead.setVisibility(8);
                        WorkDetailsActivity.this.recycler.setVisibility(8);
                        WorkDetailsActivity.this.layout_workparts.setVisibility(8);
                        WorkDetailsActivity.this.btnpartsrequired.setVisibility(0);
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                WorkDetailsActivity.this.llhead.setVisibility(8);
                WorkDetailsActivity.this.recycler.setVisibility(8);
                WorkDetailsActivity.this.layout_workparts.setVisibility(8);
                WorkDetailsActivity.this.btnpartsrequired.setVisibility(0);
            }
        }).submitRequest();
    }

    public void editWorkParts(final Datum datum) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.layout_updateworkdetails);
        final EditText edtworkparts = (EditText) dialog.findViewById(R.id.edtworkparts);
        final EditText edtQty = (EditText) dialog.findViewById(R.id.edtQty);
        Button btnadd = (Button) dialog.findViewById(R.id.btnadd);
        Button btndelete = (Button) dialog.findViewById(R.id.btndelete);
        edtQty.setText(datum.getQty());
        edtworkparts.setText(datum.getName());
        btnadd.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.20
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                String iaused;
                if (!edtworkparts.getText().toString().equalsIgnoreCase("")) {
                    if (!edtQty.getText().toString().equalsIgnoreCase("")) {
                        if (WorkDetailsActivity.this.cbused.isChecked()) {
                            iaused = "1";
                        } else {
                            iaused = "0";
                        }
                        RetrofitClient retrofitClient = RetrofitClient.getInstance();
                        Call<JsonObject> call = retrofitClient.getMyApi().updateProjectEquipments(datum.getId() + "", edtworkparts.getText().toString(), edtQty.getText().toString(), iaused);
                        new CommonApiClient(true, call, false, WorkDetailsActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.20.1
                            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                            public void onSuccess(String msg, int code) {
                                try {
                                    JSONObject jsonObject = new JSONObject(msg);
                                    if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                        SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, jsonObject.getString("data"), null);
                                        dialog.dismiss();
                                        WorkDetailsActivity.this.getWorkParts();
                                    } else {
                                        dialog.dismiss();
                                    }
                                } catch (Exception e) {
                                }
                            }

                            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                            public void onFailure(String msg, int code) {
                                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, msg, null);
                            }
                        }).submitRequest();
                        return;
                    }
                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this, "Enter Qty", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.20.2
                        @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                        public void onPositiveButtonClicked() {
                        }

                        @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                        public void onNegativeButtonClicked() {
                        }
                    });
                    return;
                }
                SmallViews.showAlertWithSingle(WorkDetailsActivity.this, "Enter Description", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.20.3
                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onPositiveButtonClicked() {
                    }

                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onNegativeButtonClicked() {
                    }
                });
            }
        });
        btndelete.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.21
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                RetrofitClient retrofitClient = RetrofitClient.getInstance();
                Call<JsonObject> call = retrofitClient.getMyApi().deleteProjectEquipments(datum.getId() + "");
                new CommonApiClient(true, call, false, WorkDetailsActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.21.1
                    @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                    public void onSuccess(String msg, int code) {
                        try {
                            JSONObject jsonObject = new JSONObject(msg);
                            if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, jsonObject.getString("data"), null);
                                dialog.dismiss();
                                WorkDetailsActivity.this.getWorkParts();
                            } else {
                                dialog.dismiss();
                            }
                        } catch (Exception e) {
                        }
                    }

                    @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                    public void onFailure(String msg, int code) {
                        SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, msg, null);
                    }
                }).submitRequest();
            }
        });
        Window window = dialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        wlp.gravity = 17;
        wlp.flags &= -5;
        window.setAttributes(wlp);
        dialog.getWindow().setLayout(-1, -1);
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWorkParts() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.layout_addworkdetails);
        final EditText edtworkparts = (EditText) dialog.findViewById(R.id.edtworkparts);
        final EditText edtQty = (EditText) dialog.findViewById(R.id.edtQty);
        Button btnadd = (Button) dialog.findViewById(R.id.btnadd);
        btnadd.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.22
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                String iaused;
                if (!edtworkparts.getText().toString().equalsIgnoreCase("")) {
                    if (!edtQty.getText().toString().equalsIgnoreCase("")) {
                        if (WorkDetailsActivity.this.cbused.isChecked()) {
                            iaused = "1";
                        } else {
                            iaused = "0";
                        }
                        RetrofitClient retrofitClient = RetrofitClient.getInstance();
                        Call<JsonObject> call = retrofitClient.getMyApi().addProjectEquipments(edtworkparts.getText().toString(), edtQty.getText().toString(), iaused, WorkDetailsActivity.this.workid);
                        new CommonApiClient(true, call, false, WorkDetailsActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.22.1
                            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                            public void onSuccess(String msg, int code) {
                                try {
                                    JSONObject jsonObject = new JSONObject(msg);
                                    if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                        SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, jsonObject.getString("data"), null);
                                        dialog.dismiss();
                                        WorkDetailsActivity.this.getWorkParts();
                                    } else {
                                        dialog.dismiss();
                                    }
                                } catch (Exception e) {
                                }
                            }

                            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                            public void onFailure(String msg, int code) {
                                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, msg, null);
                            }
                        }).submitRequest();
                        return;
                    }
                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this, "Enter Qty", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.22.2
                        @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                        public void onPositiveButtonClicked() {
                        }

                        @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                        public void onNegativeButtonClicked() {
                        }
                    });
                    return;
                }
                SmallViews.showAlertWithSingle(WorkDetailsActivity.this, "Enter Description", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.22.3
                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onPositiveButtonClicked() {
                    }

                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onNegativeButtonClicked() {
                    }
                });
            }
        });
        Window window = dialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        wlp.gravity = 17;
        wlp.flags &= -5;
        window.setAttributes(wlp);
        dialog.getWindow().setLayout(-1, -1);
        dialog.show();
    }

    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int height;
        int width;
        int width2 = image.getWidth();
        float a = width2 /image.getHeight();
        float bitmapRatio =(a>0)?a : 1;
        if (bitmapRatio > 1.0f) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }

    public void uploadFileToServer(final File f) {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        MultipartBody.Part filePart = MultipartBody.Part.createFormData(Annotation.FILE, f.getName(), RequestBody.create(MediaType.parse("*/*"), f));
        Call<JsonObject> call = retrofitClient.getMyApi().uploadFile(filePart);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.23
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    JSONObject jsonObject = new JSONObject(msg);
                    if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                        String filepath = jsonObject.getString("path");
                        String p = "";
                        String[] arr = filepath.split("/");
                        if (arr.length > 0) {
                            p = arr[1];
                        }
                        SmallViews.showSnackBar(jsonObject.getString("data"), WorkDetailsActivity.this.context);
                        WorkDetailsActivity.this.uploadWorkDetails(f, p);
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, msg, null);
            }
        }).submitRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadWorkDetails(final File file, String filename) {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        String data = new PreferenceHelper(this).getData(Utils.PreferenceKeys.userkey);
        UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
        Call<JsonObject> call = retrofitClient.getMyApi().addProjectReport(this.workid, filename, "1", this.customerid, userDetails.getDetails().getEmployeeId() + "",txtdscription.getText().toString());
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.24
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    JSONObject jsonObject = new JSONObject(msg);
                    if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                        SmallViews.showSnackBar(jsonObject.getString("data"), WorkDetailsActivity.this.context);
                        if (Build.VERSION.SDK_INT >= 24) {
                            Uri photoURI = FileProvider.getUriForFile(WorkDetailsActivity.this, WorkDetailsActivity.this.getApplicationContext().getPackageName() + ".provider", file);
                            Intent intent = new Intent();
                            intent.setAction("android.intent.action.VIEW");
                            intent.setDataAndType(photoURI, "*/*");
                            intent.addFlags(1);
                            WorkDetailsActivity.this.startActivity(intent);
                        } else {
                            Intent intent2 = new Intent();
                            intent2.setAction("android.intent.action.VIEW");
                            intent2.setDataAndType(Uri.fromFile(file), "*/*");
                            WorkDetailsActivity.this.startActivity(intent2);
                        }
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, msg, null);
            }
        }).submitRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getNextPPM() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getAmcDateByProjectID(this.workid);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.25
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    AmcDateStatus amcDateStatus = (AmcDateStatus) new GsonBuilder().create().fromJson(msg, AmcDateStatus.class);
                    if (amcDateStatus.getStatus().equalsIgnoreCase("1")) {
                        WorkDetailsActivity.this.isAMC = true;
                        try {
                            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date d1 = dateFormat.parse(amcDateStatus.getData().getAmcNextDate());
                            DateFormat dateFormat1 = new SimpleDateFormat("dd-MM-yyyy");
                            String date = dateFormat1.format(d1);
                            WorkDetailsActivity.this.txtNxtppm.setText(date);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        WorkDetailsActivity.this.nexppm = amcDateStatus.getData().getAmcNextDate();
                        if (amcDateStatus.getData().getStartedAt() != null) {
                            WorkDetailsActivity.this.txtStartDate.setText(amcDateStatus.getData().getStartedAt().toString());
                            try {
                                DateFormat dateFormat2 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                                Date d12 = dateFormat2.parse(amcDateStatus.getData().getStartedAt().toString());
                                DateFormat dateFormat12 = new SimpleDateFormat("dd-MM-yyyy");
                                String date2 = dateFormat12.format(d12);
                                WorkDetailsActivity.this.txtStartDate.setText(date2);
                            } catch (Exception e2) {
                            }
                            WorkDetailsActivity.this.txtStartDateChange.setVisibility(8);
                        }
                        if (amcDateStatus.getData().getFinishedAt() != null) {
                            WorkDetailsActivity.this.txtEndDate.setText(amcDateStatus.getData().getFinishedAt().toString());
                            try {
                                DateFormat dateFormat3 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                                Date d13 = dateFormat3.parse(amcDateStatus.getData().getFinishedAt().toString());
                                DateFormat dateFormat13 = new SimpleDateFormat("dd-MM-yyyy");
                                String date3 = dateFormat13.format(d13);
                                WorkDetailsActivity.this.txtEndDate.setText(date3);
                            } catch (Exception e3) {
                            }
                            WorkDetailsActivity.this.txtEndDateChange.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    WorkDetailsActivity.this.isAMC = false;
                    WorkDetailsActivity.this.layout_nxtppm.setVisibility(8);
                    WorkDetailsActivity.this.AssignedProjectDetails();
                } catch (Exception e4) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                WorkDetailsActivity.this.layout_nxtppm.setVisibility(8);
                WorkDetailsActivity.this.AssignedProjectDetails();
            }
        }).submitRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AssignedProjectDetails() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getAssignedProjectsBYid(this.workid);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.26
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    AssignedProjectStatus amcDateStatus = (AssignedProjectStatus) new GsonBuilder().create().fromJson(msg, AssignedProjectStatus.class);
                    if (amcDateStatus.getStatus().equals(1)) {
                        WorkDetailsActivity.this.isAMC = false;
                        WorkDetailsActivity.this.layout_nxtppm.setVisibility(8);
                        if (amcDateStatus.getData().get(0).getStartedAt() != null) {
                            WorkDetailsActivity.this.txtStartDate.setText(amcDateStatus.getData().get(0).getStartedAt().toString());
                            try {
                                DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                                Date d1 = dateFormat.parse(amcDateStatus.getData().get(0).getStartedAt().toString());
                                DateFormat dateFormat1 = new SimpleDateFormat("dd-MM-yyyy");
                                String date = dateFormat1.format(d1);
                                WorkDetailsActivity.this.txtStartDate.setText(date);
                            } catch (Exception e) {
                            }
                            WorkDetailsActivity.this.txtStartDateChange.setVisibility(8);
                        }
                        if (amcDateStatus.getData().get(0).getFinishedAt() != null) {
                            WorkDetailsActivity.this.txtEndDate.setText(amcDateStatus.getData().get(0).getFinishedAt().toString());
                            try {
                                DateFormat dateFormat2 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                                Date d12 = dateFormat2.parse(amcDateStatus.getData().get(0).getFinishedAt().toString());
                                DateFormat dateFormat12 = new SimpleDateFormat("dd-MM-yyyy");
                                String date2 = dateFormat12.format(d12);
                                WorkDetailsActivity.this.txtEndDate.setText(date2);
                            } catch (Exception e2) {
                            }
                            WorkDetailsActivity.this.txtEndDateChange.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    WorkDetailsActivity.this.isAMC = false;
                } catch (Exception e3) {
                    WorkDetailsActivity.this.isAMC = false;
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
            }
        }).submitRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String[]> getSampleData() {
        List<String[]> temp = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            temp.add(new String[]{"C1-R" + (i + 1), "C2-R" + (i + 1), "C3-R" + (i + 2)});
        }
        return temp;
    }

    public void getAllSystemDetails() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getAllSystemDetails();
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.27
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    WorkDetailsActivity.this.systemDetails = (SystemDetails) new GsonBuilder().create().fromJson(msg, SystemDetails.class);
                    if (WorkDetailsActivity.this.systemDetails.getStatus().equals("1")) {
                        WorkDetailsActivity workDetailsActivity = WorkDetailsActivity.this;
                        WorkDetailsActivity workDetailsActivity2 = WorkDetailsActivity.this;
                        workDetailsActivity.systemDetailsAdapter = new SystemDetailsAdapter(workDetailsActivity2, workDetailsActivity2.systemDetails.getData());
                        WorkDetailsActivity.this.recyclersystem.setLayoutManager(new GridLayoutManager(WorkDetailsActivity.this, 3));
                        WorkDetailsActivity.this.recyclersystem.setAdapter(WorkDetailsActivity.this.systemDetailsAdapter);
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, msg, null);
            }
        }).submitRequest();
    }

    public void getProjectDetails() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getProjectDetailsByID(this.workid);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.28
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    JSONObject jsonObject = new JSONObject(msg);
                    String status = jsonObject.getString(NotificationCompat.CATEGORY_STATUS);
                    if (status.equals("1")) {
                        JSONObject a = jsonObject.getJSONObject("data");
                        WorkDetailsActivity.this.datum = (in.centroid.employeeworkmanagement.domain.projects.Datum) new GsonBuilder().create().fromJson(a.toString(), in.centroid.employeeworkmanagement.domain.projects.Datum.class);
                        if (WorkDetailsActivity.this.datum != null) {
                            WorkDetailsActivity workDetailsActivity = WorkDetailsActivity.this;
                            workDetailsActivity.projectname = workDetailsActivity.datum.getProjectName();
                            WorkDetailsActivity workDetailsActivity2 = WorkDetailsActivity.this;
                            workDetailsActivity2.location = workDetailsActivity2.datum.getLocationDetails();
                            WorkDetailsActivity.this.txtworkName.setText(WorkDetailsActivity.this.datum.getProjectName());
                            WorkDetailsActivity.this.txtdscription.setText(WorkDetailsActivity.this.datum.getDescription());
                            WorkDetailsActivity.this.txtlocation.setText(WorkDetailsActivity.this.datum.getLocationDetails());
                        }
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, msg, null);
            }
        }).submitRequest();
    }

    public void getCustomerDetails() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getCustomerDetailsByID(this.customerid);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsActivity.29
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    JSONObject jsonObject = new JSONObject(msg);
                    String status = jsonObject.getString(NotificationCompat.CATEGORY_STATUS);
                    if (status.equals("1")) {
                        JSONObject a = jsonObject.getJSONObject("data");
                        WorkDetailsActivity.this.customer = (CustomerDetails) new GsonBuilder().create().fromJson(a.toString(), CustomerDetails.class);
                        if (WorkDetailsActivity.this.customer != null) {
                            WorkDetailsActivity.this.txtCustomer.setText(WorkDetailsActivity.this.customer.getCompanyName() + "\n" + WorkDetailsActivity.this.customer.getAddress() + "\n" + WorkDetailsActivity.this.customer.getLocation());
                        }
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                if (code == 404) {
                    SmallViews.showAlertWithSingle(WorkDetailsActivity.this.context, "Customer not found", null);
                }
            }
        }).submitRequest();
    }
}