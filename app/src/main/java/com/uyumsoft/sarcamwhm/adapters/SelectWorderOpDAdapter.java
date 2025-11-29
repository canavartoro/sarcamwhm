package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.WstationModel;
import com.uyumsoft.sarcamwhm.rest.WorderInf;

import java.util.ArrayList;

public class SelectWorderOpDAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private ArrayList<WorderInf> recordList;

    public SelectWorderOpDAdapter(Activity activity, ArrayList<WorderInf> records) {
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
    public WorderInf getItem(int i) {
        return recordList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_item_info, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.item_attribute_code);
        TextView name =
                (TextView) satirView.findViewById(R.id.whouseName);
        TextView textQtyPrm =
                (TextView) satirView.findViewById(R.id.textQtyPrm);

        TextView textUnit =
                (TextView) satirView.findViewById(R.id.textUnit);

        final WorderInf record = recordList.get(position);

        code.setText(record.getWORDER_NO());
        name.setText(record.getITEM_CODE() + " " + record.getITEM_NAME());
        textQtyPrm.setText(record.getQTY().toString());
        textUnit.setText(record.getUNIT_CODE());

        return satirView;
    }
}