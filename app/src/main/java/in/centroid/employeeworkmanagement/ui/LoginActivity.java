package in.centroid.employeeworkmanagement.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.data.LoginPostData;
import in.centroid.employeeworkmanagement.domain.UserDetails;
import in.centroid.employeeworkmanagement.preferencehelper.PreferenceHelper;
import in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener;
import in.centroid.employeeworkmanagement.ui.dialogs.SmallViews;
import in.centroid.employeeworkmanagement.web.CommonApiClient;
import in.centroid.employeeworkmanagement.web.ResponseListener;
import in.centroid.employeeworkmanagement.web.RetrofitClient;
import retrofit2.Call;

public class LoginActivity extends AppCompatActivity {
    Button btnlogin;
    EditText edtpassword;
    EditText edtusername;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login2);
       // getSupportActionBar().hide();
        this.btnlogin = (Button) findViewById(R.id.btnlogin);
        this.edtusername = (EditText) findViewById(R.id.edtusername);
        this.edtpassword = (EditText) findViewById(R.id.edtpassword);
        this.btnlogin.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.LoginActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!LoginActivity.this.edtusername.getText().toString().equalsIgnoreCase("")) {
                    if (!LoginActivity.this.edtpassword.getText().toString().equalsIgnoreCase("")) {
                        LoginPostData data = new LoginPostData();
                        data.setEmail(LoginActivity.this.edtusername.getText().toString());
                        data.setPassword(LoginActivity.this.edtpassword.getText().toString());
                        RetrofitClient retrofitClient = RetrofitClient.getInstance();
                        Call<JsonObject> call = retrofitClient.getMyApi().login(data);
                        new CommonApiClient(true, call, false, LoginActivity.this, new ResponseListener() { // from class: in.centroid.employeeworkmanagement.ui.LoginActivity.1.1
                            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                            public void onSuccess(String msg, int code) {
                                try {
                                    Log.e("TAAG", msg);
                                    UserDetails userDetails = (UserDetails) new GsonBuilder().create().fromJson(msg, UserDetails.class);
                                    if (userDetails.getDetails() != null) {
                                        new PreferenceHelper(LoginActivity.this).putData(Utils.PreferenceKeys.userkey, msg);
                                        LoginActivity.this.startActivity(new Intent(LoginActivity.this, (Class<?>) MainActivity.class));
                                    }
                                } catch (Exception e) {
                                }
                            }

                            @Override // in.centroid.employeeworkmanagement.web.ResponseListener
                            public void onFailure(String msg, int code) {
                                SmallViews.showAlertWithSingle(LoginActivity.this, msg, null);
                            }
                        }).submitRequest();
                        return;
                    }
                    SmallViews.showAlertWithSingle(LoginActivity.this, "Enter password", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.LoginActivity.1.2
                        @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                        public void onPositiveButtonClicked() {
                        }

                        @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                        public void onNegativeButtonClicked() {
                        }
                    });
                    return;
                }
                SmallViews.showAlertWithSingle(LoginActivity.this, "Enter username", new DialogEventListener() { // from class: in.centroid.employeeworkmanagement.ui.LoginActivity.1.3
                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onPositiveButtonClicked() {
                    }

                    @Override // in.centroid.employeeworkmanagement.ui.dialogs.DialogEventListener
                    public void onNegativeButtonClicked() {
                    }
                });
            }
        });
    }
}