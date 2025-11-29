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

public class ItemInfoAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<BwhItemModel> recordList;

    public ItemInfoAdapter(Activity activity, ArrayList<BwhItemModel> records) {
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

            public TextView getCode() {
                return code;
            }

            public void setCode(TextView textView) {
                this.code = textView;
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

            public void setQty(TextView textView) {
                this.qty = textView;
            }


            public TextView getQtyLabel() {
                return qtyLabel;
            }

            public void setQtyLabel(TextView textView) {
                this.qtyLabel = textView;
            }
        }

        if (view == null) {
            view = mInflater.inflate(R.layout.list_item_info, null);
            ViewHolder viewHolder = new ViewHolder();
            TextView code =
                    (TextView) view.findViewById(R.id.item_attribute_code);
            TextView description =
                    (TextView) view.findViewById(R.id.whouseName);
            TextView unit =
                    (TextView) view.findViewById(R.id.textUnit);
            TextView qty =
                    (TextView) view.findViewById(R.id.textQtyPrm);
            //qty.addTextChangedListener(new NumberTextWatcherForThousand(qty));
            //qtyprmread.addTextChangedListener(new NumberTextWatcherForThousand(qtyprmread));
            TextView qtyLabel =
                    (TextView) view.findViewById(R.id.textViewQtyLabel);
            viewHolder.setCode(code);
            viewHolder.setDescription(description);
            viewHolder.setUnit(unit);
            viewHolder.setQty(qty);
            viewHolder.setQtyLabel(qtyLabel);
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        final BwhItemModel record = recordList.get(position);
        viewHolder.getCode().setText(record.WhouseCode);
        viewHolder.getDescription().setText(record.WhouseName);
        viewHolder.getUnit().setText(record.UnitName);
        viewHolder.getQty().setText(String.format("%,.0f", record.Qty));

        return view;

    }


}

