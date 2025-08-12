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
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.itextpdf.text.Annotation;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.domain.UserDetails;
import in.centroid.employeeworkmanagement.domain.projects.Datum;
import in.centroid.employeeworkmanagement.pdfutils.PDFWithImageCreator;
import in.centroid.employeeworkmanagement.preferencehelper.PreferenceHelper;
import in.centroid.employeeworkmanagement.ui.dialogs.SmallViews;
import in.centroid.employeeworkmanagement.ui.progress.ProgressFragment;
import in.centroid.employeeworkmanagement.web.CommonApiClient;
import in.centroid.employeeworkmanagement.web.PDFListener;
import in.centroid.employeeworkmanagement.web.ResponseListener;
import in.centroid.employeeworkmanagement.web.RetrofitClient;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;

/* loaded from: classes9.dex */
public class MaintananceReportByImageActivity extends AppCompatActivity {
    Button btnreportimage;
    Button btnupload;
    Context context;
    Datum data;
    ImageView imgback;
    ImageView imgworkreport;
    ProgressFragment progressFragment;
    TextView txtwork;
    TextView txtworkdetails;
    String workid = "";
    String fromanother = "";
    String customerid = "";
    String worktype = "";
    Bitmap bmpselected = null;

    String description="";

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maintanance_report_by_image);
       // getSupportActionBar().hide();
        this.context = this;
        this.workid = getIntent().getStringExtra("id");
        this.fromanother = getIntent().getStringExtra("fromanother");
        this.customerid = getIntent().getStringExtra("customerid");
        this.worktype = getIntent().getStringExtra("worktype");
        this.description=getIntent().getStringExtra("description");
        this.data = (Datum) getIntent().getSerializableExtra("data");
