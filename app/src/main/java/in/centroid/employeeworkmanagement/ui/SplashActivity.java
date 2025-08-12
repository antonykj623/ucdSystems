package in.centroid.employeeworkmanagement.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.preferencehelper.PreferenceHelper;

public class SplashActivity extends AppCompatActivity {
    Thread thread = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
//getSupportActionBar().hide();
        Thread thread = new Thread(new Runnable() { // from class: in.centroid.employeeworkmanagement.ui.SplashActivity.1
            @Override // java.lang.Runnable
            public void run() {
                try {

                    Thread.sleep(3000L);
                } catch (Exception e) {
                }
                String data = new PreferenceHelper(SplashActivity.this).getData(Utils.PreferenceKeys.userkey);
                if (data.equalsIgnoreCase("")) {
                    SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) LoginActivity.class));
                    SplashActivity.this.finish();
                } else {
                    SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) MainActivity.class));
                    SplashActivity.this.finish();
                }
            }
        });
        this.thread = thread;
        thread.start();
    }
}