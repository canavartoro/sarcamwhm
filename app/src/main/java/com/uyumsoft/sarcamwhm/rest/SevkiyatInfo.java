package com.uyumsoft.sarcamwhm.rest;

import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.ReferralOrder;
import com.uyumsoft.sarcamwhm.models.ReferralOrderDetail;

import java.util.ArrayList;
import java.util.List;

public class SevkiyatInfo {

    public SevkiyatInfo() {
    }

    private int Id = 0;
    private String DocNo = "";
    private String SevkEmriNo = "";
    private String Client = "";
    private String Address1 = "";
    private String Address2 = "";
    private String Address3 = "";
    private String Town = "";
    private String City = "";
    private String Country = "";
    private char IsProcess = ' ';
    private double PackageCount = 0.0;
    private Boolean IsActive = false;
    private int SevkEmriId = 0;
    private int EntityId = 0;
    private int WhouseId = 0;
    private int ShippingEntityId = 0;
    private String ShippingEntityCode = "";
    private String ShippingEntityName = "";
    private String Note1 = "";
    private String Note2 = "";
    private String Note3 = "";

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getDocNo() {
        return DocNo;
    }

    public void setDocNo(String docNo) {
        DocNo = docNo;
    }

    public String getSevkEmriNo() {
        return SevkEmriNo;
    }

    public void setSevkEmriNo(String sevkEmriNo) {
        SevkEmriNo = sevkEmriNo;
    }

    public String getClient() {
        return Client;
    }

    public void setClient(String client) {
        Client = client;
    }

    public String getAddress1() {
        return Address1;
    }

    public void setAddress1(String address1) {
        Address1 = address1;
    }

    public String getAddress2() {
        return Address2;
    }

    public void setAddress2(String address2) {
        Address2 = address2;
    }

    public String getAddress3() {
        return Address3;
    }

    public void setAddress3(String address3) {
        Address3 = address3;
    }

    public String getTown() {
        return Town;
    }

    public void setTown(String town) {
        Town = town;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    public char getIsProcess() {
        return IsProcess;
    }

    public void setIsProcess(char isProcess) {
        IsProcess = isProcess;
    }

    public double getPackageCount() {
        return PackageCount;
    }

    public void setPackageCount(double packageCount) {
        PackageCount = packageCount;
    }

    public Boolean getActive() {
        return IsActive;
    }

    public void setActive(Boolean active) {
        IsActive = active;
    }

    public int getSevkEmriId() {
        return SevkEmriId;
    }

    public void setSevkEmriId(int sevkEmriId) {
        SevkEmriId = sevkEmriId;
    }

    public int getEntityId() {
        return EntityId;
    }

    public void setEntityId(int entityId) {
        EntityId = entityId;
    }

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int whouseId) {
        WhouseId = whouseId;
    }

    public int getShippingEntityId() {
        return ShippingEntityId;
    }

    public void setShippingEntityId(int shippingEntityId) {
        ShippingEntityId = shippingEntityId;
    }

    public String getShippingEntityCode() {
        return ShippingEntityCode;
    }

    public void setShippingEntityCode(String shippingEntityCode) {
        ShippingEntityCode = shippingEntityCode;
    }

    public String getShippingEntityName() {
        return ShippingEntityName;
    }

    public void setShippingEntityName(String shippingEntityName) {
        ShippingEntityName = shippingEntityName;
    }

    public String getNote1() {
        return Note1;
    }

    public void setNote1(String note1) {
        Note1 = note1;
    }

    public String getNote2() {
        return Note2;
    }

    public void setNote2(String note2) {
        Note2 = note2;
    }

    public String getNote3() {
        return Note3;
    }

    public void setNote3(String note3) {
        Note3 = note3;
    }

    public static ArrayList<BranchWhouseModel> toReferralOrder(List<SevkiyatInfo> sevkiyatList) {
        ArrayList<BranchWhouseModel> orderList = new ArrayList<>();
        if (sevkiyatList != null && sevkiyatList.size() > 0) {
            for (int i = 0; i < sevkiyatList.size(); i++) {
                int isactive = 0;
                if (sevkiyatList.get(i).getActive()) isactive = 1;
                BranchWhouseModel referralOrder = new BranchWhouseModel(sevkiyatList.get(i).Id, isactive, sevkiyatList.get(i).getSevkEmriNo(), sevkiyatList.get(i).getClient());

                /*
                            Id = pickings[i].Id,
                            SevkEmriNo = pickings[i].SourceDocNo,
                            Client = pickings[i].EntityName,
                            DocNo = pickings[i].DocNo,
                            Address1 = adres1,
                            Address2 = adres2,
                            Address3 = adres3,
                            Town = town,
                            City = city,
                            Country = country,
                            IsProcess = IsProcess,
                            PackageCount = packageCount,
                            IsActive = _IsActive,
                            SevkEmriId = pickings[i].SourceMId,
                            EntityId = pickings[i].EntityId,
                            WhouseId = pickings[i].WhouseId,
                            ShippingEntityId = SEntityId,
                            ShippingEntityCode = SEntityCode,
                            ShippingEntityName = SEntityName
                * */

                orderList.add(referralOrder);
            }
        }
        return orderList;
    }
}
