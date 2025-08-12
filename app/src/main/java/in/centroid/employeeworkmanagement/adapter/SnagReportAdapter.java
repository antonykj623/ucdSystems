package in.centroid.employeeworkmanagement.adapter;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.SurveyReport;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class SnagReportAdapter extends RecyclerView.Adapter<SnagReportAdapter.SnagHolder> {
    Context context;
    Map<String, List<SurveyReport>> sreport;

    public SnagReportAdapter(Context context, Map<String, List<SurveyReport>> sreport) {
        this.context = context;
        this.sreport = sreport;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SnagHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_snagreport, viewGroup, false);
        return new SnagHolder(v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SnagHolder snagHolder, int i) {
        String firstKey = this.sreport.keySet().toArray()[i].toString();
        snagHolder.txtquote.setText(firstKey);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.sreport.size();
    }

    public class SnagHolder extends RecyclerView.ViewHolder {
        ImageView imgarrow;
        TextView txtquote;

        public SnagHolder(View itemView) {
            super(itemView);
            this.imgarrow = (ImageView) itemView.findViewById(R.id.imgarrow);
            TextView textView = (TextView) itemView.findViewById(R.id.txtquote);
            this.txtquote = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.SnagReportAdapter.SnagHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    String firstKey = SnagReportAdapter.this.sreport.keySet().toArray()[SnagHolder.this.getAdapterPosition()].toString();
                    SnagReportAdapter.this.showDetails(firstKey, SnagReportAdapter.this.sreport.get(firstKey));
                }
            });
            this.imgarrow.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.SnagReportAdapter.SnagHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    String firstKey = SnagReportAdapter.this.sreport.keySet().toArray()[SnagHolder.this.getAdapterPosition()].toString();
                    SnagReportAdapter.this.showDetails(firstKey, SnagReportAdapter.this.sreport.get(firstKey));
                }
            });
        }
    }

    public void showDetails(String key, List<SurveyReport> srcp) {
        Dialog dialog = new Dialog(this.context);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.layout_snagreportphotodetails);
        TextView txtquote = (TextView) dialog.findViewById(R.id.txtquote);
        txtquote.setText(key);
        RecyclerView recycler = (RecyclerView) dialog.findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this.context));
        recycler.setAdapter(new SnagReportPhotoDetailsAdapter(this.context, srcp));
        Window window = dialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        wlp.gravity = 17;
        wlp.flags &= -5;
        window.setAttributes(wlp);
        dialog.getWindow().setLayout(-1, -1);
        dialog.show();
    }
}