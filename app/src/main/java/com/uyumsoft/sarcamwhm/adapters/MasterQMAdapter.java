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
import com.uyumsoft.sarcamwhm.models.OrderM;
import com.uyumsoft.sarcamwhm.rest.MasterQM;
import com.uyumsoft.sarcamwhm.rest.ReferralInfo;

import java.util.ArrayList;
import java.util.List;

public class MasterQMAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<MasterQM> recordList;

    public MasterQMAdapter(Activity activity, ArrayList<MasterQM> records) {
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

    public List<MasterQM> getItems() {
        return recordList;
    }

    @Override
    public MasterQM getItem(int position) {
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
            ViewHolder viewHolder = new ViewHolder();
            viewHolder.textDocNo = view.findViewById(R.id.textDocNo_orders);
            viewHolder.textDocDate = view.findViewById(R.id.textDocDate_orders);
            viewHolder.textDueDate = view.findViewById(R.id.textDueDate_orders);
            viewHolder.textNot1 = view.findViewById(R.id.textNote1_orders);
            viewHolder.textNot2 = view.findViewById(R.id.textNote2_orders);
            viewHolder.textNot3 = view.findViewById(R.id.textNote3_orders);
            view.findViewById(R.id.check_orders).setVisibility(View.GONE);
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        final MasterQM record = recordList.get(position);
        viewHolder.textDocNo.setText(record.getLqc_no());
//        viewHolder.textDocDate.setText(String.valueOf(record.getId()));
        viewHolder.textDueDate.setText(StringHelper.numberFormat(record.getControl_qty()) + " " + record.getUnit_code());
        viewHolder.textNot1.setText(record.getItem_code() + " " + record.getItem_name());
        viewHolder.textNot2.setText(record.getUs_name() + " " + record.getUs_surname());

        return view;

    }

    class ViewHolder {
        public TextView textDocNo;
        public TextView textDocDate;
        public TextView textDueDate;
        public TextView textNot1;
        public TextView textNot2;
        public TextView textNot3;
    }

}