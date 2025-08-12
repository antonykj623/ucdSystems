package in.centroid.employeeworkmanagement.ui;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

import in.centroid.employeeworkmanagement.R;

/* loaded from: classes9.dex */
public class WebPDFActivity extends AppCompatActivity {
    String url = "";
    WebView wv1;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_pdfactivity);
//getSupportActionBar().hide();
        this.url = "https://developer.android.com/develop/ui/views/layout/webapps/webview#java";
        WebView webView = (WebView) findViewById(R.id.main);
        this.wv1 = webView;
        webView.getSettings().setLoadsImagesAutomatically(true);
        this.wv1.getSettings().setJavaScriptEnabled(true);
        this.wv1.getSettings().setSupportMultipleWindows(true);
        this.wv1.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.wv1.setScrollBarStyle(0);
        this.wv1.setWebViewClient(new MyWebClient());
        this.wv1.loadUrl(this.url);
    }

    public static class MyWebClient extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            view.loadUrl(url);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
        }
    }
}