package com.uyumsoft.sarcamwhm.models;

import java.util.List;

public class ListFilterModel {
    public String searchText;
    public String barcode;
    public int id;
    public int filterId;
    public int location_type;
    public int location_id;
    public int branch_id;
    public int co_id;
    public int item_id;
    public int wcenter_id;
    public int sourceApp;
    public int purchaseSales;
    public int entity_id;
    public int doctra_id;
    public String doc_date;
    public String due_date;
    public String entity_code;
    public String doctra;
    public List<Integer> orderMasterNoList;
    public int document_m_id;
    public int document_d_id;
    public int barcode_type ;
    public int parent_barcode_id ;
    public int terminal_params_id;
    public int more_than_order_qty;




    public void setSearchText(String s) {
        this.searchText = s;
    }

    public String getSearchText() {
        return searchText;
    }
    public ListFilterModel(String s){
        this.searchText = s;
    }
}
