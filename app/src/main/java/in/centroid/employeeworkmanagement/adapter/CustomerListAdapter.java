package in.centroid.employeeworkmanagement.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.customer.Datum;
import java.util.List;

/* loaded from: classes7.dex */
public class CustomerListAdapter extends BaseAdapter {
    Context context;
    List<Datum> data;

    public CustomerListAdapter(Context context, List<Datum> data) {
        this.context = context;
        this.data = data;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.data.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.data.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater layoutInflater = (LayoutInflater) this.context.getSystemService("layout_inflater");
        View view = layoutInflater.inflate(R.layout.layout_customerlist, parent, false);
        TextView textView = (TextView) view.findViewById(R.id.textView);
        textView.setText(this.data.get(position).getCompanyName() + " " + this.data.get(position).getAddress());
        return view;
    }
}