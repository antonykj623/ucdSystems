package in.centroid.employeeworkmanagement.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.itextpdf.text.Annotation;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.adapter.SnagReportAdapter;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.domain.SurveyReport;
import in.centroid.employeeworkmanagement.domain.SurveyReportData;
import in.centroid.employeeworkmanagement.domain.UserDetails;
import in.centroid.employeeworkmanagement.domain.systems.Datum;
import in.centroid.employeeworkmanagement.domain.systems.SystemDetails;
import in.centroid.employeeworkmanagement.pdfutils.PDFUtility;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;

/* loaded from: classes9.dex */
public class SnagReportDetailsActivity extends AppCompatActivity {
    Context context;
    EditText edtSitename;
    FloatingActionButton floating_action_button;
    ImageView imgPhoto;
    ImageView imgReport;
    ImageView imgback;
    ProgressFragment progressFragment;
    RecyclerView recycler;
    SystemDetails systemDetails;
    TextView txtprogress;
    TextView txtwork;
    String location = "";
    String project = "";
    String workid = "";
    String customerid = "";
    Bitmap bmpselected = null;

    String description="";
    File file_selected = null;
    Map<String, List<SurveyReport>> map = new HashMap();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assigned_work_details);
        //getSupportActionBar().hide();
        this.context = this;
        Intent intent = getIntent();
        this.systemDetails = (SystemDetails) intent.getSerializableExtra("systemdetails");
        this.location = intent.getStringExtra("location");
        this.project = intent.getStringExtra("project");
        this.workid = intent.getStringExtra("workid");
        this.customerid = intent.getStringExtra("customerid");
        this.description=intent.getStringExtra("description");
        this.floating_action_button = (FloatingActionButton) findViewById(R.id.floating_action_button);
        this.recycler = (RecyclerView) findViewById(R.id.recycler);
        this.txtprogress = (TextView) findViewById(R.id.txtprogress);
        this.edtSitename = (EditText) findViewById(R.id.edtSitename);
        this.imgback = (ImageView) findViewById(R.id.imgback);
        this.imgReport = (ImageView) findViewById(R.id.imgReport);
        TextView textView = (TextView) findViewById(R.id.txtwork);
        this.txtwork = textView;
        textView.setText("Work : " + this.project + "\n\nLocation : " + this.location);
        this.imgback.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SnagReportDetailsActivity.this.getOnBackPressedDispatcher().onBackPressed();
            }
        });
        this.imgReport.setOnClickListener(new AnonymousClass2());
        this.floating_action_button.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Dialog dialog = new Dialog(SnagReportDetailsActivity.this);
                dialog.requestWindowFeature(1);
                dialog.setContentView(R.layout.layout_addsnag);
                final Spinner sp_systems = (Spinner) dialog.findViewById(R.id.sp_systems);
                final EditText edtusername = (EditText) dialog.findViewById(R.id.edtusername);
                Button btnAdd = (Button) dialog.findViewById(R.id.btnAdd);
                SnagReportDetailsActivity.this.imgPhoto = (ImageView) dialog.findViewById(R.id.imgPhoto);
                TextView btnuploadPhoto = (TextView) dialog.findViewById(R.id.btnuploadPhoto);
                SnagReportDetailsActivity.this.imgPhoto.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.3.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v2) {
                        String permission;
                        String permission1;
                        if (Build.VERSION.SDK_INT >= 33) {
                            permission = "android.permission.READ_MEDIA_IMAGES";
                            permission1 = "android.permission.READ_MEDIA_IMAGES";
                        } else {
                            permission = "android.permission.READ_EXTERNAL_STORAGE";
                            permission1 = "android.permission.WRITE_EXTERNAL_STORAGE";
                        }
                        if (ContextCompat.checkSelfPermission(SnagReportDetailsActivity.this, permission) != 0) {
                            ActivityCompat.requestPermissions(SnagReportDetailsActivity.this, new String[]{permission}, 111);
                            return;
                        }
                        if (ContextCompat.checkSelfPermission(SnagReportDetailsActivity.this, permission1) == 0) {
                            if (ContextCompat.checkSelfPermission(SnagReportDetailsActivity.this, "android.permission.CAMERA") == 0) {
                                SnagReportDetailsActivity.this.chooseImage(SnagReportDetailsActivity.this);
                                return;
                            } else {
                                ActivityCompat.requestPermissions(SnagReportDetailsActivity.this, new String[]{"android.permission.CAMERA"}, 1111);
                                return;
                            }
                        }
                        ActivityCompat.requestPermissions(SnagReportDetailsActivity.this, new String[]{permission1}, 1111);
                    }
                });
                btnuploadPhoto.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.3.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v2) {
                        String permission;
                        String permission1;
                        if (Build.VERSION.SDK_INT >= 33) {
                            permission = "android.permission.READ_MEDIA_IMAGES";
                            permission1 = "android.permission.READ_MEDIA_IMAGES";
                        } else {
                            permission = "android.permission.WRITE_EXTERNAL_STORAGE";
                            permission1 = "android.permission.WRITE_EXTERNAL_STORAGE";
                        }
                        if (ContextCompat.checkSelfPermission(SnagReportDetailsActivity.this, permission) != 0) {
                            ActivityCompat.requestPermissions(SnagReportDetailsActivity.this, new String[]{permission}, 111);
                            return;
                        }
                        if (ContextCompat.checkSelfPermission(SnagReportDetailsActivity.this, permission1) == PackageManager.PERMISSION_GRANTED) {
                            if (ContextCompat.checkSelfPermission(SnagReportDetailsActivity.this, "android.permission.CAMERA") == PackageManager.PERMISSION_GRANTED) {
                                SnagReportDetailsActivity.this.chooseImage(SnagReportDetailsActivity.this);
                                return;
                            } else {
                                ActivityCompat.requestPermissions(SnagReportDetailsActivity.this, new String[]{"android.permission.CAMERA"}, 1111);
                                return;
                            }
                        }
                        ActivityCompat.requestPermissions(SnagReportDetailsActivity.this, new String[]{permission1}, 1111);
                    }
                });
                if (SnagReportDetailsActivity.this.systemDetails != null) {
                    List<String> systemdata = new ArrayList<>();
                    for (Datum d : SnagReportDetailsActivity.this.systemDetails.getData()) {
                        systemdata.add(d.getName());
                    }
                    ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<>(SnagReportDetailsActivity.this, android.R.layout.simple_spinner_item, (String[]) systemdata.toArray(new String[systemdata.size()]));
                    spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    sp_systems.setAdapter((SpinnerAdapter) spinnerArrayAdapter);
                }
                btnAdd.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.3.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v2) {
                        if (!edtusername.getText().toString().equalsIgnoreCase("")) {
                            if (SnagReportDetailsActivity.this.bmpselected != null) {
                                List<SurveyReport> srlist = new ArrayList<>();
                                String type = sp_systems.getSelectedItem().toString();
                                if (SnagReportDetailsActivity.this.map.size() > 0) {
                                    if (SnagReportDetailsActivity.this.map.containsKey(type)) {
                                        List<SurveyReport> srlist1 = SnagReportDetailsActivity.this.map.get(type);
                                        SurveyReport sr = new SurveyReport();
                                        sr.setDescription(edtusername.getText().toString());
                                        sr.setF(SnagReportDetailsActivity.this.bmpselected);
                                        srlist1.add(sr);
                                        SnagReportDetailsActivity.this.bmpselected = null;
                                        SnagReportDetailsActivity.this.imgPhoto.setImageResource(R.drawable.baseline_add_a_photo_);
                                        SnagReportDetailsActivity.this.map.put(type, srlist1);
                                        edtusername.setText("");
                                        SnagReportDetailsActivity.this.showReportData();
                                        return;
                                    }
                                    SurveyReport sr2 = new SurveyReport();
                                    sr2.setDescription(edtusername.getText().toString());
                                    sr2.setF(SnagReportDetailsActivity.this.bmpselected);
                                    srlist.add(sr2);
                                    SnagReportDetailsActivity.this.map.put(type, srlist);
                                    SnagReportDetailsActivity.this.bmpselected = null;
                                    SnagReportDetailsActivity.this.imgPhoto.setImageResource(R.drawable.baseline_add_a_photo_);
                                    edtusername.setText("");
                                    SnagReportDetailsActivity.this.showReportData();
                                    return;
                                }
                                SurveyReport sr3 = new SurveyReport();
                                sr3.setDescription(edtusername.getText().toString());
                                sr3.setF(SnagReportDetailsActivity.this.bmpselected);
                                srlist.add(sr3);
                                SnagReportDetailsActivity.this.map.put(type, srlist);
                                SnagReportDetailsActivity.this.bmpselected = null;
                                SnagReportDetailsActivity.this.imgPhoto.setImageResource(R.drawable.baseline_add_a_photo_);
                                edtusername.setText("");
                                SnagReportDetailsActivity.this.showReportData();
                                return;
                            }
                            SmallViews.showAlertWithSingle(SnagReportDetailsActivity.this, "Select image", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.3.3.1
                                @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                                public void onPositiveButtonClicked() {
                                }

                                @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                                public void onNegativeButtonClicked() {
                                }
                            });
                            return;
                        }
                        SmallViews.showAlertWithSingle(SnagReportDetailsActivity.this, "Enter Description", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.3.3.2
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
        });
    }

    /* renamed from: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        AnonymousClass2() {
        }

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
            if (ContextCompat.checkSelfPermission(SnagReportDetailsActivity.this, permission) != 0) {
                ActivityCompat.requestPermissions(SnagReportDetailsActivity.this, new String[]{permission}, 111);
                return;
            }
            if (ContextCompat.checkSelfPermission(SnagReportDetailsActivity.this, permission1) != 0) {
                ActivityCompat.requestPermissions(SnagReportDetailsActivity.this, new String[]{permission1}, 1111);
                return;
            }
            if (SnagReportDetailsActivity.this.edtSitename.getText().toString().equalsIgnoreCase("")) {
                SmallViews.showAlertWithSingle(SnagReportDetailsActivity.this, "Enter Site name", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.2.1
                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onPositiveButtonClicked() {
                    }

                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onNegativeButtonClicked() {
                    }
                });
                return;
            }
            if (SnagReportDetailsActivity.this.map.size() == 0) {
                SmallViews.showAlertWithSingle(SnagReportDetailsActivity.this, "Please Add Survey data", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.2.2
                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onPositiveButtonClicked() {
                    }

                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onNegativeButtonClicked() {
                    }
                });
                return;
            }
            SnagReportDetailsActivity.this.txtprogress.setVisibility(0);
            SurveyReportData srd = new SurveyReportData();
            srd.setLocation(SnagReportDetailsActivity.this.location);
            srd.setSitename(SnagReportDetailsActivity.this.edtSitename.getText().toString());
            srd.setWork(SnagReportDetailsActivity.this.project);
            srd.setMap(SnagReportDetailsActivity.this.map);
            Long tsLong = Long.valueOf(System.currentTimeMillis() / 1000);
            String ts = tsLong.toString();
            String path = SnagReportDetailsActivity.this.getExternalCacheDir() + "/Snagreport_" + ts + ".pdf";
            ExecutorService executor = Executors.newSingleThreadExecutor();
            Handler handler = new Handler(Looper.getMainLooper());
            executor.execute(new AnonymousClass3(handler, v, path, srd));
        }

        /* renamed from: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity$2$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            final /* synthetic */ Handler val$handler;
            final /* synthetic */ String val$path;
            final /* synthetic */ SurveyReportData val$srd;
            final /* synthetic */ View val$v;

            AnonymousClass3(Handler handler, View view, String str, SurveyReportData surveyReportData) {
                this.val$handler = handler;
                this.val$v = view;
                this.val$path = str;
                this.val$srd = surveyReportData;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.val$handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.2.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SnagReportDetailsActivity.this.progressFragment = new ProgressFragment();
                        SnagReportDetailsActivity.this.progressFragment.show(getSupportFragmentManager(), "uhiu");
                    }
                });
                try {
                    PDFUtility.createPdf(this.val$v.getContext(), new PDFListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.2.3.2
                        @Override // in.centroid.employeeworkmanagement.web.PDFListener
                        public void onPDFDocumentClose(File file) {
                            AnonymousClass3.this.val$handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.2.3.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (SnagReportDetailsActivity.this.progressFragment != null) {
                                        SnagReportDetailsActivity.this.progressFragment.dismiss();
                                    }
                                }
                            });
                            SnagReportDetailsActivity.this.uploadFileToServer(file);
                        }
                    }, SnagReportDetailsActivity.this.getSampleData(), this.val$path, true, this.val$srd);
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.e("TAG", "Error Creating Pdf");
                    this.val$handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.2.3.3
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(AnonymousClass3.this.val$v.getContext(), "Error Creating Pdf", 0).show();
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showReportData() {
        this.recycler.setLayoutManager(new LinearLayoutManager(this));
        this.recycler.setAdapter(new SnagReportAdapter(this, this.map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseImage(Context context) {
        final CharSequence[] optionsMenu = {"Take Photo", "Choose from Gallery"};
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setItems(optionsMenu, new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (optionsMenu[i].equals("Take Photo")) {




                    Intent takePicture = new Intent("android.media.action.IMAGE_CAPTURE");
                    SnagReportDetailsActivity.this.startActivityForResult(takePicture, 0);
                } else if (optionsMenu[i].equals("Choose from Gallery")) {
                    Intent pickPhoto = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    SnagReportDetailsActivity.this.startActivityForResult(pickPhoto, 1);
                }
            }
        });
        builder.show();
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
                        this.imgPhoto.setImageBitmap(converetdImage);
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
                                File f = new File(picturePath);
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                Bitmap bitmap = BitmapFactory.decodeStream(new FileInputStream(f), null, options);
                                Bitmap converetdImage2 = getResizedBitmap(bitmap, 300);
                                this.bmpselected = converetdImage2;
                                this.imgPhoto.setImageBitmap(converetdImage2);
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

    public void uploadFileToServer(final File f) {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        MultipartBody.Part filePart = MultipartBody.Part.createFormData(Annotation.FILE, f.getName(), RequestBody.create(MediaType.parse("*/*"), f));
        Call<JsonObject> call = retrofitClient.getMyApi().uploadFile(filePart);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.5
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
                        SmallViews.showSnackBar(jsonObject.getString("data"), SnagReportDetailsActivity.this.context);
                        SnagReportDetailsActivity.this.uploadWorkDetails(f, p);
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(SnagReportDetailsActivity.this.context, msg, null);
            }
        }).submitRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadWorkDetails(final File file, String filename) {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        String data = new PreferenceHelper(this).getData(Utils.PreferenceKeys.userkey);
        UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
        Call<JsonObject> call = retrofitClient.getMyApi().addProjectReport(this.workid, filename, "2", this.customerid, userDetails.getDetails().getEmployeeId() + "",description);
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.SnagReportDetailsActivity.6
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    JSONObject jsonObject = new JSONObject(msg);
                    if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                        SmallViews.showSnackBar(jsonObject.getString("data"), SnagReportDetailsActivity.this.context);
                        if (Build.VERSION.SDK_INT >= 24) {
                            Uri photoURI = FileProvider.getUriForFile(SnagReportDetailsActivity.this, SnagReportDetailsActivity.this.getApplicationContext().getPackageName() + ".provider", file);
                            Intent intent = new Intent();
                            intent.setAction("android.intent.action.VIEW");
                            intent.setDataAndType(photoURI, "*/*");
                            intent.addFlags(1);
                            SnagReportDetailsActivity.this.startActivity(intent);
                        } else {
                            Intent intent2 = new Intent();
                            intent2.setAction("android.intent.action.VIEW");
                            intent2.setDataAndType(Uri.fromFile(file), "*/*");
                            SnagReportDetailsActivity.this.startActivity(intent2);
                        }
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(SnagReportDetailsActivity.this.context, msg, null);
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
}