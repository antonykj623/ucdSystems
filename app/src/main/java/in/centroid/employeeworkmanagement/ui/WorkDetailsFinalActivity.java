package in.centroid.employeeworkmanagement.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.constants.Utils;
import in.centroid.employeeworkmanagement.domain.WorkReportForPDF;

/* loaded from: classes9.dex */
public class WorkDetailsFinalActivity extends AppCompatActivity {
    WorkReportForPDF workReportForPDF;
    String workid = "";
    String fromanother = "";
    String customerid = "";

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_work_details_final);
      //  getSupportActionBar().hide();
        this.workReportForPDF = Utils.workReportForPDF;
        this.workid = getIntent().getStringExtra("id");
        this.fromanother = getIntent().getStringExtra("fromanother");
        this.customerid = getIntent().getStringExtra("customerid");
    }
}