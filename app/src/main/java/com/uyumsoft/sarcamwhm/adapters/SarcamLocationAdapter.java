
package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.AssetLocationModel;
import com.uyumsoft.sarcamwhm.rest.SarcamLocation;

import java.util.List;

public class SarcamLocationAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<SarcamLocation> recordList;

    public SarcamLocationAdapter(Activity activity, List<SarcamLocation> records) {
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
    public SarcamLocation getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_asset_location_select, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.locationCode);
        TextView description =
                (TextView) satirView.findViewById(R.id.locationName);

        final SarcamLocation record = recordList.get(position);

        code.setText(record.getLocation_code());
        description.setText(String.format("%s %s", record.getDescription(), record.getWhouse_code()));
        return satirView;
    }
}