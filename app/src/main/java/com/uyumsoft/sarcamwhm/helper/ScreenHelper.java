package com.uyumsoft.sarcamwhm.helper;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.InputType;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Toast;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;

public class ScreenHelper {

    public static final int REQUEST_IMAGE_CAPTURE = 1;
    public static final int SELECT_FILE = 2;

    public static void showInput(Context context, String text, String title, final onPositiveListener positiveListener, int inputType) {

        if (text == null)
            return;

        try {
            final EditText input = new EditText(context);
            if (inputType > 0) {
                input.setInputType(inputType);
            } else {
                input.setInputType(InputType.TYPE_CLASS_TEXT);
            }
            AlertDialog.Builder dialog = new AlertDialog.Builder(context);
            dialog.setTitle(title);
            dialog.setIcon(R.drawable.ic_launcher_background);
            dialog.setCancelable(false);
            dialog.setMessage(text);
            dialog.setView(input);
            dialog.setNegativeButton("İptal", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int whichButton) {
                    dialog.dismiss();
                }
            });
            dialog.setPositiveButton("Tamam", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int whichButton) {
                    if (positiveListener != null)
                        positiveListener.onPositiveButton(0, input.getText().toString());
                    dialog.dismiss();
                }
            }).create().show();
        } catch (Exception e) {
            Log.e("showAlert", e.getMessage());
        }
    }

    public static void showAlert(Context context, String text, String title, final onPositiveListener positiveListener) {

        if (text == null)
            return;

        System.err.println("showAlert-" + text);

        try {
            AlertDialog.Builder dialog = new AlertDialog.Builder(context);
            dialog.setTitle(title);
            dialog.setIcon(R.drawable.ic_launcher_background);
            dialog.setCancelable(false);
            dialog.setMessage(text);
            dialog.setNegativeButton("İptal", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int whichButton) {
                    dialog.dismiss();
                }
            });
            dialog.setPositiveButton("Tamam", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int whichButton) {
                    if (positiveListener != null)
                        positiveListener.onPositiveButton(0, "");
                    dialog.dismiss();
                }
            }).create().show();
        } catch (Exception e) {
            Log.e("showAlert", e.getMessage());
        }
    }

    public static void showAlert(Context context, String text, String title, final onPositiveListener positiveListener, final onPositiveListener negativeListener) {

        if (text == null)
            return;

        System.err.println("showAlert-" + text);

        try {
            AlertDialog.Builder dialog = new AlertDialog.Builder(context);
            dialog.setTitle(title);
            dialog.setIcon(R.drawable.ic_launcher_background);
            dialog.setCancelable(false);
            dialog.setMessage(text);
            dialog.setNegativeButton("İptal", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int whichButton) {
                    if (negativeListener != null) negativeListener.onPositiveButton(0, "");
                    dialog.dismiss();
                }
            });
            dialog.setPositiveButton("Tamam", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int whichButton) {
                    if (positiveListener != null)
                        positiveListener.onPositiveButton(0, "");
                    dialog.dismiss();
                }
            }).create().show();
        } catch (Exception e) {
            Log.e("showAlert", e.getMessage());
        }
    }

    public static void showLongToastMessage(Context activity, String message) {
        Toast.makeText(activity, message, Toast.LENGTH_LONG).show();
    }

    public static void showShortToastMessage(Context activity, String message) {
        Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
    }

    public static void showAlert(Context context, String text, String title) {

        if (text == null)
            return;

        try {
            AlertDialog.Builder dialog = new AlertDialog.Builder(context);
            dialog.setTitle(title);
            dialog.setIcon(R.mipmap.ic_launcher);
            dialog.setCancelable(false);
            dialog.setMessage(text);
            dialog.setNegativeButton("Tamam", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int whichButton) {
                    dialog.dismiss();
                }
            }).create().show();
        } catch (Exception e) {
            Log.e("showAlert", e.getMessage());
        }
    }

    public static void showError(Context context, Exception exception, String title) {

        if (exception == null)
            return;

        try {
            StringBuffer report = new StringBuffer();

            StackTraceElement[] arr = exception.getStackTrace();
            report.append(exception.toString() + "\n\n");
            for (int i = 0; i < arr.length; i++) {
                report.append("    " + arr[i].toString() + "\n");
            }
            report.append("-------------------------------\n\n");

            report.append("--------- Cause ---------\n\n");
            Throwable cause = exception.getCause();
            if (cause != null) {
                report.append(cause.toString() + "\n\n");
                arr = cause.getStackTrace();
                for (int i = 0; i < arr.length; i++) {
                    report.append("    " + arr[i].toString() + "\n");
                }
            }
            AlertDialog.Builder dialog = new AlertDialog.Builder(context);
            dialog.setTitle(title);
            dialog.setIcon(android.R.drawable.ic_dialog_dialer);
            dialog.setCancelable(false);
            dialog.setMessage(report.toString());
            dialog.setNegativeButton("Tamam", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int whichButton) {
                    dialog.dismiss();
                }
            }).create().show();
        } catch (Exception e) {
            Log.e("showAlert", e.getMessage());
        }
    }

    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
