package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;

import java.util.ArrayList;
import java.util.List;

public class SelectCoEntityAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<CoEntityModel> recordList;
    public SelectCoEntityAdapter(Activity activity, ArrayList<CoEntityModel> records) {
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
    public CoEntityModel getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_co_entity_select, null);
        TextView code =
                (TextView) satirView.findViewById(R.id.entityCode);
        TextView description =
                (TextView) satirView.findViewById(R.id.entityName);
        TextView cityTown =
                (TextView) satirView.findViewById(R.id.textCityTown);

        final CoEntityModel record = recordList.get(position);

        code.setText(record.EntityCode);
        description.setText(record.EntityName);
        cityTown.setVisibility(View.VISIBLE);
        if(record.TownName != null && record.CityName != null)
        {

        }
        else if(record.TownName == null && record.CityName != null)
        {
            cityTown.setText(record.CityName);
        }
        else
        {
            cityTown.setVisibility(View.GONE);
        }
        return satirView;
    }
}
