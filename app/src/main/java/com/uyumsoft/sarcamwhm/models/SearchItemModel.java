package com.uyumsoft.sarcamwhm.models;

public class SearchItemModel {
    public int source_type;
    public Boolean is_use_rate;
    public Boolean is_group_on_by_barcode_id;
    public int barcode_id;
    public int parent_barcode_id;
    public int branch_id;
    public int whouse_id;
    public String search_text;
    public int item_id;
    public String item_code;
    public String item_name;
    public int item_unit_id;
    public Float item_qty_prm;
    public int unit_id;
    public Float qty;
    public int read_unit_id;
    public Float read_qty;
    public int position;
    public String unit_code;
    public int location_id;
    public String location_code;

    public SearchItemModel(int _source_type,
                           Boolean _is_use_rate,
                           Boolean _is_group_on_by_barcode_id,
                           int _barcode_id,
                           int _parent_barcode_id,
                           int _branch_id,
                           int _whouse_id,
                           String _search_text,
                           int _item_id,
                           String _item_code,
                           String _item_name,
                           int _item_unit_id,
                           Float _item_qty_prm,
                           int _unit_id,
                           Float _qty,
                           int _read_unit_id,
                           Float _read_qty,
                           String _unit_code,
                           int _location_id,
                           String _location_code) {
        this.source_type = _source_type;
        this.is_use_rate = _is_use_rate;
        this.is_group_on_by_barcode_id = _is_group_on_by_barcode_id;
        this.barcode_id = _barcode_id;
        this.parent_barcode_id = _parent_barcode_id;
        this.branch_id = _branch_id;
        this.whouse_id = _whouse_id;
        this.search_text = _search_text;
        this.item_id = _item_id;
        this.item_code = _item_code;
        this.item_name = _item_name;
        this.item_unit_id = _item_unit_id;
        this.item_qty_prm = _item_qty_prm;
        this.unit_id = _unit_id;
        this.qty = _qty;
        this.read_unit_id = _read_unit_id;
        this.read_qty = _read_qty;
        this.unit_code = _unit_code;
        this.location_id = _location_id;
        this.location_code = _location_code;
    }
}
