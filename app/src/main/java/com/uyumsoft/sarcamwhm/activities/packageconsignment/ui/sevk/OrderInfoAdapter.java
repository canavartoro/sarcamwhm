package com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.sevk;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.models.OrderInfo;

import java.util.ArrayList;
import java.util.List;

public class OrderInfoAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<OrderInfo> recordList;

    public OrderInfoAdapter(Activity activity, ArrayList<OrderInfo> records) {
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

    public List<OrderInfo> getItems() {
        return recordList;
    }

    @Override
    public OrderInfo getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {


        if(view == null){
            view = mInflater.inflate(R.layout.list_orderinfo_layout, null);
            OrderInfoViewHolder viewHolder = new OrderInfoViewHolder();
            viewHolder.textsirano =  view.findViewById(R.id.sirano_list_orderinf_layout);
            viewHolder.textstokadi =  view.findViewById(R.id.stokadi_list_orderinf_layout);
            viewHolder.textstokkod =  view.findViewById(R.id.stokkodu_list_orderinf_layout);
            viewHolder.textmiktar =  view.findViewById(R.id.miktar_list_orderinf_layout);
            viewHolder.textokunan =  view.findViewById(R.id.okunan_list_orderinf_layout);
            viewHolder.textdepo =  view.findViewById(R.id.depo_list_orderinf_layout);
            viewHolder.textsevkemri =  view.findViewById(R.id.sevkemri_list_orderinf_layout);
            view.setTag(viewHolder);
        }
        OrderInfoViewHolder viewHolder = (OrderInfoViewHolder)view.getTag();
        final OrderInfo record = recordList.get(position);
        viewHolder.textsirano.setText(String.valueOf(record.getLINE_NO()) + " " + String.valueOf(record.getSOURCE_D_ID()));
        viewHolder.textstokadi.setText(record.getITEM_NAME());
        viewHolder.textstokkod.setText(record.getITEM_CODE());
        viewHolder.textmiktar.setText(StringHelper.numberFormat(record.getQTY()));
        viewHolder.textokunan.setText(StringHelper.numberFormat(record.getREAD_QTY()));
        viewHolder.textdepo.setText(record.getWAREHOUSE_CODE());
        viewHolder.textsevkemri.setText(record.getREFEREL_ORDER_CODE());

        return view;

    }

    class OrderInfoViewHolder {
        public TextView textsirano;
        public TextView textstokadi;
        public TextView textstokkod;
        public TextView textmiktar;
        public TextView textokunan;
        public TextView textdepo;
        public TextView textsevkemri;
    }

}