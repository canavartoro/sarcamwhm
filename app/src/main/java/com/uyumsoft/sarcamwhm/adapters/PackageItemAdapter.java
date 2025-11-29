package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.models.PackageDetailModel;

import java.util.List;


public class PackageItemAdapter extends BaseAdapter {

    private LayoutInflater mInflater;
    private List<PackageDetailModel> recordList;
    private Boolean showCheckBox = false;

    public PackageItemAdapter(Activity activity, List<PackageDetailModel> records, Boolean showcheckBox) {
        //XML'i alıp View'a çevirecek inflater'ı örnekleyelim
        mInflater = (LayoutInflater) activity.getSystemService(
                Context.LAYOUT_INFLATER_SERVICE);
        //gösterilecek listeyi de alalım
        recordList = records;
        showCheckBox = showcheckBox;
    }

    @Override
    public int getCount() {
        return recordList.size();
    }

    public List<PackageDetailModel> getItems() {
        return recordList;
    }

    @Override
    public PackageDetailModel getItem(int i) {
        return recordList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        class ViewHolder {
            public TextView textpackageNo;
            public TextView textlineno;
            public TextView textGrossWeight;
            public TextView textNetWeight;
            public TextView textTare;
            public TextView textQty;
        }

        if (view == null) {
            view = mInflater.inflate(R.layout.list_package_item, null);
            ViewHolder viewHolder = new ViewHolder();
            viewHolder.textpackageNo = view.findViewById(R.id.text_packageNo_list_package);
            viewHolder.textlineno = view.findViewById(R.id.textNote_list_package);
            viewHolder.textGrossWeight = view.findViewById(R.id.textGrossWeight_list_package);
            viewHolder.textNetWeight = view.findViewById(R.id.textNetWeight_list_package);
            viewHolder.textTare = view.findViewById(R.id.textTare_list_package);
            viewHolder.textQty = view.findViewById(R.id.textQty_list_package);

            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        final PackageDetailModel record = recordList.get(position);
        viewHolder.textpackageNo.setText(record.PackageNo);
        viewHolder.textlineno.setText(record.Note);

        viewHolder.textGrossWeight.setText(StringHelper.numberFormat(record.GrossWeight));
        viewHolder.textNetWeight.setText(StringHelper.numberFormat(record.NetWeight));
        viewHolder.textTare.setText(StringHelper.numberFormat(record.Tare));
        viewHolder.textQty.setText(StringHelper.numberFormat(record.Qty));

        return view;

    }


}
