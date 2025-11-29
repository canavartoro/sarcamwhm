package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.WstationModel;

import java.util.ArrayList;
import java.util.List;


public class SelectWstationAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private ArrayList<WstationModel> recordList;

    public SelectWstationAdapter(Activity activity, ArrayList<WstationModel> records) {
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
    public WstationModel getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_wstation_select, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.wstationcode_list_wstation_select);
        TextView name =
                (TextView) satirView.findViewById(R.id.wstationname_list_wstation_select);
        TextView desc =
                (TextView) satirView.findViewById(R.id.wstation_desc_list_wstation_select);

        final WstationModel record = recordList.get(position);

        code.setText(record.getWstationCode());
        name.setText(record.getDescription());
        desc.setText(record.getWcenterCode() + " " + record.getWcenterDesc() + " " + record.getMaterialOutputWhouseCode());

        return satirView;
    }
}