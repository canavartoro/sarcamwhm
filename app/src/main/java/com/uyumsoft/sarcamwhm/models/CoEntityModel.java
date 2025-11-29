
package com.uyumsoft.sarcamwhm.models;

import java.io.Serializable;

public class CoEntityModel implements Serializable {

    public int EntityId;
    public String EntityCode;
    public String EntityName;
    public String GroupCode1;
    public String GroupName1;
    public String GroupCode2;
    public String GroupName2;
    public String GroupCode3;
    public String GroupName3;
    public String Address1;
    public String Address2;
    public String Address3;
    public String Tel1;
    public String Tel2;
    public String TownName;
    public String CityName;

    public CoEntityModel(int entityId, String entityCode, String entityName, String groupCode1, String groupName1, String groupCode2, String groupName2, String groupCode3, String groupName3, String address1, String address2, String address3, String tel1, String tel2, String townName, String cityName) {
        EntityId = entityId;
        EntityCode = entityCode;
        EntityName = entityName;
        GroupCode1 = groupCode1;
        GroupName1 = groupName1;
        GroupCode2 = groupCode2;
        GroupName2 = groupName2;
        GroupCode3 = groupCode3;
        GroupName3 = groupName3;
        Address1 = address1;
        Address2 = address2;
        Address3 = address3;
        Tel1 = tel1;
        Tel2 = tel2;
        TownName = townName;
        CityName = cityName;
    }

    public int getEntityId() {
        return EntityId;
    }

    public void setEntityId(int i) {
        EntityId = i;
    }

    public String getEntityCode() {
        return EntityCode;
    }

    public void setEntityCode(String s) {
        EntityCode = s;
    }

    public String getEntityName() {
        return EntityName;
    }

    public void setEntityName(String s) {
        EntityName = s;
    }

    public String getGroupCode1() {
        return GroupCode1;
    }

    public void setGroupCode1(String s) {
        GroupCode1 = s;
    }

    public String getGroupName1() {
        return GroupName1;
    }

    public void setGroupName1(String s) {
        GroupName1 = s;
    }

    public String getGroupCode2() {
        return GroupCode2;
    }

    public void setGroupCode2(String s) {
        GroupCode2 = s;
    }

    public String getGroupName2() {
        return GroupName2;
    }

    public void setGroupName2(String s) {
        GroupName2 = s;
    }

    public String getGroupCode3() {
        return GroupCode3;
    }

    public void setGroupCode3(String s) {
        GroupCode3 = s;
    }

    public String getGroupName3() {
        return GroupName3;
    }

    public void setGroupName3(String s) {
        GroupName3 = s;
    }

    public String getAddress1() {
        return Address1;
    }

    public void setAddress1(String s) {
        Address1 = s;
    }

    public String getAddress2() {
        return Address2;
    }

    public void setAddress2(String s) {
        Address2 = s;
    }

    public String getAddress3() {
        return Address3;
    }

    public void setAddress3(String s) {
        Address3 = s;
    }

    public String getTel1() {
        return Tel1;
    }

    public void setTel1(String s) {
        Tel1 = s;
    }

    public String getTel2() {
        return Tel2;
    }

    public void setTel2(String s) {
        Tel2 = s;
    }

    public String getTownName() {
        return TownName;
    }

    public void setTownName(String s) {
        TownName = s;
    }

    public String getCityName() {
        return CityName;
    }

    public void setCityName(String s) {
        CityName = s;
    }
}

