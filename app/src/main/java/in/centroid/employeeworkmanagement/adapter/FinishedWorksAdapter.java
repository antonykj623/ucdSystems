package in.centroid.employeeworkmanagement.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.projects.Datum;
import in.centroid.employeeworkmanagement.ui.MaintananceReportByImageActivity;
import in.centroid.employeeworkmanagement.ui.WorkDetailsActivity;
import in.centroid.employeeworkmanagement.ui.dialogs.SmallViews;
import java.util.List;

/* loaded from: classes7.dex */
public class FinishedWorksAdapter extends RecyclerView.Adapter<FinishedWorksAdapter.WorksHolder> {
    Context context;
    List<Datum> data;
    int from = 0;

    public FinishedWorksAdapter(Context context, List<Datum> data) {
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
            textView.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.FinishedWorksAdapter.WorksHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    FinishedWorksAdapter.this.showConfirmAlert(FinishedWorksAdapter.this.data.get(WorksHolder.this.getAdapterPosition()));
                }
            });
            this.imgarrow.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.FinishedWorksAdapter.WorksHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    FinishedWorksAdapter.this.showConfirmAlert(FinishedWorksAdapter.this.data.get(WorksHolder.this.getAdapterPosition()));
                }
            });
            this.imageView.setOnClickListener(new View.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.FinishedWorksAdapter.WorksHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    FinishedWorksAdapter.this.showConfirmAlert(FinishedWorksAdapter.this.data.get(WorksHolder.this.getAdapterPosition()));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showConfirmAlert(final Datum dt) {
        final CharSequence[] choice = {"By Choose photo from gallery", "By typing text"};
        AlertDialog.Builder alert = new AlertDialog.Builder(this.context);
        alert.setTitle("Report Type");
        alert.setSingleChoiceItems(choice, -1, new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.FinishedWorksAdapter.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                CharSequence[] charSequenceArr = choice;
                if (charSequenceArr[which] == "By Choose photo from gallery") {
                    FinishedWorksAdapter.this.from = 1;
                } else if (charSequenceArr[which] == "By typing text") {
                    FinishedWorksAdapter.this.from = 2;
                }
            }
        });
        alert.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.adapter.FinishedWorksAdapter.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (FinishedWorksAdapter.this.from == 0) {
                    SmallViews.showAlertWithSingle(FinishedWorksAdapter.this.context, "Select one choice", null);
                    return;
                }
                if (FinishedWorksAdapter.this.from == 1) {
                    Intent i = new Intent(FinishedWorksAdapter.this.context, (Class<?>) MaintananceReportByImageActivity.class);
                    i.putExtra("id", dt.getId() + "");
                    i.putExtra("data", dt);
                    i.putExtra("worktype", "1");
                    i.putExtra("fromanother", "0");
                    i.putExtra("customerid", dt.getCustomerId() + "");
                    i.putExtra("description", dt.getDescription() + "");
                    FinishedWorksAdapter.this.context.startActivity(i);
                    return;
                }
                if (FinishedWorksAdapter.this.from == 2) {
                    Intent i2 = new Intent(FinishedWorksAdapter.this.context, (Class<?>) WorkDetailsActivity.class);
                    i2.putExtra("id", dt.getId() + "");
                    i2.putExtra("fromanother", "0");
                    i2.putExtra("customerid", dt.getCustomerId() + "");
                    FinishedWorksAdapter.this.context.startActivity(i2);
                }
            }
        });
        alert.show();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WorksHolder onCreateViewHolder(ViewGroup parent, int i) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_works, parent, false);
        return new WorksHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(WorksHolder holder, int position) {
        holder.txtquote.setText("Work ID : " + this.data.get(position).getId() + "\nName : " + this.data.get(position).getProjectName() + "\nDescription :" + this.data.get(position).getDescription() + "\nLocation : " + this.data.get(position).getLocationDetails());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}