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
import com.uyumsoft.sarcamwhm.models.RafHareketD;

import java.util.ArrayList;
import java.util.List;

public class RafHareketDetayAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<RafHareketD> recordList;
    public RafHareketDetayAdapter(Activity activity, List<RafHareketD> records) {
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
    public RafHareketD getItem(int position) {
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

        }

        if(view == null){
            view = mInflater.inflate(R.layout.list_location_info, null);
            ViewHolder viewHolder = new ViewHolder();
            TextView code =
                    (TextView) view.findViewById(R.id.ItemCode);
            TextView description =
                    (TextView) view.findViewById(R.id.ItemName);

            viewHolder.setCode(code);
            viewHolder.setDescription(description);
            view.setTag(viewHolder);
        }
        ViewHolder viewHolder = (ViewHolder)view.getTag();
        viewHolder.getCode().setText(recordList.get(position).getItemCode());
        viewHolder.getDescription().setText(StringHelper.numberFormat(recordList.get(position).getQtyPrm()));

        return view;

    }


}
