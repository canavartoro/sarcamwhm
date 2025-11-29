package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.PackageTypeModel;

import java.util.ArrayList;
import java.util.List;

public class SelectPackageTypeAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<PackageTypeModel> recordList;
    public SelectPackageTypeAdapter(Activity activity, ArrayList<PackageTypeModel> records) {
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
    public PackageTypeModel getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_package_type_select, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.package_type_code);
        TextView description =
                (TextView) satirView.findViewById(R.id.package_type_desc);

        final PackageTypeModel record = recordList.get(position);

        code.setText(record.PackageTypeCode);
        description.setText(record.PackageTypeDesc);
        return satirView;
    }
}
