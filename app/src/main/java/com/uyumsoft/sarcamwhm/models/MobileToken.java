package com.uyumsoft.sarcamwhm.models;

public class MobileToken {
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

    public MobileToken() {
    }

    public MobileToken(int userId, String username, String password, String appVersionNo, String appVersionFtp, int branchId, String branchCode, int wid, String whouseCode) {
        setUserId(userId);
        setUsername(username);
        setPassword(password);
        this.setAppVersionNo(appVersionNo);
        this.setAppVersionFtp(appVersionFtp);
        setBranchId(branchId);
        setBranchCode(branchCode);
        setWhouseId(wid);
        setWhouseCode(whouseCode);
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

    public void setWhouseId(int wid) {
        WhouseId = wid;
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
