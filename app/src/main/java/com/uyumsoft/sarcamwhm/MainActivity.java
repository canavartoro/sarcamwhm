package com.uyumsoft.sarcamwhm;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.activities.ErrorActivity;
import com.uyumsoft.sarcamwhm.activities.MainMenu;
import com.uyumsoft.sarcamwhm.helper.FileHelper;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.helper.URLStatic;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.ReferralInfo;

import org.ksoap2.serialization.PropertyInfo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class MainActivity extends AppCompatActivity implements Thread.UncaughtExceptionHandler {
    Button logon, settings;
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    MainHelper mainHelper = new MainHelper();
    EditText UserName, Password;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    String newVersion;
    ProgressDialog progress;
    MobileToken token;
    TextView txtversion;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        UserName = findViewById(R.id.username);
        Password = findViewById(R.id.password);
        txtversion = findViewById(R.id.txtversion);

        String buildno = FileHelper.getDataFromAssets(this, "build.txt");
        if (buildno == null) buildno = "1";

        try {
            txtversion.setText("version: " + getApplicationContext().getPackageManager()
                    .getPackageInfo(getApplicationContext().getPackageName(), 0).versionName + " - " + buildno);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        URLStatic.setURL("http://10.10.11.193:3000/");
        if (mainPreferences.getString("systemIp", "") != null && !mainPreferences.getString("systemIp", "").equals("")) {
            URLStatic.setURL(mainPreferences.getString("systemIp", "").toString());
        } else {
            mainPrefsEditor.putString("systemIp", "http://192.168.1.3:300");//ermas http://192.168.3.216:85
            mainPrefsEditor.commit();
        }
        if (mainPreferences.getString("appVersionNo", "").equals("")) {
            mainPrefsEditor.putString("appVersionNo", "01.001");
            mainPrefsEditor.commit();
        }
        if (mainPreferences.getString("token", "") != null) {
            MobileToken token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
            if (token != null && token.getUsername() != null && token.getPassword() != null) {
                UserName.setText(token.getUsername());
                Password.setText(token.getPassword());
            }
        }
        logon = findViewById(R.id.logon);
        logon.setOnClickListener(view -> {

            if (UserName.getText() == null) return;
            if (UserName.getText().toString() == "") return;

            progress.show();
            //Intent intent = new Intent(getApplicationContext(), MenuActivity.class);
            //startActivity(intent);
            logon.setEnabled(false);
            token = new MobileToken(0, UserName.getText().toString(), Password.getText().toString(), "", "", 0, "", 0, "");
            //mainHelper.CallAlertMessage(MainActivity.this,"login");
            login(token);
        });
        settings = findViewById(R.id.settings);
        settings.setOnClickListener(view -> {
            dialog = new Dialog(MainActivity.this);
            dialog.setContentView(R.layout.dialog_update_systemip);
            //dialog.setTitle("Title...");

            // set the custom dialog components - text, image and button
            TextView text = (TextView) dialog.findViewById(R.id.dialogInfo);
            text.setText("Bağlantı adresi güncelleme. Yeni adresi giriniz.");
            final EditText sysIp = dialog.findViewById(R.id.dialogIp);
            sysIp.setText(mainPreferences.getString("systemIp", ""));
            Button dialogCancel, dialogUpdateDetail, dialogDeleteDetail;
            dialogCancel = dialog.findViewById(R.id.dialogCancel);
            // if button is clicked, close the custom dialog
            dialogCancel.setOnClickListener(v -> {
                if (dialog != null) dialog.dismiss();
            });
            Button btnappUpdate = dialog.findViewById(R.id.btnappUpdate);
            btnappUpdate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (dialog != null) dialog.dismiss();

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        if (!getPackageManager().canRequestPackageInstalls()) {
                            startActivityForResult(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES).setData(Uri.parse(String.format("package:%s", getPackageName()))), 1234);
                        }
                    }

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {

                        final int writeExternalStorage = ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE);
                        final int installPackage = ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.REQUEST_INSTALL_PACKAGES);

                        if (writeExternalStorage == PackageManager.PERMISSION_GRANTED && installPackage == PackageManager.PERMISSION_GRANTED) {
                            UpdateApp atualizaApp = new UpdateApp();
                            atualizaApp.setContext(getApplicationContext());
                            atualizaApp.execute();
                        } else {
                            ActivityCompat.requestPermissions(MainActivity.this,
                                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, 200);
                            //ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,Manifest.permission.REQUEST_INSTALL_PACKAGES}, 1);
                        }
                    }
                }
            });
            dialogUpdateDetail = dialog.findViewById(R.id.dialogUpdateDetail);
            // if button is clicked, close the custom dialog
            dialogUpdateDetail.setOnClickListener(v -> {
                if (sysIp.getText().toString().equals("")) {
                    new MainHelper().CallToastMessage(getApplicationContext(), "Bağlantı bilgisi boş geçilemez.");
                } else {
                    mainPrefsEditor = mainPreferences.edit();
                    mainPrefsEditor.putString("systemIp", sysIp.getText().toString());
                    mainPrefsEditor.commit();
                    URLStatic.setURL(sysIp.getText().toString());
                    if (dialog != null) dialog.dismiss();
                    MainActivity.this.recreate();
                }
            });
            dialogDeleteDetail = dialog.findViewById(R.id.dialogDeleteDetail);
            // if button is clicked, close the custom dialog
            dialogDeleteDetail.setOnClickListener(v -> {
                if (dialog != null) dialog.dismiss();
            });
            dialog.show();
        });

        checkApplog();
        Thread.setDefaultUncaughtExceptionHandler(this);

    }

    public boolean isWriteStoragePermissionGranted() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED) {
                Log.v("MainActivity", "Permission is granted2");
                return true;
            } else {

                Log.v("MainActivity", "Permission is revoked2");
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 2);
                return false;
            }
        } else { //permission is automatically granted on sdk<23 upon installation
            Log.v("MainActivity", "Permission is granted2");
            return true;
        }
    }

    private final static int REQUEST_CODE_ASK_PERMISSIONS = 1;
    private static final String[] REQUIRED_SDK_PERMISSIONS = new String[]{
            Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.REQUEST_INSTALL_PACKAGES};

    private ProgressDialog getProgressDialog() {
        if (progress != null) {
            progress = new ProgressDialog(this);
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    protected void checkPermissions() {
        final List<String> missingPermissions = new ArrayList<String>();
        // check all required dynamic permissions
        for (final String permission : REQUIRED_SDK_PERMISSIONS) {
            final int result = ContextCompat.checkSelfPermission(this, permission);
            if (result != PackageManager.PERMISSION_GRANTED) {
                missingPermissions.add(permission);
            }
        }
        if (!missingPermissions.isEmpty()) {
            // request all missing permissions
            final String[] permissions = missingPermissions
                    .toArray(new String[missingPermissions.size()]);
            ActivityCompat.requestPermissions(this, permissions, REQUEST_CODE_ASK_PERMISSIONS);
        } else {
            final int[] grantResults = new int[REQUIRED_SDK_PERMISSIONS.length];
            Arrays.fill(grantResults, PackageManager.PERMISSION_GRANTED);
            onRequestPermissionsResult(REQUEST_CODE_ASK_PERMISSIONS, REQUIRED_SDK_PERMISSIONS, grantResults);
        }
    }

    public void login(final MobileToken loginToken) {
        AsyncTask<Void, Void, ServiceResultModel<UserModel>> asyncLoginTask = new AsyncTask<Void, Void, ServiceResultModel<UserModel>>() {
            @Override
            protected ServiceResultModel<UserModel> doInBackground(Void... params) {
                try {
                    MainHelper ws = new MainHelper();
                    ws.METHOD_NAME = "Login";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("username");
                    pi.setValue(loginToken.getUsername());
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("password");
                    pi.setValue(loginToken.getPassword());
                    pi.setType(String.class);

                    piList.add(pi);
                    String result = ws.CallHttp(ws.METHOD_NAME, piList);

                    ServiceResultModel<UserModel> tmpModel = new ServiceResultModel<UserModel>();
                    tmpModel = gson.create().fromJson(result, tmpModel.getClass());
                    String json = gson.create().toJson(tmpModel.Result);
                    ServiceResultModel<UserModel> serviceResult = new ServiceResultModel<UserModel>();
                    serviceResult.Success = tmpModel.Success;
                    serviceResult.ErrorMessage = tmpModel.ErrorMessage;
                    serviceResult.Result = gson.create().fromJson(json, UserModel.class);
                    return serviceResult;
                } catch (Exception ex) {
                    Log.e("so", ex.getMessage());
                    return null;
                }
            }

            @Override
            protected void onPostExecute(ServiceResultModel<UserModel> result) {
                if (progress != null) progress.dismiss();
                logon.setEnabled(true);
                if (result != null) {
                    if (result.Success == true) {
                        result.Result.setUsername(UserName.getText().toString());
                        result.Result.setPassword(Password.getText().toString());
                        MobileToken token = UserModel.toToken(result.Result);//new MobileToken(result.Result.getUserId(), UserName.getText().toString(),Password.getText().toString(), result.Result.getAppVersionNo(), result.Result.getAppVersionFtp(),result.Result.getBranchId(),result.Result.getBranchCode(),result.Result.getWhouseId(),result.Result.getWhouseCode());
                        mainPrefsEditor.putString("token", gson.create().toJson(token));
                        mainPrefsEditor.commit();
                        mainPrefsEditor.putString("user", gson.create().toJson(result.Result));
                        mainPrefsEditor.commit();
                        mainPrefsEditor.putString("appVersionNo", newVersion);
                        mainPrefsEditor.commit();
                        try {
                            PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
                            String version = pInfo.versionName;
                            if (result.Result.getAppVersionNo().equals(version)) {
                                Intent intent = new Intent(getApplicationContext(), MainMenu.class);
                                startActivity(intent);
                            } else {
                                newVersion = result.Result.getAppVersionNo();
                                mainHelper.CallToastMessage(getApplicationContext(), "Yeni Versiyon");
//                                newVersionFtp = result.Result.getAppVersionFtp();
                                getProgressDialog().show();
//                                progress.setTitle("Yükleniyor.");
//                                progress.setMessage("Yeni versiyon bulundu dosyalar çekiliyor.");
//                                progress.setCancelable(false);
//                                progress.show();
                                //Intent updateIntent = new Intent(Intent.ACTION_VIEW,
                                //      Uri.parse(result.Result.appVersionFtp));
                                //startActivity(updateIntent);
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                                    if (checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                                        UpdateApp atualizaApp = new UpdateApp();
                                        atualizaApp.setContext(getApplicationContext());
                                        atualizaApp.execute();
                                    } else {
                                        ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
                                    }
                                } else {
                                    mainHelper.CallToastMessage(getApplicationContext(), "Sistem güncellenmelidir.");
                                }
                            }

                        } catch (PackageManager.NameNotFoundException e) {
                            e.printStackTrace();
                        }
                    } else {
                        CharSequence text = result.ErrorMessage;
                        int duration = Toast.LENGTH_SHORT;
                        Toast toast = Toast.makeText(getApplicationContext(), text, duration);
                        toast.show();
                    }

                } else {
                    CharSequence text = "servis bağlantı hatası kontrol ediniz.";
                    int duration = Toast.LENGTH_SHORT;
                    Toast toast = Toast.makeText(getApplicationContext(), text, duration);
                    toast.show();
                }
            }
        };
        asyncLoginTask.execute();

    }

    @Override
    public void uncaughtException(Thread thread, Throwable throwable) {
        try {
            if (throwable == null) return;

            String _OSVERSION = System.getProperty("os.version");
            String _RELEASE = android.os.Build.VERSION.RELEASE;
            String _DEVICE = android.os.Build.DEVICE;
            String _MODEL = android.os.Build.MODEL;
            String _PRODUCT = android.os.Build.PRODUCT;
            String _BRAND = android.os.Build.BRAND;
            String _DISPLAY = android.os.Build.DISPLAY;
            String _CPU_ABI = android.os.Build.CPU_ABI;
            String _CPU_ABI2 = android.os.Build.CPU_ABI2;
            String _UNKNOWN = android.os.Build.UNKNOWN;
            String _HARDWARE = android.os.Build.HARDWARE;
            String _ID = android.os.Build.ID;
            String _MANUFACTURER = android.os.Build.MANUFACTURER;
            String _SERIAL = android.os.Build.SERIAL;
            String _USER = android.os.Build.USER;
            String _HOST = android.os.Build.HOST;
            String all = String.format("os:%s\nrelease:%s\ndev:%s\nmodel:%s\nprod:%s\nbrand:%s\ndisp:%s\ncpu_abi:%s\n" +
                            "cpu_abi2:%s\nunknown:%s\nhardware:%s\nid:%s\nmanu:%s\nserial:%s\nhost:%s\nuser:%s\n",
                    _OSVERSION, _RELEASE, _DEVICE, _MODEL, _PRODUCT, _BRAND, _DISPLAY, _CPU_ABI,
                    _CPU_ABI2, _UNKNOWN, _HARDWARE, _ID, _MANUFACTURER, _SERIAL, _HOST, _USER);
            long time = System.currentTimeMillis();

            StringBuffer report = new StringBuffer();
            report.append(String.format("Process down\nTime: %s [%s]\n\nDev infos:\n%s\nStacktraces...\n\n", StringHelper.convertTime(time), time, all));
//            for (StackTraceElement e : throwable.getStackTrace()) {
//                report.append("\n" + String.format("%s> %s (=%s); [%s]; {%s},Detay:%s", e.getLineNumber(), e.getClassName(), e.getFileName(), e.getMethodName(), e.isNativeMethod(), e.toString()));
//            }
//
//            Throwable cause = throwable.getCause();
//            report.append("\n" + String.format("Detay:%s", cause.toString()));
//            for (StackTraceElement e : cause.getStackTrace()) {
//                report.append("\n" + String.format("%s> %s (=%s); [%s]; {%s},Detay:%s", e.getLineNumber(), e.getClassName(), e.getFileName(), e.getMethodName(), e.isNativeMethod(), e.toString()));
//            }


            StackTraceElement[] arr = throwable.getStackTrace();
            report.append(throwable.toString() + "\n\n");
            for (int i = 0; i < arr.length; i++) {
                report.append("    " + arr[i].toString() + "\n");
            }
            report.append("-------------------------------\n\n");

            report.append("--------- Cause ---------\n\n");
            Throwable cause = throwable.getCause();
            if (cause != null) {
                report.append(cause.toString() + "\n\n");
                arr = cause.getStackTrace();
                for (int i = 0; i < arr.length; i++) {
                    report.append("    " + arr[i].toString() + "\n");
                }
            }
            report.append("-------------------------------\n\n");

            File cDir = getBaseContext().getCacheDir();
            File tempFile = new File(cDir.getPath() + "/applog.log");
            FileWriter writer = new FileWriter(tempFile);
            writer.write(report.toString());
            writer.close();


            Intent errorIntent = new Intent(MainActivity.this.getApplicationContext(),
                    ErrorActivity.class);
            errorIntent.putExtra("errorString", report.toString());
            errorIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK
                    | Intent.FLAG_ACTIVITY_NEW_TASK);
//            errorIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_DOCUMENT);
            MainActivity.this.startActivity(errorIntent);
            android.os.Process.killProcess(android.os.Process.myPid());
            System.exit(1); //OPTIONAL and not suggested not to be followed

        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void checkApplog() {
        try {

            String strLine = null;
            StringBuffer text = new StringBuffer();
            File cDir = getBaseContext().getCacheDir();
            final File tempFile = new File(cDir.getPath() + "/applog.log");
            if (tempFile.exists()) {
                FileReader fReader = new FileReader(tempFile);
                BufferedReader bReader = new BufferedReader(fReader);
                while ((strLine = bReader.readLine()) != null) {
                    text.append(strLine + "\n");
                }
                bReader.close();
                fReader.close();

                Intent crashedIntent = new Intent(MainActivity.this.getApplicationContext(), ErrorActivity.class);
                crashedIntent.putExtra("errorString", text.toString());
                startActivity(crashedIntent);

                /*ScreenHelper.showAlert(MainActivity.this, text.toString(), "Uygulama hatası! Silmek için onaylayın", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
                        tempFile.delete();
                    }
                });*/

            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public class UpdateApp extends AsyncTask<String, Void, String> {
        private Context context;

        public void setContext(Context contextf) {
            context = contextf;
            progress = new ProgressDialog(context);
            progress.setMessage("Dosya indiriliyor ..");
            progress.setIndeterminate(true);
            progress.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
            progress.setCancelable(true);
            progress.setOnCancelListener(new DialogInterface.OnCancelListener() {

                @Override
                public void onCancel(DialogInterface dialog) {
                }
            });
        }

        @Override
        protected void onPostExecute(String s) {
            if (s == null) {

//                Uri packageURI = Uri.parse("com.uyumsoft.ermaswhm");
//                Intent uninstallIntent = new Intent(Intent.ACTION_DELETE, packageURI);
//                context.startActivity(uninstallIntent);

                String path = context.getExternalFilesDir(null).getAbsolutePath();
                File file = new File(path + "/uyumsoft.apk");
                Intent intent = new Intent(Intent.ACTION_INSTALL_PACKAGE);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    MainActivity.this.grantUriPermission("com.uyumsoft.sarcamwhm", Uri.fromFile(file), Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    MainActivity.this.grantUriPermission("com.uyumsoft.sarcamwhm", Uri.fromFile(file), Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                    Uri downloaded_apk = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", file);
                    intent.setDataAndType(downloaded_apk, "application/vnd.android.package-archive");
                    List<ResolveInfo> resInfoList = context.getPackageManager().queryIntentActivities(intent, PackageManager.MATCH_ALL);
                    for (ResolveInfo resolveInfo : resInfoList) {
                        MainActivity.this.grantUriPermission(context.getApplicationContext().getPackageName() + ".provider", downloaded_apk, Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    }
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_READ_URI_PERMISSION);
                } else {
                    intent.setAction(Intent.ACTION_VIEW);
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    intent.putExtra(Intent.EXTRA_NOT_UNKNOWN_SOURCE, true);
                    intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                }
                context.startActivity(intent);

                /*Uri packageURI = Uri.parse("com.uyumsoft.ermaswhm");
                Intent intent = new Intent(android.content.Intent.ACTION_VIEW, packageURI);

                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.setFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                //Intent intent = new Intent(android.content.Intent.ACTION_VIEW);

                //intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                //intent.setFlags(Intent.ACTION_PACKAGE_REPLACED);

                //intent.setAction(Settings. ACTION_APPLICATION_SETTINGS);


                intent.setDataAndType(Uri.fromFile(new File(path + "uyumsoft.apk")), "application/vnd.android.package-archive");
//                intent.addCategory("android.intent.category.DEFAULT");
//                intent.setDataAndType(Uri.parse("content://" + path + "uyumsoft.apk"), "application/vnd.android.package-archive");

                MainActivity.this.startActivity(intent);*/


//                Uri packageURI = Uri.parse("com.uyumsoft.ermaswhm");
//                Intent intent = new Intent(Intent.ACTION_VIEW, packageURI);
//                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
//                intent.setDataAndType(Uri.fromFile(new File( path, "uyumsoft.apk")), "application/vnd.android.package-archive");
//                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK); // without this flag android returned a intent error!
//                MainActivity.this.startActivity(intent);
            }
            super.onPostExecute(s);
        }

        @Override
        protected String doInBackground(String... arg0) {
            try {
                URL url = new URL(URLStatic.getURL() + "uyumsoft.apk");
                HttpURLConnection c = (HttpURLConnection) url.openConnection();
//                c.setRequestMethod("GET");
//                c.setDoOutput(true);
                c.connect();

                final String errorMsg = "Server returned HTTP " + c.getResponseCode()
                        + " " + c.getResponseMessage();
                if (c.getResponseCode() != HttpURLConnection.HTTP_OK) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(context, errorMsg, Toast.LENGTH_LONG).show();
                        }
                    });
                    return "Server returned HTTP " + c.getResponseCode()
                            + " " + c.getResponseMessage();
                }

                String path = context.getExternalFilesDir(null).getAbsolutePath();
//                path = Environment.getExternalStorageDirectory() + "/download/";
//                String path = String.valueOf(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                File file = new File(path);
                file.mkdirs();
                File outputFile = new File(file, "uyumsoft.apk");
                if (outputFile.exists()) {
                    outputFile.delete();
                }
                FileOutputStream fos = new FileOutputStream(outputFile);
                InputStream is = c.getInputStream();
                byte[] buffer = new byte[2048];
                int len1 = 0;
                while ((len1 = is.read(buffer)) != -1) {
                    fos.write(buffer, 0, len1);
                }
                fos.close();
                is.close();
                if (progress != null) {
                    progress.dismiss();
                }

                if (Build.VERSION.SDK_INT >= 24) {
                    try {
                        Method m = StrictMode.class.getMethod("disableDeathOnFileUriExposure");
                        m.invoke(null);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (Exception e) {

                final Exception exception = e;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(getApplicationContext(), "Update error! " + exception.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });

                Log.e("UpdateAPP", "Update error! " + e.getMessage());
                return "Update error! " + e.getMessage();
            }
            return null;
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (grantResults[0] == PackageManager.PERMISSION_GRANTED) { //&& grantResults[1] == PackageManager.PERMISSION_GRANTED) {
            UpdateApp atualizaApp = new UpdateApp();
            atualizaApp.setContext(getApplicationContext());
            atualizaApp.execute();
        } else {
            Toast.makeText(getApplicationContext(), "Uygulama yüklenemedi izinler eksik! ", Toast.LENGTH_LONG).show();
        }
    }
}
