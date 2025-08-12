package in.centroid.employeeworkmanagement.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.SurveyReport;
import java.util.List;

/* loaded from: classes7.dex */
public class SnagReportPhotoDetailsAdapter extends RecyclerView.Adapter<SnagReportPhotoDetailsAdapter.SnagReportHolder> {
    Context context;
    List<SurveyReport> srv;

    public SnagReportPhotoDetailsAdapter(Context context, List<SurveyReport> srv) {
        this.context = context;
        this.srv = srv;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SnagReportHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(this.context).inflate(R.layout.layout_srvphoto, viewGroup, false);
        return new SnagReportHolder(v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SnagReportHolder snagReportHolder, int i) {
        snagReportHolder.imageView.setImageBitmap(this.srv.get(i).getF());
        snagReportHolder.txtquote.setText(this.srv.get(i).getDescription());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.srv.size();
    }

    public class SnagReportHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ImageView imgarrow;
        TextView txtquote;

        public SnagReportHolder(View itemView) {
            super(itemView);
            this.txtquote = (TextView) itemView.findViewById(R.id.txtquote);
            this.imageView = (ImageView) itemView.findViewById(R.id.imageView);
            ImageView imageView = (ImageView) itemView.findViewById(R.id.imgarrow);
            this.imgarrow = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.SnagReportPhotoDetailsAdapter.SnagReportHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    SnagReportPhotoDetailsAdapter.this.srv.remove(SnagReportHolder.this.getAdapterPosition());
                    SnagReportPhotoDetailsAdapter.this.notifyDataSetChanged();
                }
            });
        }
    }
}