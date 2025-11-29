package com.uyumsoft.sarcamwhm.models;

public class DoctraModel {

    public int BRANCH_ID;
    public int CO_ID;
    public int USER_ID;
    public int DOC_TRA_ID;
    public String DOC_TRA_CODE;
    public String DOC_TRA_NAME;
    public int INVENTORY_STATUS;
    public int IS_TRANSFER;
    public boolean IS_REQUIRED_ENTITY;
    public boolean IS_REQUIRED_PROJECT;
    private boolean IS_DOC_NO_MOVE_TO_VOUCHER_NO;

    public DoctraModel(int branch_id, int co_id, int user_id, int doc_tra_id, String doc_tra_code, String doc_tra_name, int inventory_status, boolean is_required_entity, boolean is_required_project, boolean is_doc_no_move_to_voucher_no) {
        this.BRANCH_ID = branch_id;
        this.CO_ID = co_id;
        this.USER_ID = user_id;
        this.DOC_TRA_ID = doc_tra_id;
        this.DOC_TRA_CODE = doc_tra_code;
        this.DOC_TRA_NAME = doc_tra_name;
        this.INVENTORY_STATUS = inventory_status;
        this.IS_REQUIRED_ENTITY = is_required_entity;
        this.IS_REQUIRED_PROJECT = is_required_project;
        this.IS_DOC_NO_MOVE_TO_VOUCHER_NO = is_doc_no_move_to_voucher_no;
    }

    public int getBRANCH_ID() {
        return BRANCH_ID;
    }

    public void setBRANCH_ID(int i) {
        this.BRANCH_ID = i;
    }

    public int getCO_ID() {
        return CO_ID;
    }

    public void setCO_ID(int i) {
        this.CO_ID = i;
    }

    public int getUSER_ID() {
        return USER_ID;
    }

    public void setUSER_ID(int i) {
        this.USER_ID = i;
    }

    public int getDOC_TRA_ID() {
        return DOC_TRA_ID;
    }

    public void setDOC_TRA_ID(int i) {
        this.DOC_TRA_ID = i;
    }

    public String getDOC_TRA_CODE() {
        return DOC_TRA_CODE;
    }

    public void setDOC_TRA_CODE(String s) {
        this.DOC_TRA_CODE = s;
    }

    public String getDOC_TRA_NAME() {
        return DOC_TRA_NAME;
    }

    public void setDOC_TRA_NAME(String s) {
        this.DOC_TRA_NAME = s;
    }

    public int getINVENTORY_STATUS() {
        return INVENTORY_STATUS;
    }

    public void setINVENTORY_STATUS(int i) {
        this.INVENTORY_STATUS = i;
    }

    public int getIS_TRANSFER() {
        return IS_TRANSFER;
    }

    public void setIS_TRANSFER(int IS_TRANSFER) {
        this.IS_TRANSFER = IS_TRANSFER;
    }

    public boolean isIS_REQUIRED_ENTITY() {
        return IS_REQUIRED_ENTITY;
    }

    public void setIS_REQUIRED_ENTITY(boolean b) {
        this.IS_REQUIRED_ENTITY = b;
    }

    public boolean isIS_REQUIRED_PROJECT() {
        return IS_REQUIRED_PROJECT;
    }

    public void setIS_REQUIRED_PROJECT(boolean b) {
        this.IS_REQUIRED_PROJECT = b;
    }

    public boolean getIS_DOC_NO_MOVE_TO_VOUCHER_NO() {
        return IS_DOC_NO_MOVE_TO_VOUCHER_NO;
    }

    public void setIS_DOC_NO_MOVE_TO_VOUCHER_NO(boolean b) {
        this.IS_DOC_NO_MOVE_TO_VOUCHER_NO = b;
    }
}
