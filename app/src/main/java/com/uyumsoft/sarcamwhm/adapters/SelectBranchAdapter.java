package com.uyumsoft.sarcamwhm.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.models.BranchModel;

import java.util.ArrayList;
import java.util.List;

public class SelectBranchAdapter extends BaseAdapter {

    private LayoutInflater mInflater;
    private List<BranchModel> recordList;

    public SelectBranchAdapter(Activity activity, ArrayList<BranchModel> branchModels) {
        //XML'i alıp View'a çevirecek inflater'ı örnekleyelim
        mInflater = (LayoutInflater) activity.getSystemService(
                Context.LAYOUT_INFLATER_SERVICE);
        //gösterilecek listeyi de alalım
        recordList = branchModels;
    }

    @Override
    public int getCount() {
        return recordList.size();
    }

    @Override
    public BranchModel getItem(int position) {
        return recordList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        View satirView;

        satirView = mInflater.inflate(R.layout.list_branch_select, null);
        TextView code = satirView.findViewById(R.id.branchCode);
        TextView description = satirView.findViewById(R.id.branchName);

        final BranchModel record = recordList.get(position);

        code.setText(record.BranchCode);
        description.setText(record.BranchDesc);
        return satirView;
    }
}
