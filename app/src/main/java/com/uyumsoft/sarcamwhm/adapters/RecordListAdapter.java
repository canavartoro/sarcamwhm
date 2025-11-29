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
import com.uyumsoft.sarcamwhm.models.RecordModel;

import java.util.ArrayList;
import java.util.List;

public class RecordListAdapter extends BaseAdapter {

    private LayoutInflater mInflater;
    private List<RecordModel> recordList;
    private int selectedPos = -1;

    public RecordListAdapter(Activity activity, ArrayList<RecordModel> records) {
        //XML'i alıp View'a çevirecek inflater'ı örnekleyelim
        mInflater = (LayoutInflater) activity.getSystemService(
                Context.LAYOUT_INFLATER_SERVICE);
        //gösterilecek listeyi de alalım
        recordList = records;
    }

    @Override
    public int getCount() {
        if (recordList != null) return recordList.size();
        else return 0;
    }

    @Override
    public RecordModel getItem(int pos) {

        if (recordList != null && pos < recordList.size()) {
            return recordList.get(pos);
        } else {
            return null;
        }

    }

    public void clear() {
        recordList = null;
        selectedPos = -1;
    }

    public void setSelectedPosition(int pos) {
        selectedPos = pos;
        // inform the view of this change
        notifyDataSetChanged();
    }

    public int getSelectedPosition() {
        return selectedPos;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = mInflater.inflate(R.layout.list_records, null);
            RecordListAdapter.ViewHolder viewHolder = new RecordListAdapter.ViewHolder();
            viewHolder.linearLayout = view.findViewById(R.id.linearLayout_list_records);
            viewHolder.txtDocNo = view.findViewById(R.id.textDocNo_orders);
            viewHolder.txtDocDate = view.findViewById(R.id.textDocDate_orders);
            viewHolder.txtEntityCode = view.findViewById(R.id.txtEntityCode);
            viewHolder.txtEntityName = view.findViewById(R.id.txtEntityName);
            viewHolder.txtWarehouseCode = view.findViewById(R.id.txtWarehouseCode);
            viewHolder.txtWarehouseName = view.findViewById(R.id.txtWarehouseName);

            view.setTag(viewHolder);
        }
        RecordListAdapter.ViewHolder viewHolder = (RecordListAdapter.ViewHolder) view.getTag();
        final RecordModel record = recordList.get(position);
        viewHolder.txtDocNo.setText(record.getDocNo());
        viewHolder.txtDocDate.setText(record.getDocDate().toString());
        viewHolder.txtEntityCode.setText(record.getEntityCode());
        viewHolder.txtEntityName.setText(record.getEntityName());
        viewHolder.txtWarehouseCode.setText(record.getWarehouseCode());
        viewHolder.txtWarehouseName.setText(record.getWarehouseName());

        if (position == selectedPos) {
            viewHolder.linearLayout.setBackgroundColor(Color.parseColor("#f3bebc"));
        } else {
            viewHolder.linearLayout.setBackgroundColor(Color.TRANSPARENT);
        }

        return view;

    }

    class ViewHolder {
        public LinearLayout linearLayout;
        public TextView txtDocNo;
        public TextView txtDocDate;
        public TextView txtEntityCode;
        public TextView txtEntityName;
        public TextView txtWarehouseCode;
        public TextView txtWarehouseName;
    }
}
