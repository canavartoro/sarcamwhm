package com.uyumsoft.sarcamwhm.helper;

import android.os.AsyncTask;
import android.util.Log;

import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.OnRequestEventListener;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

import org.ksoap2.serialization.PropertyInfo;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class QueryHelper<T> {

    MainHelper mainHelper;
    GsonBuilder gson = new GsonBuilder();
    OnCustomQueryEventListener<T> eventListener;
    OnRequestEventListener<T> requestListener;

    public QueryHelper(OnCustomQueryEventListener<T> eventListener, MainHelper mainHelper) {
        this.eventListener = eventListener;
        this.mainHelper = mainHelper;
    }

    public QueryHelper(OnRequestEventListener<T> requestEventListener, MainHelper mainHelper) {
        this.requestListener = requestEventListener;
        this.mainHelper = mainHelper;
    }

    public void getList(final String methodName, final List<PropertyInfo> piList, final Type typeOfT) {
        AsyncTask<Void, Void, ServiceResultModel<ArrayList<T>>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<ArrayList<T>>>() {
            @Override
            protected ServiceResultModel<ArrayList<T>> doInBackground(Void... params) {
                ServiceResultModel<ArrayList<T>> serviceResult = new ServiceResultModel<ArrayList<T>>();
                serviceResult.Result = new ArrayList<T>();
                try {
                    mainHelper.METHOD_NAME = methodName;
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    gson.setDateFormat("yyyy-MM-dd");
                    ServiceResultModel<ArrayList<T>> tmpModel = new ServiceResultModel<ArrayList<T>>();
                    tmpModel = gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        serviceResult.ErrorMessage = tmpModel.ErrorMessage;
                        for (int i = 0; i < tmpModel.Result.size(); i++) {
                            String json = gson.create().toJson(tmpModel.Result.get(i));
                            T modelItem = gson.create().fromJson(json, typeOfT);
                            serviceResult.Result.add(modelItem);
                        }
                    } else {
                        serviceResult.Success = false;
                        serviceResult.ErrorMessage = tmpModel.ErrorMessage;
                    }

                } catch (Exception ex) {
                    serviceResult.Success = false;
                    serviceResult.ErrorMessage = ex.getMessage();
                    Log.e("so", ex.getMessage());
                }
                return serviceResult;
            }

            @Override
            protected void onPostExecute(ServiceResultModel<ArrayList<T>> result) {
                try {
                    eventListener.generateListResult(result);
                } catch (Exception ex) {
                    ServiceResultModel<ArrayList<T>> serviceResult = new ServiceResultModel<ArrayList<T>>();
                    serviceResult.Success = false;
                    serviceResult.ErrorMessage = ex.getMessage();
                    eventListener.generateListResult(serviceResult);
                }
            }
        };
        asyncTask.execute();
    }

    public void executeRequest(final String methodName, final List<PropertyInfo> piList, final Type type) {

        AsyncTask<Void, Void, ServiceResultModel<T>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<T>>() {
            @Override
            protected ServiceResultModel<T> doInBackground(Void... params) {
                ServiceResultModel<T> serviceResult = new ServiceResultModel<T>();

                try {
                    mainHelper.METHOD_NAME = methodName;
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    gson.setDateFormat("dd.MM.yyyy");

                    serviceResult = gson.create().fromJson(result, type);

                } catch (Exception ex) {
                    serviceResult = new ServiceResultModel<T>();
                    serviceResult.Success = false;
                    serviceResult.ErrorMessage = ex.getMessage();
                    Log.e("so", ex.getMessage());
                }
                return serviceResult;
            }

            @Override
            protected void onPostExecute(ServiceResultModel<T> result) {
                try {
                    requestListener.onResult(result);
                } catch (Exception ex) {
                    ServiceResultModel<T> serviceResult = new ServiceResultModel<T>();
                    serviceResult.Success = false;
                    serviceResult.ErrorMessage = ex.getMessage();
                    requestListener.onResult(serviceResult);
                }
            }
        };
        asyncTask.execute();
    }

}
