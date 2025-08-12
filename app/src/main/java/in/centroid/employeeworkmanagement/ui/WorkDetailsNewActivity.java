package in.centroid.employeeworkmanagement.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.adapter.SystemDetailsAdapter;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.domain.CustomerDetails;
import in.centroid.employeeworkmanagement.domain.WorkReportForPDF;
import in.centroid.employeeworkmanagement.domain.amc.AmcDateStatus;
import in.centroid.employeeworkmanagement.domain.assigned.AssignedProjectStatus;
import in.centroid.employeeworkmanagement.domain.systems.SystemDetails;
import in.centroid.employeeworkmanagement.domain.workparts.Datum;
import in.centroid.employeeworkmanagement.ui.dialogs.SmallViews;
import in.centroid.employeeworkmanagement.ui.progress.ProgressFragment;
import in.centroid.employeeworkmanagement.web.CommonApiClient;
import in.centroid.employeeworkmanagement.web.ResponseListener;
import in.centroid.employeeworkmanagement.web.RetrofitClient;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;

/* loaded from: classes9.dex */
public class WorkDetailsNewActivity extends AppCompatActivity {
    Button btnpartsrequired;
    Button btnreportimage;
    Button btnsubmit;
    CheckBox cbRequired;
    CheckBox cbused;
    Context context;
    EditText edtCustomerComments;
    EditText edtReportRemarks;
    FloatingActionButton fab;
    ImageView imgback;
    ImageView imgworkreport;
    LinearLayout layout_nxtppm;
    LinearLayout layout_workparts;
    LinearLayout llhead;
    ProgressFragment progressFragment;
    RecyclerView recycler;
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
    SystemDetails systemDetails = null;
    String projectname = "";
    String location = "";
    String customerid = "";
    boolean isAMC = false;
    Bitmap bmpselected = null;
    SystemDetailsAdapter systemDetailsAdapter = null;
    CustomerDetails customer = null;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_work_details_new);
        //getSupportActionBar().hide();
        this.context = this;
        this.workid = getIntent().getStringExtra("id");
        this.fromanother = getIntent().getStringExtra("fromanother");
        this.customerid = getIntent().getStringExtra("customerid");
        this.workparts = new ArrayList();
        this.imgback = (ImageView) findViewById(R.id.imgback);
        this.txtworkName = (TextView) findViewById(R.id.txtworkName);
        this.txtdscription = (TextView) findViewById(R.id.txtdscription);
        this.txtlocation = (TextView) findViewById(R.id.txtlocation);
        this.txtCustomer = (TextView) findViewById(R.id.txtCustomer);
        this.edtCustomerComments = (EditText) findViewById(R.id.edtCustomerComments);
        this.txtwork = (TextView) findViewById(R.id.txtwork);
        this.txtcreate = (TextView) findViewById(R.id.txtcreate);
        this.btnsubmit = (Button) findViewById(R.id.btnsubmit);
        this.layout_nxtppm = (LinearLayout) findViewById(R.id.layout_nxtppm);
        this.txtNxtppm = (TextView) findViewById(R.id.txtNxtppm);
        this.recyclersystem = (RecyclerView) findViewById(R.id.recyclersystem);
        this.txtStartDate = (TextView) findViewById(R.id.txtStartDate);
        this.txtEndDate = (TextView) findViewById(R.id.txtEndDate);
        this.txtStartDateChange = (TextView) findViewById(R.id.txtStartDateChange);
        this.txtEndDateChange = (TextView) findViewById(R.id.txtEndDateChange);
        this.btnreportimage = (Button) findViewById(R.id.btnreportimage);
        this.imgworkreport = (ImageView) findViewById(R.id.imgworkreport);
        this.edtReportRemarks = (EditText) findViewById(R.id.edtReportRemarks);
        this.txtwork.append("# " + this.workid);
        getProjectDetails();
        getCustomerDetails();
        getNextPPM();
        this.txtStartDateChange.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (WorkDetailsNewActivity.this.isAMC) {
                    RetrofitClient retrofitClient = RetrofitClient.getInstance();
                    Call<JsonObject> call = retrofitClient.getMyApi().updateAmcStartDateProjectID(WorkDetailsNewActivity.this.workid);
                    new CommonApiClient(true, call, false, WorkDetailsNewActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.1.1
                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onSuccess(String msg, int code) {
                            try {
                                JSONObject jsonObject = new JSONObject(msg);
                                if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                    SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, jsonObject.getString("data"), null);
                                    WorkDetailsNewActivity.this.getNextPPM();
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
                    Call<JsonObject> call2 = retrofitClient2.getMyApi().updateAssignedstartDateProjectID(WorkDetailsNewActivity.this.workid);
                    new CommonApiClient(true, call2, false, WorkDetailsNewActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.1.2
                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onSuccess(String msg, int code) {
                            try {
                                JSONObject jsonObject = new JSONObject(msg);
                                if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                    SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, jsonObject.getString("data"), null);
                                    WorkDetailsNewActivity.this.AssignedProjectDetails();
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
        this.txtEndDateChange.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (WorkDetailsNewActivity.this.isAMC) {
                    RetrofitClient retrofitClient = RetrofitClient.getInstance();
                    Call<JsonObject> call = retrofitClient.getMyApi().updateAmcFinishDateProjectID(WorkDetailsNewActivity.this.workid);
                    new CommonApiClient(true, call, false, WorkDetailsNewActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.2.1
                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onSuccess(String msg, int code) {
                            try {
                                JSONObject jsonObject = new JSONObject(msg);
                                if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                    SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, jsonObject.getString("data"), null);
                                    WorkDetailsNewActivity.this.getNextPPM();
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
                    Call<JsonObject> call2 = retrofitClient2.getMyApi().updateAssignedFinishDateProjectID(WorkDetailsNewActivity.this.workid);
                    new CommonApiClient(true, call2, false, WorkDetailsNewActivity.this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.2.2
                        @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                        public void onSuccess(String msg, int code) {
                            try {
                                JSONObject jsonObject = new JSONObject(msg);
                                if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                                    SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, jsonObject.getString("data"), null);
                                    WorkDetailsNewActivity.this.AssignedProjectDetails();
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
        this.txtcreate.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Intent i = new Intent(WorkDetailsNewActivity.this, (Class<?>) SnagReportDetailsActivity.class);
                if (WorkDetailsNewActivity.this.systemDetails != null) {
                    i.putExtra("systemdetails", WorkDetailsNewActivity.this.systemDetails);
                }
                i.putExtra("location", WorkDetailsNewActivity.this.location);
                i.putExtra("project", WorkDetailsNewActivity.this.projectname);
                i.putExtra("workid", WorkDetailsNewActivity.this.workid);
                if (WorkDetailsNewActivity.this.customer != null) {
                    i.putExtra("customer_id", WorkDetailsNewActivity.this.customer.getId() + "");
                }
                WorkDetailsNewActivity.this.startActivity(i);
                WorkDetailsNewActivity.this.finish();
            }
        });
        this.btnreportimage.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                WorkDetailsNewActivity workDetailsNewActivity = WorkDetailsNewActivity.this;
                workDetailsNewActivity.chooseImage(workDetailsNewActivity);
            }
        });
        this.btnsubmit.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                String permission;
                String permission1;
                if (WorkDetailsNewActivity.this.systemDetailsAdapter.getSelectedSystemDetails().size() > 0) {
                    if (!WorkDetailsNewActivity.this.edtReportRemarks.getText().toString().equalsIgnoreCase("") || WorkDetailsNewActivity.this.bmpselected != null) {
                        if (!WorkDetailsNewActivity.this.edtCustomerComments.getText().toString().equalsIgnoreCase("")) {
                            if (Build.VERSION.SDK_INT >= 33) {
                                permission = "android.permission.READ_MEDIA_IMAGES";
                                permission1 = "android.permission.READ_MEDIA_IMAGES";
                            } else {
                                permission = "android.permission.WRITE_EXTERNAL_STORAGE";
                                permission1 = "android.permission.WRITE_EXTERNAL_STORAGE";
                            }
                            if (ContextCompat.checkSelfPermission(WorkDetailsNewActivity.this, permission) != 0) {
                                ActivityCompat.requestPermissions(WorkDetailsNewActivity.this, new String[]{permission}, 111);
                                return;
                            }
                            if (ContextCompat.checkSelfPermission(WorkDetailsNewActivity.this, permission1) != 0) {
                                ActivityCompat.requestPermissions(WorkDetailsNewActivity.this, new String[]{permission1}, 1111);
                                return;
                            }
                            WorkReportForPDF workReportForPDF = new WorkReportForPDF();
                            workReportForPDF.setWorkid(WorkDetailsNewActivity.this.workid);
                            workReportForPDF.setComments(WorkDetailsNewActivity.this.edtCustomerComments.getText().toString());
                            workReportForPDF.setDescription(WorkDetailsNewActivity.this.txtdscription.getText().toString());
                            if (WorkDetailsNewActivity.this.isAMC) {
                                workReportForPDF.setNextppm(WorkDetailsNewActivity.this.txtNxtppm.getText().toString());
                            } else {
                                workReportForPDF.setNextppm("");
                            }
                            workReportForPDF.setData1(WorkDetailsNewActivity.this.systemDetailsAdapter.getAllSystemDetails());
                            workReportForPDF.setReportdata(WorkDetailsNewActivity.this.edtReportRemarks.getText().toString());
                            workReportForPDF.setReportbmp(WorkDetailsNewActivity.this.bmpselected);
                            Utils.workReportForPDF = workReportForPDF;
                            Intent i = new Intent(WorkDetailsNewActivity.this, (Class<?>) WorkDetailsFinalActivity.class);
                            i.putExtra("id", WorkDetailsNewActivity.this.workid);
                            i.putExtra("fromanother", "0");
                            i.putExtra("customerid", WorkDetailsNewActivity.this.customerid);
                            WorkDetailsNewActivity.this.startActivity(i);
                            return;
                        }
                        SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, "Please enter Customer's comments ", null);
                        return;
                    }
                    SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, "Please enter Report ", null);
                    return;
                }
                SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, "Please select system data", null);
            }
        });
        getAllSystemDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseImage(Context context) {
        final CharSequence[] optionsMenu = {"Take Photo", "Choose from Gallery"};
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setItems(optionsMenu, new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (optionsMenu[i].equals("Take Photo")) {
                    Intent takePicture = new Intent("android.media.action.IMAGE_CAPTURE");
                    WorkDetailsNewActivity.this.startActivityForResult(takePicture, 0);
                } else if (optionsMenu[i].equals("Choose from Gallery")) {
                    Intent pickPhoto = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    WorkDetailsNewActivity.this.startActivityForResult(pickPhoto, 1);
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
                        Bitmap selectedImage = (Bitmap) data.getExtras().get("data");
                        this.bmpselected = selectedImage;
                        this.imgworkreport.setImageBitmap(selectedImage);
                        this.imgworkreport.setVisibility(0);
                        break;
                    }
                    break;
                case 1:
                    if (resultCode == -1 && data != null) {
                        Uri selectedImage2 = data.getData();
                        String[] filePathColumn = {"_data"};
                        if (selectedImage2 != null && (cursor = getContentResolver().query(selectedImage2, filePathColumn, null, null, null)) != null) {
                            cursor.moveToFirst();
                            int columnIndex = cursor.getColumnIndex(filePathColumn[0]);
                            String picturePath = cursor.getString(columnIndex);
                            try {
                                File f = new File(picturePath);
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                Bitmap bitmap = BitmapFactory.decodeStream(new FileInputStream(f), null, options);
                                this.bmpselected = bitmap;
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

    public void getAllSystemDetails() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getAllSystemDetails();
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.7
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    WorkDetailsNewActivity.this.systemDetails = (SystemDetails) new GsonBuilder().create().fromJson(msg, SystemDetails.class);
                    if (WorkDetailsNewActivity.this.systemDetails.getStatus().equals("1")) {
                        WorkDetailsNewActivity workDetailsNewActivity = WorkDetailsNewActivity.this;
                        WorkDetailsNewActivity workDetailsNewActivity2 = WorkDetailsNewActivity.this;
                        workDetailsNewActivity.systemDetailsAdapter = new SystemDetailsAdapter(workDetailsNewActivity2, workDetailsNewActivity2.systemDetails.getData());
                        WorkDetailsNewActivity.this.recyclersystem.setLayoutManager(new LinearLayoutManager(WorkDetailsNewActivity.this));
                        WorkDetailsNewActivity.this.recyclersystem.setAdapter(WorkDetailsNewActivity.this.systemDetailsAdapter);
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, msg, null);
            }
        }).submitRequest();
    }

    public void getProjectDetails() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getProjectDetailsByID(this.workid);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.8
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    JSONObject jsonObject = new JSONObject(msg);
                    String status = jsonObject.getString(NotificationCompat.CATEGORY_STATUS);
                    if (status.equals("1")) {
                        JSONObject a = jsonObject.getJSONObject("data");
                        in.centroid.employeeworkmanagement.domain.projects.Datum datum = (in.centroid.employeeworkmanagement.domain.projects.Datum) new GsonBuilder().create().fromJson(a.toString(), in.centroid.employeeworkmanagement.domain.projects.Datum.class);
                        if (datum != null) {
                            WorkDetailsNewActivity.this.projectname = datum.getProjectName();
                            WorkDetailsNewActivity.this.location = datum.getLocationDetails();
                            WorkDetailsNewActivity.this.txtworkName.setText(datum.getProjectName());
                            WorkDetailsNewActivity.this.txtdscription.setText(datum.getDescription());
                            WorkDetailsNewActivity.this.txtlocation.setText(datum.getLocationDetails());
                        }
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, msg, null);
            }
        }).submitRequest();
    }

    public void getCustomerDetails() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getCustomerDetailsByID(this.customerid);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.9
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    JSONObject jsonObject = new JSONObject(msg);
                    String status = jsonObject.getString(NotificationCompat.CATEGORY_STATUS);
                    if (status.equals("1")) {
                        JSONObject a = jsonObject.getJSONObject("data");
                        WorkDetailsNewActivity.this.customer = (CustomerDetails) new GsonBuilder().create().fromJson(a.toString(), CustomerDetails.class);
                        if (WorkDetailsNewActivity.this.customer != null) {
                            WorkDetailsNewActivity.this.txtCustomer.setText(WorkDetailsNewActivity.this.customer.getCompanyName() + "\n" + WorkDetailsNewActivity.this.customer.getAddress() + "\n" + WorkDetailsNewActivity.this.customer.getLocation());
                        }
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                if (code == 404) {
                    SmallViews.showAlertWithSingle(WorkDetailsNewActivity.this.context, "Customer not found", null);
                }
            }
        }).submitRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getNextPPM() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getAmcDateByProjectID(this.workid);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.10
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    AmcDateStatus amcDateStatus = (AmcDateStatus) new GsonBuilder().create().fromJson(msg, AmcDateStatus.class);
                    if (amcDateStatus.getStatus().equalsIgnoreCase("1")) {
                        WorkDetailsNewActivity.this.isAMC = true;
                        WorkDetailsNewActivity.this.txtNxtppm.setText(amcDateStatus.getData().getAmcNextDate());
                        if (amcDateStatus.getData().getStartedAt() != null) {
                            WorkDetailsNewActivity.this.txtStartDate.setText(amcDateStatus.getData().getStartedAt().toString());
                            WorkDetailsNewActivity.this.txtStartDateChange.setVisibility(8);
                        }
                        if (amcDateStatus.getData().getFinishedAt() != null) {
                            WorkDetailsNewActivity.this.txtEndDate.setText(amcDateStatus.getData().getFinishedAt().toString());
                            WorkDetailsNewActivity.this.txtEndDateChange.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    WorkDetailsNewActivity.this.isAMC = false;
                    WorkDetailsNewActivity.this.layout_nxtppm.setVisibility(8);
                    WorkDetailsNewActivity.this.AssignedProjectDetails();
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                WorkDetailsNewActivity.this.layout_nxtppm.setVisibility(8);
                WorkDetailsNewActivity.this.AssignedProjectDetails();
            }
        }).submitRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AssignedProjectDetails() {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        Call<JsonObject> call = retrofitClient.getMyApi().getAssignedProjectsBYid(this.workid);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.WorkDetailsNewActivity.11
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    AssignedProjectStatus amcDateStatus = (AssignedProjectStatus) new GsonBuilder().create().fromJson(msg, AssignedProjectStatus.class);
                    if (amcDateStatus.getStatus().equals(1)) {
                        WorkDetailsNewActivity.this.isAMC = false;
                        WorkDetailsNewActivity.this.layout_nxtppm.setVisibility(8);
                        if (amcDateStatus.getData().get(0).getStartedAt() != null) {
                            WorkDetailsNewActivity.this.txtStartDate.setText(amcDateStatus.getData().get(0).getStartedAt().toString());
                            WorkDetailsNewActivity.this.txtStartDateChange.setVisibility(8);
                        }
                        if (amcDateStatus.getData().get(0).getFinishedAt() != null) {
                            WorkDetailsNewActivity.this.txtEndDate.setText(amcDateStatus.getData().get(0).getFinishedAt().toString());
                            WorkDetailsNewActivity.this.txtEndDateChange.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    WorkDetailsNewActivity.this.isAMC = false;
                } catch (Exception e) {
                    WorkDetailsNewActivity.this.isAMC = false;
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
            }
        }).submitRequest();
    }
}