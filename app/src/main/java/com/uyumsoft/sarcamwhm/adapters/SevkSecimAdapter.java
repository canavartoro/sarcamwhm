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
import com.uyumsoft.sarcamwhm.models.ReferralOrder;

import java.util.ArrayList;
import java.util.List;

public class SevkSecimAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<ReferralOrder> recordList;

    public SevkSecimAdapter(Activity activity, ArrayList<ReferralOrder> records) {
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

    public List<ReferralOrder> getItems() {
        return recordList;
    }

    @Override
    public ReferralOrder getItem(int pos) {
        return recordList.get(pos);
    }

    @Override
    public long getItemId(int pos) {
        return pos;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {

        if(view == null){
            view = mInflater.inflate(R.layout.list_item_sevk_secim, null);
            ViewHolder viewHolder = new ViewHolder();
            viewHolder.textDocNo =  view.findViewById(R.id.txtdocNo_list_item_sevk_secim);
            viewHolder.txtEntityCode =  view.findViewById(R.id.txtEntityCode_list_item_sevk_secim);
            viewHolder.txtEntityName =  view.findViewById(R.id.txtEntityName_list_item_sevk_secim);
            viewHolder.txtTransportTypeCode =  view.findViewById(R.id.txtTransportTypeCode_list_item_sevk_secim);
            viewHolder.txtTransportTypeDesc =  view.findViewById(R.id.txtTransportTypeDesc_list_item_sevk_secim);
            viewHolder.txtShippingAddress1 =  view.findViewById(R.id.txtShippingAddress1_list_item_sevk_secim);
            viewHolder.txtShippingAddress2 =  view.findViewById(R.id.txtShippingAddress2_list_item_sevk_secim);
            viewHolder.txtShippingAddress3 =  view.findViewById(R.id.txtShippingAddress3_list_item_sevk_secim);
            viewHolder.checkSelectSevk =  view.findViewById(R.id.sec_list_item_sevk_secim);
            viewHolder.checkSelectSevk.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                    recordList.get((int)((CheckBox)compoundButton).getTag()).setSelect(b);
                }
            });
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder)view.getTag();
        ReferralOrder record = recordList.get(position);
        viewHolder.textDocNo.setText(record.getDocNo());
        viewHolder.txtEntityCode.setText(record.getEntityCode());
        viewHolder.txtEntityName.setText(record.getEntityName());
        viewHolder.txtTransportTypeCode.setText(record.getTransportTypeCode());
        viewHolder.txtTransportTypeDesc.setText(record.getTransporterDesc());
        viewHolder.txtShippingAddress1.setText(record.getShippingAddress1());
        viewHolder.txtShippingAddress2.setText(record.getShippingAddress2());
        viewHolder.txtShippingAddress3.setText(record.getShippingAddress3());
        viewHolder.checkSelectSevk.setChecked(record.getSelect());
        viewHolder.checkSelectSevk.setTag(position);

        return view;

    }

    class ViewHolder {
        public TextView textDocNo;
        public TextView txtEntityCode;
        public TextView txtEntityName;
        public TextView txtTransportTypeCode;
        public TextView txtTransportTypeDesc;
        public TextView txtShippingAddress1;
        public TextView txtShippingAddress2;
        public TextView txtShippingAddress3;
        public CheckBox checkSelectSevk;
    }

}