package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;
import com.uyumsoft.sarcamwhm.rest.KmkWoAcAddMtrD;

import java.util.ArrayList;
import java.util.List;

public class KmkWoAcAddMtrMAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<KmkWoAcAddMtrD> recordList;

    public KmkWoAcAddMtrMAdapter(Activity activity, ArrayList<KmkWoAcAddMtrD> records) {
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
    public KmkWoAcAddMtrD getItem(int position) {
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
            private EditText qty;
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

            public void setDescription(TextView description) {
                this.description = description;
            }

            public TextView getUnit() {
                return unit;
            }

            public void setUnit(TextView unit) {
                this.unit = unit;
            }

            public EditText getQty() {
                return qty;
            }

            public void setQty(EditText qty) {
                this.qty = qty;
            }


            public TextView getQtyLabel() {
                return qtyLabel;
            }

            public void setQtyLabel(TextView qtyLabel) {
                this.qtyLabel = qtyLabel;
            }
        }

        if (view == null) {
            view = mInflater.inflate(R.layout.list_kmkwoacadd_item, null);
            ViewHolder viewHolder = new ViewHolder();
            TextView code =
                    (TextView) view.findViewById(R.id.itemCode);
            TextView description =
                    (TextView) view.findViewById(R.id.itemName);
            TextView unit =
                    (TextView) view.findViewById(R.id.textUnit);
            EditText qty =
                    (EditText) view.findViewById(R.id.textQtyPrm);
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
        final ViewHolder viewHolder = (ViewHolder) view.getTag();
        final KmkWoAcAddMtrD record = recordList.get(position);

        viewHolder.getCode().setText(record.getItemCode());
        viewHolder.getDescription().setText(record.getItemName());
        viewHolder.getUnit().setText(record.getUnitCode());
        viewHolder.getQty().setText(String.format("%,.0f", record.getQtyRemainder()));
        viewHolder.getQty().setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if ((keyEvent.getAction() == KeyEvent.ACTION_DOWN) && (i == KeyEvent.KEYCODE_ENTER)) {
                    if (viewHolder.getQty().getText() != null) {
                        try {
                            record.setQty(record.getQty());
                            record.setQtyRemainder(Double.parseDouble(viewHolder.getQty().getText().toString()));
                            record.setQtyDiff(record.getQty() - record.getQtyRemainder());
                        } catch (Exception exception) {
                            exception.printStackTrace();
                        }
                    }
                    return true;
                }
                return false;
            }
        });
        viewHolder.getAddstring01().setText(record.getLotCode());

        return view;

    }


}