//        this.description=getIntent().getStringExtra("description");
        this.btnupload = (Button) findViewById(R.id.btnupload);
        this.btnreportimage = (Button) findViewById(R.id.btnreportimage);
        this.imgworkreport = (ImageView) findViewById(R.id.imgworkreport);
        this.imgback = (ImageView) findViewById(R.id.imgback);
        this.txtwork = (TextView) findViewById(R.id.txtwork);
        this.txtworkdetails = (TextView) findViewById(R.id.txtworkdetails);
        this.txtwork.append("# " + this.workid);
        this.txtworkdetails.setText("Project Name : " + this.data.getProjectName() + "\nDescription : " + this.data.getDescription() + "\nLocation : " + this.data.getLocationDetails() + "\n");
        this.imgback.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                MaintananceReportByImageActivity.this.getOnBackPressedDispatcher().onBackPressed();
            }
        });
        this.btnupload.setOnClickListener(new AnonymousClass2());
        this.btnreportimage.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity.3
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
                if (ContextCompat.checkSelfPermission(MaintananceReportByImageActivity.this, permission) != 0) {
                    ActivityCompat.requestPermissions(MaintananceReportByImageActivity.this, new String[]{permission}, 111);
                } else if (ContextCompat.checkSelfPermission(MaintananceReportByImageActivity.this, permission1) != 0) {
                    ActivityCompat.requestPermissions(MaintananceReportByImageActivity.this, new String[]{permission1}, 1111);
                } else {
                    MaintananceReportByImageActivity maintananceReportByImageActivity = MaintananceReportByImageActivity.this;
                    maintananceReportByImageActivity.chooseImage(maintananceReportByImageActivity);
                }
            }
        });
    }

    /* renamed from: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (MaintananceReportByImageActivity.this.bmpselected != null) {
                ExecutorService executor = Executors.newSingleThreadExecutor();
                Handler handler = new Handler(Looper.getMainLooper());
                executor.execute(new AnonymousClass1(handler, v));
                return;
            }
            SmallViews.showAlertWithSingle(MaintananceReportByImageActivity.this.context, "Select Photo", null);
        }

        /* renamed from: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity$2$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ Handler val$handler;
            final /* synthetic */ View val$v;

            AnonymousClass1(Handler handler, View view) {
                this.val$handler = handler;
                this.val$v = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.val$handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity.2.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MaintananceReportByImageActivity.this.progressFragment = new ProgressFragment();
                            MaintananceReportByImageActivity.this.progressFragment.show(getSupportFragmentManager(), "uhiu");
                        }
                    });
                    Long tsLong = Long.valueOf(System.currentTimeMillis() / 1000);
                    String ts = tsLong.toString();
                    String path = MaintananceReportByImageActivity.this.getExternalCacheDir() + "/Snagreport_" + ts + ".pdf";
                    PDFWithImageCreator pdfWorkReport = new PDFWithImageCreator();
                    pdfWorkReport.createPdf(MaintananceReportByImageActivity.this.bmpselected, this.val$v.getContext(), new PDFListener() { // from class: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity.2.1.2
                        @Override // in.centroid.employeeworkmanagement.web.PDFListener
                        public void onPDFDocumentClose(File file) {
                            AnonymousClass1.this.val$handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity.2.1.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (MaintananceReportByImageActivity.this.progressFragment != null) {
                                        MaintananceReportByImageActivity.this.progressFragment.dismiss();
                                    }
                                }
                            });
                            MaintananceReportByImageActivity.this.uploadFileToServer(file);
                        }
                    }, path, true);
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.e("TAG", "Error Creating Pdf");
                    Toast.makeText(this.val$v.getContext(), "Error Creating Pdf", 0).show();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseImage(Context context) {
        final CharSequence[] optionsMenu = {"Take Photo", "Choose from Gallery"};
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setItems(optionsMenu, new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (optionsMenu[i].equals("Take Photo")) {
                    Intent takePicture = new Intent("android.media.action.IMAGE_CAPTURE");
                    MaintananceReportByImageActivity.this.startActivityForResult(takePicture, 0);
                } else if (optionsMenu[i].equals("Choose from Gallery")) {
                    Intent pickPhoto = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    MaintananceReportByImageActivity.this.startActivityForResult(pickPhoto, 1);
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
                        Bitmap resizedBitmap = getResizedBitmap((Bitmap) data.getExtras().get("data"), Utils.ResponseStatus.badrequest);
                        this.bmpselected = resizedBitmap;
                        this.imgworkreport.setImageBitmap(resizedBitmap);
                        this.imgworkreport.setVisibility(0);
                        this.btnupload.setVisibility(0);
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
                                Bitmap resizedBitmap2 = getResizedBitmap(bitmap, Utils.ResponseStatus.badrequest);
                                this.bmpselected = resizedBitmap2;
                                this.imgworkreport.setImageBitmap(resizedBitmap2);
                                this.imgworkreport.setVisibility(0);
                                this.btnupload.setVisibility(0);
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
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity.5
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
                        SmallViews.showSnackBar(jsonObject.getString("data"), MaintananceReportByImageActivity.this.context);
                        MaintananceReportByImageActivity.this.uploadWorkDetails(f, p);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(MaintananceReportByImageActivity.this.context, msg, null);
            }
        }).submitRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadWorkDetails(final File file, String filename) {
        RetrofitClient retrofitClient = RetrofitClient.getInstance();
        String data = new PreferenceHelper(this).getData(Utils.PreferenceKeys.userkey);
        UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(data, UserDetails.class);
        Call<JsonObject> call = retrofitClient.getMyApi().addProjectReport(this.workid, filename, this.worktype, this.customerid, userDetails.getDetails().getEmployeeId() + "",this.data.getDescription());
        new CommonApiClient(true, call, false, this.context, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity.6
            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onSuccess(String msg, int code) {
                try {
                    JSONObject jsonObject = new JSONObject(msg);
                    if (jsonObject.getString(NotificationCompat.CATEGORY_STATUS).equalsIgnoreCase("1")) {
                        SmallViews.showSnackBar(jsonObject.getString("data"), MaintananceReportByImageActivity.this.context);
                        if (Build.VERSION.SDK_INT >= 24) {
                            Uri photoURI = FileProvider.getUriForFile(MaintananceReportByImageActivity.this, MaintananceReportByImageActivity.this.getApplicationContext().getPackageName() + ".provider", file);
                            Intent intent = new Intent();
                            intent.setAction("android.intent.action.VIEW");
                            intent.setDataAndType(photoURI, "*/*");
                            intent.addFlags(1);
                            MaintananceReportByImageActivity.this.startActivity(intent);
                        } else {
                            Intent intent2 = new Intent();
                            intent2.setAction("android.intent.action.VIEW");
                            intent2.setDataAndType(Uri.fromFile(file), "*/*");
                            MaintananceReportByImageActivity.this.startActivity(intent2);
                        }
                    }
                } catch (Exception e) {
                }
            }

            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
            public void onFailure(String msg, int code) {
                SmallViews.showAlertWithSingle(MaintananceReportByImageActivity.this.context, msg, null);
            }
        }).submitRequest();
    }
}