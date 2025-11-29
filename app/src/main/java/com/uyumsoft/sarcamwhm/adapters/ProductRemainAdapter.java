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
import com.uyumsoft.sarcamwhm.models.KmkTransferDInfo;
import com.uyumsoft.sarcamwhm.models.TempDocumentDModel;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductRemainAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private ArrayList<KmkTransferDInfo> recordList;

    public ProductRemainAdapter(Activity activity, ArrayList<KmkTransferDInfo> records) {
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
    public KmkTransferDInfo getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        class ProductRemainViewHolder {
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

            public void setCode(TextView code) {
                this.code = code;
            }

            public TextView getDescription() {
                return description;
            }

            public void setDescription(TextView description) {
                this.description = description;
            }

            public TextView getUnit() {
                return unit;
            }

            public void setUnit(TextView unit) {
                this.unit = unit;
            }

            public TextView getQty() {
                return qty;
            }

            public void setQty(TextView qty) {
                this.qty = qty;
            }

            public TextView getQtyprmread() {
                return qtyprmread;
            }

            public void setQtyprmread(TextView qtyprmread) {
                this.qtyprmread = qtyprmread;
            }

            public TextView getQtyLabel() {
                return qtyLabel;
            }

            public void setQtyLabel(TextView qtyLabel) {
                this.qtyLabel = qtyLabel;
            }

            public TextView getAttribute1() {
                return attribute1;
            }

            public void setAttribute1(TextView attribute1) {
                this.attribute1 = attribute1;
            }

            public TextView getAttribute2() {
                return attribute2;
            }

            public void setAttribute2(TextView attribute2) {
                this.attribute2 = attribute2;
            }

            public TextView getAttribute3() {
                return attribute3;
            }

            public void setAttribute3(TextView attribute3) {
                this.attribute3 = attribute3;
            }

            public TextView getQualityId() {
                return qualityId;
            }

            public void setQualityId(TextView qualityId) {
                this.qualityId = qualityId;
            }

            public TextView getColorId() {
                return colorId;
            }

            public void setColorId(TextView colorId) {
                this.colorId = colorId;
            }
        }

        if (view == null) {
            view = mInflater.inflate(R.layout.list_temp_document_d_process, null);
            ProductRemainViewHolder viewHolder = new ProductRemainViewHolder();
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
                ((LinearLayout) view.findViewById(R.id.item_attribute_layout_list_temp_document_d_process)).setVisibility(View.GONE);
            }
            if (!StaticConfig.getUseItemLot() && !StaticConfig.getUseItemQuality()) {
                ((LinearLayout) view.findViewById(R.id.item_quality_layout_list_temp_document_d_process)).setVisibility(View.GONE);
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
        ProductRemainViewHolder viewHolder = (ProductRemainViewHolder) view.getTag();
        final KmkTransferDInfo record = recordList.get(position);
        viewHolder.getCode().setText(record.getItemCode());
        viewHolder.getDescription().setText(record.getItemName());
        viewHolder.getUnit().setText(record.getUnitCode());

        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        DecimalFormat format = new DecimalFormat("0.##", symbols);

        viewHolder.getQty().setText(format.format(record.getQty()));

        viewHolder.getAttribute1().setText(record.getItemAttributeCode1());
        viewHolder.getAttribute2().setText(record.getItemAttributeCode2());
        viewHolder.getAttribute3().setText(record.getItemAttributeCode3());

        viewHolder.getQualityId().setText(record.getQualityCode());
        viewHolder.getColorId().setText(record.getLotCode());

        viewHolder.getQtyprmread().setText("");

        return view;

    }


}
