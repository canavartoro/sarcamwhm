package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;
import com.uyumsoft.sarcamwhm.rest.MasterQD;

import java.util.ArrayList;
import java.util.List;


public class QualityPointAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<MasterQD> recordList;
    private Integer selectedIndex = -1;

    public QualityPointAdapter(Activity activity, ArrayList<MasterQD> records) {
        //XML'i alıp View'a çevirecek inflater'ı örnekleyelim
        mInflater = (LayoutInflater) activity.getSystemService(
                Context.LAYOUT_INFLATER_SERVICE);
        //gösterilecek listeyi de alalım
        recordList = records;
    }

    public Integer getSelectedIndex() {
        return selectedIndex;
    }

    public void setSelectedIndex(Integer i) {
        this.selectedIndex = i;
        notifyDataSetInvalidated();
    }

    @Override
    public int getCount() {
        return recordList.size();
    }

    @Override
    public MasterQD getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        class ViewHolder {
            private TextView txtKontrolNoktaAdi;
            private TextView txtNitelDeger;
            private TextView txtMinDeger;
            private TextView txtMaxDeger;
            private TextView txtOlcumDeger;
            private TextView txtNitelOlcumDeger;
            private LinearLayout linear1,linear2,linear3;

            public TextView getTxtKontrolNoktaAdi() {
                return txtKontrolNoktaAdi;
            }

            public void setTxtKontrolNoktaAdi(TextView t) {
                this.txtKontrolNoktaAdi = t;
            }

            public TextView getTxtNitelDeger() {
                return txtNitelDeger;
            }

            public void setTxtNitelDeger(TextView t) {
                this.txtNitelDeger = t;
            }

            public TextView getTxtMinDeger() {
                return txtMinDeger;
            }

            public void setTxtMinDeger(TextView t) {
                this.txtMinDeger = t;
            }

            public TextView getTxtMaxDeger() {
                return txtMaxDeger;
            }

            public void setTxtMaxDeger(TextView t) {
                this.txtMaxDeger = t;
            }

            public TextView getTxtOlcumDeger() {
                return txtOlcumDeger;
            }

            public void setTxtOlcumDeger(TextView t) {
                this.txtOlcumDeger = t;
            }

            public TextView getTxtNitelOlcumDeger() {
                return txtNitelOlcumDeger;
            }

            public void setTxtNitelOlcumDeger(TextView t) {
                this.txtNitelOlcumDeger = t;
            }

            public LinearLayout getLinear1() {
                return linear1;
            }

            public void setLinear1(LinearLayout l) {
                this.linear1 = l;
            }

            public LinearLayout getLinear2() {
                return linear2;
            }

            public void setLinear2(LinearLayout l) {
                this.linear2 = l;
            }

            public LinearLayout getLinear3() {
                return linear3;
            }

            public void setLinear3(LinearLayout l) {
                this.linear3 = l;
            }
        }

        if (view == null) {
            view = mInflater.inflate(R.layout.list_qltt_lqc_d, null);
            ViewHolder viewHolder = new ViewHolder();
            viewHolder.setTxtKontrolNoktaAdi(view.findViewById(R.id.txtKontrolNoktaAdi));
            viewHolder.setTxtMinDeger(view.findViewById(R.id.txtMinDeger));
            viewHolder.setTxtMaxDeger(view.findViewById(R.id.txtMaxDeger));
            viewHolder.setTxtNitelDeger(view.findViewById(R.id.txtNitelDeger));
            viewHolder.setTxtOlcumDeger(view.findViewById(R.id.txtOlcumDeger));
            viewHolder.setTxtNitelOlcumDeger(view.findViewById(R.id.txtNitelOlcumDeger));
            viewHolder.setLinear1(view.findViewById(R.id.linear1));
            viewHolder.setLinear2(view.findViewById(R.id.linear2));
            viewHolder.setLinear3(view.findViewById(R.id.linear3));
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        final MasterQD record = recordList.get(position);
        viewHolder.getTxtKontrolNoktaAdi().setText(record.getControl_point_code() + " " + record.getControl_point_desc());
        viewHolder.getTxtMaxDeger().setText(StringHelper.numberFormat3(record.getMax_point_qty()));
        viewHolder.getTxtMinDeger().setText(StringHelper.numberFormat3(record.getMin_point_qty()));
        viewHolder.getTxtOlcumDeger().setText(StringHelper.numberFormat3(record.getPoint_qty()));
        if (record.getPoint_type() == 1) {
            viewHolder.getTxtNitelDeger().setText(record.getSample());
        }
        else {
            viewHolder.getTxtNitelDeger().setText(record.getUnit_code());
        }

        if (selectedIndex == position) {
            viewHolder.getLinear1().setBackgroundColor(Color.parseColor("#aebfcc"));
            viewHolder.getLinear2().setBackgroundColor(Color.parseColor("#aebfcc"));
            viewHolder.getLinear3().setBackgroundColor(Color.parseColor("#aebfcc"));
        }
        else {
            viewHolder.getLinear1().setBackgroundColor(Color.parseColor("#edeff1"));
            viewHolder.getLinear2().setBackgroundColor(Color.parseColor("#edeff1"));
            viewHolder.getLinear3().setBackgroundColor(Color.parseColor("#edeff1"));
        }

        return view;

    }


}