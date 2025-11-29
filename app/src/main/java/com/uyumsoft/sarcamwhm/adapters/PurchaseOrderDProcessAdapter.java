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
import com.uyumsoft.sarcamwhm.models.PurchaseOrderDModel;

import java.util.ArrayList;
import java.util.List;

public class PurchaseOrderDProcessAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<PurchaseOrderDModel> recordList;
    public PurchaseOrderDProcessAdapter(Activity activity, ArrayList<PurchaseOrderDModel> records) {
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
    public PurchaseOrderDModel getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        class ViewHolder {
            private TextView itemCode;
            private TextView itemName;
            private TextView unitCode;
            private TextView qtyprm;
            private TextView docNo;
            private TextView deliveryDate;
            private CheckBox checkOrderD;

            public CheckBox getCheckOrderD() {
                return checkOrderD;
            }

            public void setCheckOrderD(CheckBox checkOrderD) {
                this.checkOrderD = checkOrderD;
            }

            public TextView getItemCode() {
                return itemCode;
            }

            public void setItemCode(TextView itemCode) {
                this.itemCode = itemCode;
            }

            public TextView getItemName() {
                return itemName;
            }

            public void setItemName(TextView itemName) {
                this.itemName = itemName;
            }

            public TextView getUnitCode() {
                return unitCode;
            }

            public void setUnitCode(TextView unitCode) {
                this.unitCode = unitCode;
            }

            public TextView getQtyprm() {
                return qtyprm;
            }

            public void setQtyprm(TextView qtyprm) {
                this.qtyprm = qtyprm;
            }

            public TextView getDocNo() {
                return docNo;
            }

            public void setDocNo(TextView docNo) {
                this.docNo = docNo;
            }

            public TextView getDeliveryDate() {
                return deliveryDate;
            }

            public void setDeliveryDate(TextView deliveryDate) {
                this.deliveryDate = deliveryDate;
            }
        }

        if(view == null){
            view = mInflater.inflate(R.layout.list_purchase_order_d, null);
            ViewHolder viewHolder = new ViewHolder();
            TextView code =
                    (TextView) view.findViewById(R.id.itemCode);
            TextView description =
                    (TextView) view.findViewById(R.id.itemName);
            TextView unit =
                    (TextView) view.findViewById(R.id.textUnit);
            TextView qty =
                    (TextView) view.findViewById(R.id.textQtyPrm);
            TextView docno =
                    (TextView) view.findViewById(R.id.textDocNo);
            TextView DeliveryDate =
                    (TextView) view.findViewById(R.id.textDeliveryDate);
            CheckBox checkOrderD =  (CheckBox) view.findViewById(R.id.checkOrderD);


            viewHolder.setItemCode(code);
            viewHolder.setItemName(description);
            viewHolder.setUnitCode(unit);
            viewHolder.setQtyprm(qty);
            viewHolder.setDocNo(docno);
            viewHolder.setDeliveryDate(DeliveryDate);
            viewHolder.setCheckOrderD(checkOrderD);

            view.setTag(viewHolder);
        }

        ViewHolder viewHolder = (ViewHolder)view.getTag();
        final PurchaseOrderDModel record = recordList.get(position);
        viewHolder.getItemCode().setText(record.ITEM_CODE);
        viewHolder.getItemName().setText(record.ITEM_NAME);
        viewHolder.getUnitCode().setText(record.UNIT_DESC);
        viewHolder.getQtyprm().setText(String.format("%.0f", record.QTY));
        viewHolder.getDocNo().setText(record.DOC_NO);
        viewHolder.getDeliveryDate().setText(record.DOC_DATE_S);


        viewHolder.checkOrderD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                record.IsSelected = isChecked;
            }
        });

        viewHolder.checkOrderD.setChecked(record.IsSelected);

        return view;

    }


}

