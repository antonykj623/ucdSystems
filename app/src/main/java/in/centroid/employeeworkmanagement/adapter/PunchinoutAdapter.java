package in.centroid.employeeworkmanagement.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.punchinout.Datum;
import in.centroid.employeeworkmanagement.ui.PunchinoutActivity;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* loaded from: classes7.dex */
public class PunchinoutAdapter extends RecyclerView.Adapter<PunchinoutAdapter.PunchinoutHolder> {
    Context context;
    List<Datum> data;

    public PunchinoutAdapter(Context context, List<Datum> data) {
        this.context = context;
        this.data = data;
    }

    public class PunchinoutHolder extends RecyclerView.ViewHolder {
        TextView txtquote;
        TextView txtview;

        public PunchinoutHolder(View itemView) {
            super(itemView);
            this.txtview = (TextView) itemView.findViewById(R.id.txtview);
            this.txtquote = (TextView) itemView.findViewById(R.id.txtquote);
            this.txtview.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.PunchinoutAdapter.PunchinoutHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    ((PunchinoutActivity) PunchinoutAdapter.this.context).showPuncinoutDialogbox(PunchinoutAdapter.this.data.get(PunchinoutHolder.this.getAdapterPosition()), PunchinoutAdapter.this.data.get(PunchinoutHolder.this.getAdapterPosition()).getLocation());
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public PunchinoutHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_punch, viewGroup, false);
        return new PunchinoutHolder(v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(PunchinoutHolder punchinoutHolder, int i) {
        punchinoutHolder.txtquote.setText("");
        if (this.data.get(i).getInTime() != null) {
            punchinoutHolder.txtquote.append("Punch in : " + this.data.get(i).getInTime());
        } else {
            punchinoutHolder.txtquote.append("Punch in : None");
        }
        if (this.data.get(i).getOutTime() != null) {
            punchinoutHolder.txtquote.append("\nPunch out : " + this.data.get(i).getOutTime());
        } else {
            punchinoutHolder.txtquote.append("\nPunch out : None");
        }
        String[] arr = this.data.get(i).getUpdatedAt().split("T");
        if (arr.length > 0) {
            try {
                DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                Date d1 = dateFormat.parse(arr[0]);
                DateFormat dateFormat1 = new SimpleDateFormat("dd-MM-yyyy");
                String date = dateFormat1.format(d1);
                punchinoutHolder.txtquote.append("\nDate : " + date);
            } catch (Exception e) {
            }
        }
        if (this.data.get(i).getLocation() != null) {
            punchinoutHolder.txtquote.append("\nLocation : " + this.data.get(i).getTyped_location());
            return;
        }
        punchinoutHolder.txtquote.append("\nLocation : None");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}