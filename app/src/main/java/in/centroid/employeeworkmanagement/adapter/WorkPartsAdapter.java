package in.centroid.employeeworkmanagement.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.workparts.Datum;
import in.centroid.employeeworkmanagement.ui.WorkDetailsActivity;
import java.util.List;

/* loaded from: classes7.dex */
public class WorkPartsAdapter extends RecyclerView.Adapter<WorkPartsAdapter.WorkPartsHolder> {
    Context context;
    List<Datum> data;

    public WorkPartsAdapter(Context context, List<Datum> data) {
        this.context = context;
        this.data = data;
    }

    public class WorkPartsHolder extends RecyclerView.ViewHolder {
        TextView txtAction;
        TextView txtSub;
        TextView txtcurrency;
        TextView txtdate;
        TextView txtprice;

        public WorkPartsHolder(View itemView) {
            super(itemView);
            this.txtSub = (TextView) itemView.findViewById(R.id.txtSub);
            this.txtcurrency = (TextView) itemView.findViewById(R.id.txtcurrency);
            TextView textView = (TextView) itemView.findViewById(R.id.txtAction);
            this.txtAction = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.WorkPartsAdapter.WorkPartsHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    ((WorkDetailsActivity) WorkPartsAdapter.this.context).editWorkParts(WorkPartsAdapter.this.data.get(WorkPartsHolder.this.getAdapterPosition()));
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WorkPartsHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_workparts, parent, false);
        return new WorkPartsHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(WorkPartsHolder holder, int position) {
        holder.txtSub.setText(this.data.get(position).getName());
        holder.txtcurrency.setText(this.data.get(position).getQty());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}