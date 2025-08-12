package in.centroid.employeeworkmanagement.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.Datum;
import java.util.List;

/* loaded from: classes7.dex */
public class WorksAdapter extends RecyclerView.Adapter<WorksAdapter.WorksHolder> {
    Context context;
    List<Datum> data;

    public WorksAdapter(Context context, List<Datum> data) {
        this.context = context;
        this.data = data;
    }

    public class WorksHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ImageView imgarrow;
        TextView txtquote;

        public WorksHolder(View itemView) {
            super(itemView);
            this.imgarrow = (ImageView) itemView.findViewById(R.id.imgarrow);
            this.imageView = (ImageView) itemView.findViewById(R.id.imageView);
            TextView textView = (TextView) itemView.findViewById(R.id.txtquote);
            this.txtquote = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.WorksAdapter.WorksHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            this.imgarrow.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.WorksAdapter.WorksHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            this.imageView.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.WorksAdapter.WorksHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WorksHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_works, parent, false);
        return new WorksHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(WorksHolder holder, int position) {
        String startdate = "None";
        if (this.data.get(position).getStartedAt() != null) {
            startdate = this.data.get(position).getStartedAt();
        }
        String enddate = this.data.get(position).getFinishedAt() != null ? this.data.get(position).getFinishedAt() : "None";
        holder.txtquote.setText(" Work ID : " + this.data.get(position).getProjectId() + "\n Start Date : " + startdate + "\n Finish Date :" + enddate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}