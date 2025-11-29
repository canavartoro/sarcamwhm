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
import com.uyumsoft.sarcamwhm.models.OrderM;

import java.util.ArrayList;
import java.util.List;

public class OrdersAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<OrderM> recordList;

    public OrdersAdapter(Activity activity, ArrayList<OrderM> records) {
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

    public List<OrderM> getItems() {
        return recordList;
    }

    @Override
    public OrderM getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {

        if(view == null){
            view = mInflater.inflate(R.layout.list_orders_layout, null);
            ViewHolder viewHolder = new ViewHolder();
            viewHolder.textDocNo =  view.findViewById(R.id.textDocNo_orders);
            viewHolder.textDocDate =  view.findViewById(R.id.textDocDate_orders);
            viewHolder.textDueDate =  view.findViewById(R.id.textDueDate_orders);
            viewHolder.textNot1 =  view.findViewById(R.id.textNote1_orders);
            viewHolder.textNot2 =  view.findViewById(R.id.textNote2_orders);
            viewHolder.textNot3 =  view.findViewById(R.id.textNote3_orders);
            viewHolder.checkOrder =  view.findViewById(R.id.check_orders);
            viewHolder.checkOrder.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                    recordList.get((int)((CheckBox)compoundButton).getTag()).setSelect(b);
                }
            });
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder)view.getTag();
        final OrderM record = recordList.get(position);
        viewHolder.textDocNo.setText(record.getDocNo());
        viewHolder.textDocDate.setText(record.getDocDate());
        viewHolder.textDueDate.setText(record.getDueDate());
        viewHolder.textNot1.setText(record.getNote1());
        viewHolder.textNot2.setText(record.getNote2());
        viewHolder.textNot3.setText(record.getNote3());
        viewHolder.checkOrder.setChecked(record.getSelect());
        viewHolder.checkOrder.setTag(position);

        return view;

    }

    class ViewHolder {
        public TextView textDocNo;
        public TextView textDocDate;
        public TextView textDueDate;
        public TextView textNot1;
        public TextView textNot2;
        public TextView textNot3;
        public CheckBox checkOrder;
    }

}
