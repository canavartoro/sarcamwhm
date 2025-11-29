package com.uyumsoft.sarcamwhm.models;

public class UserModel {

    private String Password;
    private String Username;
    private int UserId;
    private int BranchId;
    private String BranchCode;
    private String BranchDesc;
    private int CoId;
    private String CoCode;
    private String CoDesc;
    private int WhouseId;
    private String WhouseCode;
    private String WhouseDesc;
    private String appVersionNo;
    private String appVersionFtp;

    public  UserModel() {
    }
    public  UserModel(String password, String username) {
        this.setPassword(password);
        this.setUsername(username);
    }

    public static MobileToken toToken(UserModel model) {
        MobileToken token = new MobileToken();
        token.setPassword(model.getPassword());
        token.setUsername(model.getUsername());
        token.setUserId(model.getUserId());
        token.setBranchId(model.getBranchId());
        token.setBranchCode(model.getBranchCode());
        token.setBranchDesc(model.getBranchDesc());
        token.setCoId(model.getCoId());
        token.setCoCode(model.getCoCode());
        token.setCoDesc(model.getCoDesc());
        token.setWhouseId(model.getWhouseId());
        token.setWhouseCode(model.getWhouseCode());
        token.setWhouseDesc(model.getWhouseDesc());
        token.setAppVersionFtp(model.getAppVersionFtp());
        token.setAppVersionNo(model.getAppVersionNo());
        return  token;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public int getUserId() {
        return UserId;
    }

    public void setUserId(int userId) {
        UserId = userId;
    }

    public int getBranchId() {
        return BranchId;
    }

    public void setBranchId(int branchId) {
        BranchId = branchId;
    }

    public String getBranchCode() {
        return BranchCode;
    }

    public void setBranchCode(String branchCode) {
        BranchCode = branchCode;
    }

    public String getBranchDesc() {
        return BranchDesc;
    }

    public void setBranchDesc(String branchDesc) {
        BranchDesc = branchDesc;
    }

    public int getCoId() {
        return CoId;
    }

    public void setCoId(int coId) {
        CoId = coId;
    }

    public String getCoCode() {
        return CoCode;
    }

    public void setCoCode(String coCode) {
        CoCode = coCode;
    }

    public String getCoDesc() {
        return CoDesc;
    }

    public void setCoDesc(String coDesc) {
        CoDesc = coDesc;
    }

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int whouseId) {
        WhouseId = whouseId;
    }

    public String getWhouseCode() {
        return WhouseCode;
    }

    public void setWhouseCode(String whouseCode) {
        WhouseCode = whouseCode;
    }

    public String getWhouseDesc() {
        return WhouseDesc;
    }

    public void setWhouseDesc(String whouseDesc) {
        WhouseDesc = whouseDesc;
    }

    public String getAppVersionNo() {
        return appVersionNo;
    }

    public void setAppVersionNo(String appVersionNo) {
        this.appVersionNo = appVersionNo;
    }

    public String getAppVersionFtp() {
        return appVersionFtp;
    }

    public void setAppVersionFtp(String appVersionFtp) {
        this.appVersionFtp = appVersionFtp;
    }
}
