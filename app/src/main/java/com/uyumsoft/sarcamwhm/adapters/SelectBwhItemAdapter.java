package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;

import java.util.ArrayList;
import java.util.List;

public class SelectBwhItemAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<BwhItemModel> recordList;
    public SelectBwhItemAdapter(Activity activity, ArrayList<BwhItemModel> records) {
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
    public BwhItemModel getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_bwh_item_select, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.itemCode);
        TextView description =
                (TextView) satirView.findViewById(R.id.itemName);
        TextView unit =
                (TextView) satirView.findViewById(R.id.textUnit);

        final BwhItemModel record = recordList.get(position);

        code.setText(record.ItemCode);
        description.setText(record.ItemName);
        unit.setText(record.UnitName);

        return satirView;
    }
}
