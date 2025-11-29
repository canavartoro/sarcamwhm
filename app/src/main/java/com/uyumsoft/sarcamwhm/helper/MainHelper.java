package com.uyumsoft.sarcamwhm.helper;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import com.uyumsoft.sarcamwhm.models.*;

import com.google.gson.Gson;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.SoapFault;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapPrimitive;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;


public class MainHelper {
    private static String TAG = "warehousemanagement.uyumsoft.com.warehousemanagement.webservicehelper";
    private final String NAMESPACE = "http://tempuri.org/";
    //private static String URL = "http://192.168.34.104/IzmirGazWMWebService/IzmirGazWS.asmx";
    //private static String URL = "http://192.168.43.40/IzmirGazWMWebService/IzmirGazWS.asmx";
    //private static String URL = "http://176.235.252.195:10035";
    private static String URL = "http://192.168.1.166/YesilayWebService/";
    private static String URLPref = "/Service.asmx";
    private static Context c;
    private static String SOAP_ACTION = "http://tempuri.org/GetBranchList";
    public static String METHOD_NAME = "GetBranchList";
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;

    public String CallHttp(String MethodName, List<PropertyInfo> parameters) {
        URL = URLStatic.getURL();
        SoapObject soap = new SoapObject(NAMESPACE, MethodName);
        //request.addProperty("Celsius", "48"); // adding method property here serially
        if (parameters != null && !(parameters.isEmpty())) {
            for (PropertyInfo property : parameters) {
                soap.addProperty(property);
            }
        }
        SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        envelope.dotNet = true;
        //envelope.implicitTypes = true;
        envelope.setOutputSoapObject(soap);


        HttpTransportSE httpTransport = new HttpTransportSE(URL + URLPref);
        httpTransport.debug = true;

        HttpTransportSE http = new HttpTransportSE(URL + URLPref, 600000);
        try {
            http.call(NAMESPACE + METHOD_NAME, envelope);
            Object response = envelope.bodyIn;

            if (response instanceof SoapFault) {
                SoapFault soapFault = (SoapFault) response;
                if (soapFault != null) {
                    ServiceResultModel<Boolean> resultModel = new ServiceResultModel<Boolean>();
                    resultModel.Success = false;
                    resultModel.ErrorMessage = soapFault.getMessage();
                    return new Gson().toJson(resultModel);
                }
            } else if (response instanceof SoapObject) {
                SoapObject soapObject = (SoapObject) response;
                if (soapObject != null && soapObject.hasProperty(MethodName + "Result")) {
                    return soapObject.getProperty(MethodName + "Result").toString();
                } else {
                    return null;
                }
            } else if (response instanceof SoapPrimitive) {
                SoapPrimitive soapPrimitive = (SoapPrimitive) response;
                ServiceResultModel<Boolean> resultModel = new ServiceResultModel<Boolean>();
                resultModel.Success = true;
                resultModel.ErrorMessage = soapPrimitive.toString();
                return new Gson().toJson(resultModel);
            }

            return null;
//            SoapObject so = (SoapObject) response;
//            if (so != null && so.hasProperty(MethodName + "Result")) {
//                return so.getProperty(MethodName + "Result").toString();
//            } else {
//                return null;
//            }
        } catch (Exception e) {
            ServiceResultModel<Boolean> resultModel = new ServiceResultModel<Boolean>();
            resultModel.Success = false;
            resultModel.ErrorMessage = e.getMessage();
            return new Gson().toJson(resultModel);
        }
    }

    public void CallToastMessage(Context activity, String message) {
       /* AlertDialog.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            builder = new AlertDialog.Builder(activity, android.R.style.Theme_Material_Dialog_Alert);
        } else {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setTitle("UYARI")
                .setMessage(message)
                .setNeutralButton("TAMAM",new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                })
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();*/
        CharSequence text = message;
        int duration = Toast.LENGTH_LONG;
        Toast toast = Toast.makeText(activity, text, duration);
        toast.show();
    }

    public void CallToastMessage(Context activity, String message, int duration) {
       /* AlertDialog.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            builder = new AlertDialog.Builder(activity, android.R.style.Theme_Material_Dialog_Alert);
        } else {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setTitle("UYARI")
                .setMessage(message)
                .setNeutralButton("TAMAM",new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                })
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();*/
        CharSequence text = message;
        Toast toast = Toast.makeText(activity, text, duration);
        toast.show();
    }

    public void CallAlertMessage(Context activity, String message) {

        new AlertDialog.Builder(activity)
                .setTitle("Uyarı")
                .setMessage(message)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setCancelable(false)
                .setPositiveButton("Tamam", (dialog, whichButton) -> {

                })
                .show();
    }

    public void DeleteDialogHepler(Context activity, String Title, String message, final Runnable callback) {
        new AlertDialog.Builder(activity)
                .setTitle(Title)
                .setMessage(message)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Evet", (dialog, whichButton) -> callback.run())
                .setNegativeButton("Hayır", null).show();
    }

    public String currentDateTime() {
        Date date = Calendar.getInstance().getTime();
        DateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
        String strDate = dateFormat.format(date);
        return strDate;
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
