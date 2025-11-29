package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.rest.SalesPersonInfo;

import java.util.ArrayList;
import java.util.List;


public class SalesPersonAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<SalesPersonInfo> recordList;
    public SalesPersonAdapter(Activity activity, ArrayList<SalesPersonInfo> records) {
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
    public SalesPersonInfo getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_whouse_select, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.item_attribute_code);
        TextView description =
                (TextView) satirView.findViewById(R.id.whouseName);

        final SalesPersonInfo record = recordList.get(position);

        code.setText(record.getSalesPersonCode());
        description.setText(record.getContactName());
        return satirView;
    }
}
