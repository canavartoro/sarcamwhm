package com.uyumsoft.sarcamwhm.adapters;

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
import com.uyumsoft.sarcamwhm.models.OutPacKageD;

import java.util.ArrayList;
import java.util.List;

public class OutPacKageDAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<OutPacKageD> recordList;

    public OutPacKageDAdapter(Activity activity, ArrayList<OutPacKageD> records) {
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

    public List<OutPacKageD> getItems() {
        return recordList;
    }

    @Override
    public OutPacKageD getItem(int position) {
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
            ViewHolder viewHolder = new ViewHolder();
            viewHolder.textsirano =  view.findViewById(R.id.sirano_list_orderinf_layout);
            viewHolder.textstokadi =  view.findViewById(R.id.stokadi_list_orderinf_layout);
            viewHolder.textstokkod =  view.findViewById(R.id.stokkodu_list_orderinf_layout);
            viewHolder.textmiktar =  view.findViewById(R.id.miktar_list_orderinf_layout);
            viewHolder.textokunan =  view.findViewById(R.id.okunan_list_orderinf_layout);
            viewHolder.textdepo =  view.findViewById(R.id.depo_list_orderinf_layout);
            viewHolder.textsevkemri =  view.findViewById(R.id.sevkemri_list_orderinf_layout);
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        final OutPacKageD record = recordList.get(position);
        viewHolder.textsirano.setText(String.valueOf(record.getBarcode()));
        viewHolder.textstokadi.setText(record.getItemName());
        viewHolder.textstokkod.setText(record.getItemCode());
        viewHolder.textmiktar.setText(StringHelper.numberFormat(record.getQty()));
        viewHolder.textokunan.setText(StringHelper.numberFormat(record.getQtyFreePrm()));
        viewHolder.textdepo.setText(record.getWhouseCode());
        viewHolder.textsevkemri.setText(record.getLocationCode());

        return view;

    }

    class ViewHolder {
        public TextView textsirano;
        public TextView textstokadi;
        public TextView textstokkod;
        public TextView textmiktar;
        public TextView textokunan;
        public TextView textdepo;
        public TextView textsevkemri;
    }

}