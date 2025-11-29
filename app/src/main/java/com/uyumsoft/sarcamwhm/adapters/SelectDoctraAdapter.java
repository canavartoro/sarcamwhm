package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.DoctraModel;

import java.util.ArrayList;
import java.util.List;

public class SelectDoctraAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<DoctraModel> recordList;

    public SelectDoctraAdapter(Activity activity, ArrayList<DoctraModel> records) {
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
    public DoctraModel getItem(int i) {
        return recordList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_item_select, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.itemCode);
        TextView description =
                (TextView) satirView.findViewById(R.id.itemName);


        final DoctraModel record = recordList.get(position);

        code.setText(record.DOC_TRA_CODE);
        description.setText(record.DOC_TRA_NAME);

        return satirView;
    }
}
