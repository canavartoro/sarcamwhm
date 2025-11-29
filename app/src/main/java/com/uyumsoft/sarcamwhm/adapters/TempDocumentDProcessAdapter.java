package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.StaticConfig;
import com.uyumsoft.sarcamwhm.models.TempDocumentDModel;

import java.util.ArrayList;
import java.util.List;

public class TempDocumentDProcessAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<TempDocumentDModel> recordList;
    public TempDocumentDProcessAdapter(Activity activity, ArrayList<TempDocumentDModel> records) {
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
    public TempDocumentDModel getItem(int position) {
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

            private TextView attribute1;
            private TextView attribute2;
            private TextView attribute3;

            private TextView qualityId;
            private TextView colorId;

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

            public TextView getQtyprmread() {
                return qtyprmread;
            }

            public void setQtyprmread(TextView textView) {
                this.qtyprmread = textView;
            }

            public TextView getQtyLabel() {
                return qtyLabel;
            }

            public void setQtyLabel(TextView textView) {
                this.qtyLabel = textView;
            }

            public TextView getAttribute1() {
                return attribute1;
            }

            public void setAttribute1(TextView textView) {
                this.attribute1 = textView;
            }

            public TextView getAttribute2() {
                return attribute2;
            }

            public void setAttribute2(TextView textView) {
                this.attribute2 = textView;
            }

            public TextView getAttribute3() {
                return attribute3;
            }

            public void setAttribute3(TextView textView) {
                this.attribute3 = textView;
            }

            public TextView getQualityId() {
                return qualityId;
            }

            public void setQualityId(TextView textView) {
                this.qualityId = textView;
            }

            public TextView getColorId() {
                return colorId;
            }

            public void setColorId(TextView textView) {
                this.colorId = textView;
            }
        }

        if(view == null){
            view = mInflater.inflate(R.layout.list_temp_document_d_process, null);
            ViewHolder viewHolder = new ViewHolder();
            TextView code =
                    (TextView) view.findViewById(R.id.itemCode);
            TextView description =
                    (TextView) view.findViewById(R.id.itemName);
            TextView unit =
                    (TextView) view.findViewById(R.id.textUnit);
            TextView qty =
                    (TextView) view.findViewById(R.id.textQtyPrm);
            //qty.addTextChangedListener(new NumberTextWatcherForThousand(qty));
            TextView qtyprmread =
                    (TextView) view.findViewById(R.id.textQtyPrmRead);
            //qtyprmread.addTextChangedListener(new NumberTextWatcherForThousand(qtyprmread));
            TextView qtyLabel =
                    (TextView) view.findViewById(R.id.textViewQtyLabel);

            TextView attribute1 =
                    (TextView) view.findViewById(R.id.attribute1);
            TextView attribute2 =
                    (TextView) view.findViewById(R.id.attribute2);
            TextView attribute3 =
                    (TextView) view.findViewById(R.id.attribute3);

            TextView quality =
                    (TextView) view.findViewById(R.id.quality);
            TextView lot =
                    (TextView) view.findViewById(R.id.lot);

            if (!StaticConfig.getUseItemProperty()) {
                ((LinearLayout)view.findViewById(R.id.item_attribute_layout_list_temp_document_d_process)).setVisibility(View.GONE);
            }
            if (!StaticConfig.getUseItemLot() && !StaticConfig.getUseItemQuality()) {
                ((LinearLayout)view.findViewById(R.id.item_quality_layout_list_temp_document_d_process)).setVisibility(View.GONE);
            }

            viewHolder.setCode(code);
            viewHolder.setDescription(description);
            viewHolder.setUnit(unit);
            viewHolder.setQty(qty);
            viewHolder.setQtyprmread(qtyprmread);
            viewHolder.setQtyLabel(qtyLabel);
            viewHolder.setAttribute1(attribute1);
            viewHolder.setAttribute2(attribute2);
            viewHolder.setAttribute3(attribute3);
            viewHolder.setQualityId(quality);
            viewHolder.setColorId(lot);
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder)view.getTag();
        final TempDocumentDModel record = recordList.get(position);
        viewHolder.getCode().setText(record.ITEM_CODE);
        viewHolder.getDescription().setText(record.ITEM_NAME);
        viewHolder.getUnit().setText(record.UNIT_NAME);
        float qty = Float.parseFloat(record.QTY);
        viewHolder.getQty().setText( String.format("%,.0f",qty));
        float qtyRead = Float.parseFloat(record.QTY_READ);

        viewHolder.getAttribute1().setText(record.getATTRIBUTE1_CODE());
        viewHolder.getAttribute2().setText(record.getATTRIBUTE2_CODE());
        viewHolder.getAttribute3().setText(record.getATTRIBUTE3_CODE());

        viewHolder.getQualityId().setText(record.getQUALITY_CODE());
        viewHolder.getColorId().setText(record.getLOT_CODE());

        viewHolder.getQtyprmread().setText( String.format("%,.0f", qtyRead));

        if (!(Float.parseFloat(record.QTY )> 0)){
            viewHolder.getQty().setVisibility(View.GONE);
            viewHolder.qtyLabel.setVisibility(View.GONE);
        }else{
            viewHolder.getQty().setVisibility(View.VISIBLE);
            viewHolder.qtyLabel.setVisibility(View.VISIBLE);
        }
        return view;

    }


}

