package com.uyumsoft.sarcamwhm.helper;

import android.content.Context;

import java.io.IOException;
import java.io.InputStream;

public class FileHelper {

    /*public Object DeSerilizeObj(String fileName, Context context) {

        try {
            Object obj = null;
            InputStream fis = context.openFileInput(fileName);
            ObjectInputStream ois = new ObjectInputStream(fis);
            obj = ois.readObject();
            ois.close();
            return obj;
        } catch (ClassNotFoundException c) {
            c.printStackTrace();
        } catch (IOException io) {
            io.printStackTrace();
        }
        return null;
    }*/

    /*public void SerilizeObj(Object obj, String fileName, Context context) {

        if (obj == null)
            return;

        try {
            FileOutputStream fOut = context.openFileOutput(fileName, Context.MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fOut);
            oos.writeObject(obj);
            oos.flush();
            oos.close();
        } catch (IOException io) {
            io.printStackTrace();
        }
    }*/

    public static String getDataFromAssets(Context context, String filename) {
        String data = null;
        try {
            InputStream inputStream = context.getAssets().open(filename);
            int size = inputStream.available();
            byte[] buffer = new byte[size];
            int read = inputStream.read(buffer);
            data = new String(buffer);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }
}
