package com.uyumsoft.sarcamwhm.activities.sevkiyat.adapters;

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
import com.uyumsoft.sarcamwhm.models.ItemQualityModel;
import com.uyumsoft.sarcamwhm.rest.ItemPickingDetail;

import java.util.ArrayList;
import java.util.List;

public class DetailsAdapter extends BaseAdapter {

    private LayoutInflater mInflater;
    private List<ItemPickingDetail> recordList;

    public DetailsAdapter(Activity activity, List<ItemPickingDetail> records) {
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
    public ItemPickingDetail getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    private int selectedIndex = -1;

    public int getSelectedIndex() {
        return selectedIndex;
    }

    public void setSelectedIndex(int i) {
        selectedIndex = i;
        notifyDataSetInvalidated();
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        class ViewHolder {
            private TextView textStokKod;
            private TextView textStokAd;
            private TextView textSevkemri;
            private TextView textokutulan;
            private TextView textkoli;
            private TextView textonerilen;
            private LinearLayout layout;

            public TextView getTextStokKod() {
                return textStokKod;
            }

            public void setTextStokKod(TextView textView) {
                this.textStokKod = textView;
            }

            public TextView getTextStokAd() {
                return textStokAd;
            }

            public void setTextStokAd(TextView textStokAd) {
                this.textStokAd = textStokAd;
            }

            public TextView getTextSevkemri() {
                return textSevkemri;
            }

            public void setTextSevkemri(TextView textSevkemri) {
                this.textSevkemri = textSevkemri;
            }

            public TextView getTextokutulan() {
                return textokutulan;
            }

            public void setTextokutulan(TextView textView) {
                this.textokutulan = textView;
            }

            public TextView getTextkoli() {
                return textkoli;
            }

            public void setTextkoli(TextView textView) {
                this.textkoli = textView;
            }

            public TextView getTextonerilen() {
                return textonerilen;
            }

            public void setTextonerilen(TextView textView) {
                this.textonerilen = textView;
            }

            public LinearLayout getLayout() {
                return layout;
            }

            public void setLayout(LinearLayout l) {
                layout = l;
            }
        }

        if (view == null) {
            view = mInflater.inflate(R.layout.list_item_details_sevkiyat, null);
            ViewHolder viewHolder = new ViewHolder();
            viewHolder.setTextStokKod((TextView) view.findViewById(R.id.textStokKod));
            viewHolder.setTextStokAd((TextView) view.findViewById(R.id.textStokAd));
            viewHolder.setTextSevkemri((TextView) view.findViewById(R.id.textSevkemri));
            viewHolder.setTextokutulan((TextView) view.findViewById(R.id.textokutulan));
            viewHolder.setTextkoli((TextView) view.findViewById(R.id.textkoli));
            viewHolder.setTextonerilen((TextView) view.findViewById(R.id.textonerilen));
            viewHolder.setLayout(view.findViewById(R.id.list_item_details_sevkiyat));
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        ItemPickingDetail record = recordList.get(position);
        viewHolder.getTextStokKod().setText(record.getStokKod());
        viewHolder.getTextStokAd().setText(record.getStokAd());
        viewHolder.getTextSevkemri().setText("");
        viewHolder.getTextokutulan().setText("0");
        viewHolder.getTextkoli().setText("0");
        viewHolder.getTextonerilen().setText("0");
        if (selectedIndex == position) {
            viewHolder.getLayout().setBackgroundColor(Color.parseColor("#CDD3D8"));
        } else {
            viewHolder.getLayout().setBackgroundColor(Color.WHITE);
        }
        return view;

    }


}