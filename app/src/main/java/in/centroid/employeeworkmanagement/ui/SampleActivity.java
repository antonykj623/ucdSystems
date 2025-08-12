package in.centroid.employeeworkmanagement.ui;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.ui.progress.ProgressFragment;
import in.centroid.employeeworkmanagement.web.PDFListener;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class SampleActivity extends AppCompatActivity implements PDFListener {
    Button button;
    ProgressFragment progressFragment;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sample);
        this.button = (Button) findViewById(R.id.button);
    }

    private List<String[]> getSampleData() {
        List<String[]> temp = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            temp.add(new String[]{"C1-R" + (i + 1), "C2-R" + (i + 1), "C3-R" + (i + 2)});
        }
        return temp;
    }

    @Override // in.centroid.employeeworkmanagement.web.PDFListener
    public void onPDFDocumentClose(File file) {
    }
}