package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.PackageItemInf;

import java.util.ArrayList;
import java.util.List;

public class PackageItemInfAdapter extends BaseAdapter {

    private LayoutInflater mInflater;
    private List<PackageItemInf> recordList;

    public PackageItemInfAdapter(Activity activity, ArrayList<PackageItemInf> records) {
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

    public List<PackageItemInf> getItems() {
        return recordList;
    }

    @Override
    public PackageItemInf getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {


        if (view == null) {
            view = mInflater.inflate(R.layout.list_orders_layout, null);
            PackageItemInfViewHolder viewHolder = new PackageItemInfViewHolder();
            viewHolder.textDocNo = view.findViewById(R.id.textDocNo_orders);
            viewHolder.textDocDate = view.findViewById(R.id.textDocDate_orders);
            viewHolder.textDueDate = view.findViewById(R.id.textDueDate_orders);
            viewHolder.textNot1 = view.findViewById(R.id.textNote1_orders);
            viewHolder.textNot2 = view.findViewById(R.id.textNote2_orders);
            viewHolder.textNot3 = view.findViewById(R.id.textNote3_orders);
            viewHolder.checkOrder = view.findViewById(R.id.check_orders);
            /*viewHolder.checkOrder.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                    recordList.get((int)((CheckBox)compoundButton).getTag()).setSelect(b);
                }
            });*/
            view.setTag(viewHolder);
        }
        PackageItemInfViewHolder viewHolder = (PackageItemInfViewHolder) view.getTag();
        final PackageItemInf record = recordList.get(position);
        viewHolder.textDocNo.setText(record.getPACKAGE_NO());
        viewHolder.textDocDate.setText(record.getITEM_CODE());
        viewHolder.textDueDate.setText(record.getITEM_NAME());
        viewHolder.textNot1.setText(record.getQUALITY_ID());
        viewHolder.textNot2.setText(record.getLOT_CODE());
        viewHolder.textNot3.setText(record.getCOLOR_CODE());
        viewHolder.checkOrder.setTag(position);

        return view;

    }

    class PackageItemInfViewHolder {
        public TextView textDocNo;
        public TextView textDocDate;
        public TextView textDueDate;
        public TextView textNot1;
        public TextView textNot2;
        public TextView textNot3;
        public CheckBox checkOrder;
    }

}