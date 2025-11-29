package com.notbytes.barcode_reader;

import android.util.SparseArray;

import com.google.android.gms.vision.barcode.Barcode;

import java.util.List;

public interface BarcodeGraphicTrackerListener {

    void onScanned(Barcode barcode);

    void onScannedMultiple(List<Barcode> barcodes);

    void onBitmapScanned(SparseArray<Barcode> sparseArray);

    void onScanError(String errorMessage);
}
