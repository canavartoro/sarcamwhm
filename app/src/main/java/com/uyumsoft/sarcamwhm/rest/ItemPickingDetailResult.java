package com.uyumsoft.sarcamwhm.rest;

public class ItemPickingDetailResult {

    public ItemPickingDetailResult() {
    }

    private int PickingDetailId = 0;
    private int PacketTraDId = 0;
    private int PackageDId = 0;

    public int getPickingDetailId() {
        return PickingDetailId;
    }

    public void setPickingDetailId(int i) {
        PickingDetailId = i;
    }

    public int getPacketTraDId() {
        return PacketTraDId;
    }

    public void setPacketTraDId(int i) {
        PacketTraDId = i;
    }

    public int getPackageDId() {
        return PackageDId;
    }

    public void setPackageDId(int i) {
        PackageDId = i;
    }
}
