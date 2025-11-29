package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.ItemLotModel;

import java.util.ArrayList;
import java.util.List;

public class ItemLotAdapter extends BaseAdapter {

    private LayoutInflater mInflater;
    private List<ItemLotModel> recordList;

    public ItemLotAdapter(Activity activity, ArrayList<ItemLotModel> records) {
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
    public ItemLotModel getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        class ViewHolder {
            private TextView item_attribute_code;
            public TextView getAttributeCode() {
                return item_attribute_code;
            }
            public void setAttributeCode(TextView code) {
                this.item_attribute_code = code;
            }

        }

        if(view == null){
            view = mInflater.inflate(R.layout.list_item_attribute, null);
            ViewHolder viewHolder = new ViewHolder();
            viewHolder.setAttributeCode((TextView) view.findViewById(R.id.item_attribute_code));
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder)view.getTag();
        final ItemLotModel record = recordList.get(position);
        viewHolder.getAttributeCode().setText(record.getLOT_CODE());

        return view;

    }


}