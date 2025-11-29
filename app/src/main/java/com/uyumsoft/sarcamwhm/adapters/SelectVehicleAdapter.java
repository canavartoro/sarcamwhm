package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.ProjectModel;
import com.uyumsoft.sarcamwhm.models.VehicleModel;

import java.util.ArrayList;
import java.util.List;

public class SelectVehicleAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<VehicleModel> recordList;

    public SelectVehicleAdapter(Activity activity, ArrayList<VehicleModel> records) {
        //XML'i alıp View'a çevirecek inflater'ı örnekleyelim
        mInflater = (LayoutInflater) activity.getSystemService(
                Context.LAYOUT_INFLATER_SERVICE);
        //gösterilecek listeyi de alalım
        recordList = records;
    }

    @Override
    public int getCount() {
        return recordList.size();
    }

    @Override
    public VehicleModel getItem(int pos) {
        return recordList.get(pos);
    }

    @Override
    public long getItemId(int pos) {
        return pos;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_vehicle_select, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.vehicleCode);
        TextView description =
                (TextView) satirView.findViewById(R.id.vehicleName);

        final VehicleModel record = recordList.get(position);

        code.setText(record.getLicensePlate());
        description.setText(record.getDescription());
        return satirView;
    }
}
