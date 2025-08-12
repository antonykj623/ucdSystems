package in.centroid.employeeworkmanagement.ui.dialogs;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

/* loaded from: classes3.dex */
public class SmallViews {
    public static void showAlertWithSingle(Context context, String msg, final DialogEventListener dialogEventListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(msg);
        builder.setCancelable(false);
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: in.centroid.employeeworkmanagement.ui.dialogs.SmallViews.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (dialogEventListener != null) {
                    dialogInterface.dismiss();
                    dialogEventListener.onPositiveButtonClicked();
                }
            }
        });
        builder.show();
    }

    public static void showSnackBar(String msg, Context context) {
        Snackbar snackbar = Snackbar.make(((AppCompatActivity) context).findViewById(R.id.content), msg, 0);
        snackbar.show();
    }
}