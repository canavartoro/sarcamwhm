package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;

import java.util.ArrayList;
import java.util.List;

public class SelectBranchWhouseAdapter extends BaseAdapter {

    private LayoutInflater mInflater;
    private List<BranchWhouseModel> recordList;

    public SelectBranchWhouseAdapter(Activity activity, ArrayList<BranchWhouseModel> records) {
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
    public BranchWhouseModel getItem(int i) {
        return recordList.get(i);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    private int selectedIndex = -1;
    public int getSelectedIndex() {return selectedIndex;}

    public void setSelectedIndex(int i) {
        selectedIndex = i;
        notifyDataSetInvalidated();
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_whouse_select, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.item_attribute_code);
        TextView description =
                (TextView) satirView.findViewById(R.id.whouseName);

        final BranchWhouseModel record = recordList.get(position);

        code.setText(record.WhouseCode);
        description.setText(record.WhouseName);

        if (selectedIndex == position) {
            code.setBackgroundColor(Color.parseColor("#CDD3D8"));
            description.setBackgroundColor(Color.parseColor("#CDD3D8"));
        }
        else {
            code.setBackgroundColor(Color.WHITE);
            description.setBackgroundColor(Color.WHITE);
        }

        return satirView;
    }
}
