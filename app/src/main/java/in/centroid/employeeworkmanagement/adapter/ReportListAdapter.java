package in.centroid.employeeworkmanagement.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.reports.Datum;
import in.centroid.employeeworkmanagement.ui.dialogs.SmallViews;
import in.centroid.employeeworkmanagement.ui.progress.ProgressFragment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes7.dex */
public class ReportListAdapter extends RecyclerView.Adapter<ReportListAdapter.ReportHolder> {
    Context context;
    ProgressFragment progressFragment;
    List<Datum> reports;

    public ReportListAdapter(Context context, List<Datum> reports) {
        this.context = context;
        this.reports = reports;
    }

    public class ReportHolder extends RecyclerView.ViewHolder {
        TextView txtquote;
        TextView txtview;

        public ReportHolder(View itemView) {
            super(itemView);
            this.txtquote = (TextView) itemView.findViewById(R.id.txtquote);
            TextView textView = (TextView) itemView.findViewById(R.id.txtview);
            this.txtview = textView;
            textView.setOnClickListener(new AnonymousClass1(ReportListAdapter.this));
        }

        /* renamed from: in.centroid.employeeworkmanagement.adapter.ReportListAdapter$ReportHolder$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ ReportListAdapter val$this$0;

            AnonymousClass1(ReportListAdapter reportListAdapter) {
                this.val$this$0 = reportListAdapter;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(final View v) {
                final String baseurl = "https://ucd-ss.com/view-pdf/" + ReportListAdapter.this.reports.get(ReportHolder.this.getAdapterPosition()).getReport().getFilePath();
                try {
                    ExecutorService executor = Executors.newSingleThreadExecutor();
                    final Handler handler = new Handler(Looper.getMainLooper());
                    executor.execute(new Runnable() { // from class: in.centroid.employeeworkmanagement.adapter.ReportListAdapter.ReportHolder.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.adapter.ReportListAdapter.ReportHolder.1.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ReportListAdapter.this.progressFragment = new ProgressFragment();
                                        ReportListAdapter.this.progressFragment.show(((AppCompatActivity) v.getContext()).getSupportFragmentManager(), "uhiu");
                                    }
                                });
                                Long tsLong = Long.valueOf(System.currentTimeMillis() / 1000);
                                String ts = tsLong.toString();
                                String path = ReportListAdapter.this.context.getExternalCacheDir() + "/Snagreport_" + ts + ".pdf";
                                final File file = new File(path);
                                if (file.exists()) {
                                    file.delete();
                                    Thread.sleep(50L);
                                } else {
                                    file.createNewFile();
                                }
                                try {
                                    FileOutputStream fileOutput = new FileOutputStream(file);
                                    URL url = new URL(baseurl);
                                    HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
                                    urlConnection.connect();
                                    InputStream inputStream = urlConnection.getInputStream();
                                    byte[] buffer = new byte[1024];
                                    while (true) {
                                        int bufferLength = inputStream.read(buffer);
                                        if (bufferLength > 0) {
                                            fileOutput.write(buffer, 0, bufferLength);
                                        } else {
                                            fileOutput.close();
                                            handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.adapter.ReportListAdapter.ReportHolder.1.1.2
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    ReportListAdapter.this.progressFragment.dismiss();
                                                    if (Build.VERSION.SDK_INT >= 24) {
                                                        Uri photoURI = FileProvider.getUriForFile(ReportListAdapter.this.context, ReportListAdapter.this.context.getApplicationContext().getPackageName() + ".provider", file);
                                                        Intent intent = new Intent();
                                                        intent.setAction("android.intent.action.VIEW");
                                                        intent.setDataAndType(photoURI, "*/*");
                                                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                                                        ReportListAdapter.this.context.startActivity(intent);
                                                        return;
                                                    }
                                                    Intent intent2 = new Intent();
                                                    intent2.setAction("android.intent.action.VIEW");
                                                    intent2.setDataAndType(Uri.fromFile(file), "*/*");
                                                    ReportListAdapter.this.context.startActivity(intent2);
                                                }
                                            });
                                            return;
                                        }
                                    }
                                } catch (IOException e) {
                                    e.printStackTrace();
                                    handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.adapter.ReportListAdapter.ReportHolder.1.1.3
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ReportListAdapter.this.progressFragment.dismiss();
                                            SmallViews.showAlertWithSingle(ReportListAdapter.this.context, "Error on Pdf view", null);
                                        }
                                    });
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                Log.e("TAG", "Error Creating Pdf");
                                handler.post(new Runnable() { // from class: in.centroid.employeeworkmanagement.adapter.ReportListAdapter.ReportHolder.1.1.4
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ReportListAdapter.this.progressFragment.dismiss();
                                        SmallViews.showAlertWithSingle(ReportListAdapter.this.context, "Error on Pdf view", null);
                                    }
                                });
                            }
                        }
                    });
                } catch (Exception e) {
                    SmallViews.showAlertWithSingle(ReportListAdapter.this.context, "Cannot load pdf in browser", null);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ReportHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_reportlist, viewGroup, false);
        return new ReportHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ReportHolder reportHolder, int i) {
        reportHolder.txtquote.setText("");
        String[] arr = this.reports.get(i).getReport().getCreatedAt().split(" ");
        if (!this.reports.get(i).getReport().getProjectId().equals(0)) {
            reportHolder.txtquote.append("Work ID : " + this.reports.get(i).getReport().getProjectId());
        }
        if (arr.length > 0) {
            try {
                DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                Date d1 = dateFormat.parse(arr[0]);
                DateFormat dateFormat1 = new SimpleDateFormat("dd-MM-yyyy");
                String date = dateFormat1.format(d1);
                reportHolder.txtquote.append("\n Created Date : " + date);
            } catch (Exception e) {
            }
        }
        if (this.reports.get(i).getProjectdetails().size() > 0) {
            reportHolder.txtquote.append("\n" + this.reports.get(i).getProjectdetails().get(0).getProjectName() + "\n" + this.reports.get(i).getProjectdetails().get(0).getDescription());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.reports.size();
    }
}