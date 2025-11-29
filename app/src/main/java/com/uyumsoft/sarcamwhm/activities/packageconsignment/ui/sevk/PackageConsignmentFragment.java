package com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.sevk;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.PackageCreateActivity;
import com.uyumsoft.sarcamwhm.activities.TempDocumentMProcess;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.PackageConsignmentActivity;
import com.uyumsoft.sarcamwhm.adapters.SevkSecimAdapter;
import com.uyumsoft.sarcamwhm.dialogs.DialogSevkSecim;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.OnRequestEventListener;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.OutPacKageDInf;
import com.uyumsoft.sarcamwhm.models.PackageTempAddItemInModel;
import com.uyumsoft.sarcamwhm.models.ReferralOrder;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

import org.ksoap2.serialization.PropertyInfo;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class PackageConsignmentFragment extends Fragment {

    private PackageConsignmentViewModel dashboardViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        dashboardViewModel =
                new ViewModelProvider(this).get(PackageConsignmentViewModel.class);
        View root = inflater.inflate(R.layout.fragment_package_consignment, container, false);

        PackageConsignmentActivity.getInstance().setGridOrder((ListView) root.findViewById(R.id.gridOrder_fragment_package_consigment));
        PackageConsignmentActivity.getInstance().setTx_ReadLocationId((EditText) root.findViewById(R.id.Tx_ReadLocationId));
        PackageConsignmentActivity.getInstance().setTx_ReadLocationCode((EditText) root.findViewById(R.id.Tx_ReadLocationCode));
        PackageConsignmentActivity.getInstance().setTxOrderNo((EditText) root.findViewById(R.id.TxOrderNo_fragment_package_consigment));
        PackageConsignmentActivity.getInstance().setTx_Note1((EditText) root.findViewById(R.id.Tx_Note1_fragment_package_consigment));
        PackageConsignmentActivity.getInstance().setTx_Barcode((EditText) root.findViewById(R.id.Tx_Barcode_fragment_package_consigment));
        PackageConsignmentActivity.getInstance().setChk_Delete((CheckBox) root.findViewById(R.id.Chk_Delete_fragment_package_consigment));

        root.findViewById(R.id.btnIrsaliyeOlustur_fragment_package_consigment).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PackageConsignmentActivity.getInstance().btnIrsaliyeOlustur_Click();
            }
        });

        root.findViewById(R.id.btnPackageNo_package_transfer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(getActivity(), true, false);
                getActivity().startActivityForResult(launchIntent, 1209);
            }
        });

        root.findViewById(R.id.btnSevkSec_fragment_package_consigment).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                PackageConsignmentActivity.getInstance().getTx_ReadLocationId().setText("0");

                final DialogSevkSecim sevkSecim = new DialogSevkSecim(PackageConsignmentActivity.getInstance());
                sevkSecim.requestWindowFeature(Window.FEATURE_NO_TITLE);
                sevkSecim.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public void onDismiss(DialogInterface dialogInterface) {
                        if (sevkSecim.getSelectedOrderIds() != null && sevkSecim.getSelectedOrderIds().size() > 0) {
                            PackageConsignmentActivity.getInstance().setReferralOrders(sevkSecim.getSelectedOrderIds(), sevkSecim.getSelectedorderCodes());
                        }
                    }
                });
                PackageConsignmentActivity.getInstance().entityRequestListener = sevkSecim;
                sevkSecim.show();
            }
        });

        if (PackageConsignmentActivity.getInstance().getReadLocationUsed() == false) {
            PackageConsignmentActivity.getInstance().getTx_ReadLocationCode().setVisibility(View.GONE);
            ((LinearLayout) root.findViewById(R.id.layoutReadLocationCode_fragment_package_consigment)).setVisibility(View.GONE);
        }

        return root;
    }


    public void irsaliyeYap(View v) {

    }

}