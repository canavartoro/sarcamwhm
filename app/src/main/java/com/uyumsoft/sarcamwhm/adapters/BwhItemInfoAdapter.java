package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;

import java.util.ArrayList;
import java.util.List;

public class BwhItemInfoAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<BwhItemModel> recordList;
    public BwhItemInfoAdapter(Activity activity, ArrayList<BwhItemModel> records) {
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
    public BwhItemModel getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        class ViewHolder {
            private TextView code;
            private TextView description;
            private TextView unit;
            private TextView qty;
            private TextView qtyprmread;
            private TextView qtyLabel;

            public TextView getAddstring01() {
                return addstring01;
            }

            public void setAddstring01(TextView addstring01) {
                this.addstring01 = addstring01;
            }

            private TextView addstring01;


            public TextView getCode() {
                return code;
            }

            public void setCode(TextView code) {
                this.code = code;
            }

            public TextView getDescription() {
                return description;
            }

            public void setDescription(TextView textView) {
                this.description = textView;
            }

            public TextView getUnit() {
                return unit;
            }

            public void setUnit(TextView textView) {
                this.unit = textView;
            }

            public TextView getQty() {
                return qty;
            }

            public void setQty(TextView qty) {
                this.qty = qty;
            }


            public TextView getQtyLabel() {
                return qtyLabel;
            }

            public void setQtyLabel(TextView qtyLabel) {
                this.qtyLabel = qtyLabel;
            }
        }

        if(view == null){
            view = mInflater.inflate(R.layout.list_bwh_item_info, null);
            ViewHolder viewHolder = new ViewHolder();
            TextView code =
                    (TextView) view.findViewById(R.id.itemCode);
            TextView description =
                    (TextView) view.findViewById(R.id.itemName);
            TextView unit =
                    (TextView) view.findViewById(R.id.textUnit);
            TextView qty =
                    (TextView) view.findViewById(R.id.textQtyPrm);
            TextView addstring01 =
                    (TextView) view.findViewById(R.id.textAddString01);
            //qty.addTextChangedListener(new NumberTextWatcherForThousand(qty));
            //qtyprmread.addTextChangedListener(new NumberTextWatcherForThousand(qtyprmread));
            TextView qtyLabel =
                    (TextView) view.findViewById(R.id.textViewQtyLabel);
            viewHolder.setCode(code);
            viewHolder.setDescription(description);
            viewHolder.setUnit(unit);
            viewHolder.setQty(qty);
            viewHolder.setQtyLabel(qtyLabel);
            viewHolder.setAddstring01(addstring01);
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder)view.getTag();
        final BwhItemModel record = recordList.get(position);

        viewHolder.getCode().setText(record.ItemCode);
        viewHolder.getDescription().setText(record.ItemName);
        viewHolder.getUnit().setText(record.UnitName);
        viewHolder.getQty().setText( String.format("%,.0f", record.Qty));
        viewHolder.getAddstring01().setText(record.AddStrin01);


        return view;

    }


}

