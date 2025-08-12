package in.centroid.employeeworkmanagement.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.systems.Datum;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class SystemDetailsAdapter extends RecyclerView.Adapter<SystemDetailsAdapter.SystemHolder> {
    Context context;
    List<Datum> data;

    public SystemDetailsAdapter(Context context, List<Datum> data) {
        this.context = context;
        this.data = data;
    }

    public class SystemHolder extends RecyclerView.ViewHolder {
        CheckBox cb;

        public SystemHolder(View itemView) {
            super(itemView);
            CheckBox checkBox = (CheckBox) itemView.findViewById(R.id.cb);
            this.cb = checkBox;
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.centroid.employeeworkmanagement.adapter.SystemDetailsAdapter.SystemHolder.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked) {
                        SystemDetailsAdapter.this.data.get(SystemHolder.this.getAdapterPosition()).setSelected(1);
                    } else {
                        SystemDetailsAdapter.this.data.get(SystemHolder.this.getAdapterPosition()).setSelected(0);
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SystemHolder onCreateViewHolder(ViewGroup parent, int i) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_systemdata, parent, false);
        return new SystemHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SystemHolder systemHolder, int i) {
        systemHolder.cb.setText(this.data.get(i).getName());
        if (this.data.get(i).getSelected() == 1) {
            systemHolder.cb.setChecked(true);
        } else {
            systemHolder.cb.setChecked(false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public List<Datum> getSelectedSystemDetails() {
        List<Datum> data1 = new ArrayList<>();
        for (Datum d : this.data) {
            if (d.getSelected() == 1) {
                data1.add(d);
            }
        }
        return data1;
    }

    public List<Datum> getAllSystemDetails() {
        List<Datum> data1 = new ArrayList<>();
        for (Datum d : this.data) {
            data1.add(d);
        }
        return data1;
    }
}