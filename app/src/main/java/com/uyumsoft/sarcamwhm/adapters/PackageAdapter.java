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
import com.uyumsoft.sarcamwhm.models.*;

import java.util.ArrayList;
import java.util.List;

public class PackageAdapter extends BaseAdapter {

    private LayoutInflater mInflater;
    private List<PackageDetailModel> recordList;
    private Boolean showCheckBox = false;

    public PackageAdapter(Activity activity, List<PackageDetailModel> records, Boolean showcheckBox) {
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
            public TextView textattribute1;
            public TextView textattribute2;
            public TextView textattribute3;
            public TextView textquality;
            public TextView textcolor;
            public TextView textlotcode;
            public TextView textqrtprm;
            public CheckBox checkBox;
        }

        if (view == null) {
            view = mInflater.inflate(R.layout.list_package, null);
            ViewHolder viewHolder = new ViewHolder();
            viewHolder.textpackageNo = view.findViewById(R.id.text_packageNo_list_package);
            viewHolder.textlineno = view.findViewById(R.id.text_line_no_list_package);

            viewHolder.textattribute1 = view.findViewById(R.id.attribute1_list_package);
            viewHolder.textattribute2 = view.findViewById(R.id.attribute2_list_package);
            viewHolder.textattribute3 = view.findViewById(R.id.attribute3_list_package);
            viewHolder.textquality = view.findViewById(R.id.quality_list_package);
            viewHolder.textcolor = view.findViewById(R.id.color_list_package);
            viewHolder.textlotcode = view.findViewById(R.id.textLotCode_list_package);
            viewHolder.textqrtprm = view.findViewById(R.id.textQtyPrm_list_package);
            viewHolder.checkBox = view.findViewById(R.id.checkBox_text_list_package);
            if (showCheckBox) {
                viewHolder.checkBox.setVisibility(View.VISIBLE);
                viewHolder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if (compoundButton.getTag() != null) {
                            recordList.get((int) ((CheckBox) compoundButton).getTag()).Selected = b;
                        }
                    }
                });
            }

            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        final PackageDetailModel record = recordList.get(position);
        viewHolder.textpackageNo.setText(record.PackageNo);
        viewHolder.textlineno.setText("" + record.LineNo);
        viewHolder.textqrtprm.setText("" + record.Qty);
        viewHolder.textattribute1.setText(record.ItemAttribute1Code);
        viewHolder.textattribute2.setText(record.ItemAttribute2Code);
        viewHolder.textattribute3.setText(record.ItemAttribute3Code);
        viewHolder.textquality.setText(record.QualityCode);
        viewHolder.textlotcode.setText(record.LotCode);
        viewHolder.textcolor.setText(record.ColorCode);
        viewHolder.checkBox.setChecked(record.Selected);
        viewHolder.checkBox.setTag(position);

        return view;

    }


}
