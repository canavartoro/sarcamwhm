package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.DateDeserializer;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.models.ReferralOrderDetail;

import java.util.ArrayList;
import java.util.List;

public class SelectOrderDAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<ReferralOrderDetail> recordList;

    public SelectOrderDAdapter(Activity activity, ArrayList<ReferralOrderDetail> records) {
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
    public ReferralOrderDetail getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_orderd_select, null);
        TextView entityName =
                (TextView) satirView.findViewById(R.id.entityName);
        TextView docNo =
                (TextView) satirView.findViewById(R.id.docNo);
        TextView date =
                (TextView) satirView.findViewById(R.id.textDate);
        TextView qty =
                (TextView) satirView.findViewById(R.id.textQtyPrm);

        final ReferralOrderDetail record = recordList.get(position);

        entityName.setText(record.EntityName);
        docNo.setText(record.DocNo);
        date.setText(StringHelper.formatDateString(record.DocDate));
        qty.setText(record.Qty.toString());

        return satirView;
    }
}
