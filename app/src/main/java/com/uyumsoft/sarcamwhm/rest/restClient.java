package com.uyumsoft.sarcamwhm.rest;

import android.os.StrictMode;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.helper.URLStatic;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class restClient {

    private Gson gson = null;
    private Type jsonType = null;

    public final String ISO_FORMAT = "yyyy-MM-dd'T'HH:mm:ssZ";
    public final String DATE_FORMAT = "yyyy-MM-dd";
    private String errorMessage = null;

    public String getErrorMessage() {
        return errorMessage;
    }

    private static restClient instance = new restClient();

    public static restClient getInstance() {
        return instance;
    }

    public Gson getGson() {
        if (gson == null) {
            gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
//            gson = new GsonBuilder().setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").create();
        }
        return gson;
    }

    private OkHttpClient createHttpClient() {
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(100, TimeUnit.SECONDS)
                .writeTimeout(50, TimeUnit.SECONDS)
                .readTimeout(100, TimeUnit.SECONDS)
                .build();
        return client;
    }

    private Request createRequest(restParam param) {
        HttpUrl.Builder urlBuilder = HttpUrl.parse(URLStatic.getURL() + "/api.ashx").newBuilder();
        urlBuilder.addQueryParameter("action", param.getAction());

        String url = urlBuilder.build().toString();

        RequestBody formBody = RequestBody.create(
                MediaType.parse("application/json"), getGson().toJson(param));

        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(5, TimeUnit.MINUTES)
                .writeTimeout(50, TimeUnit.SECONDS)
                .readTimeout(5, TimeUnit.MINUTES)
                .build();

        Request request = new Request.Builder()
                .addHeader("Accept", "application/json")
                .addHeader("Content-type", "application/json")
                .addHeader("cache-control", "no-cache")
                .addHeader("Accept-Encoding", "gzip")
                .addHeader("Connection", "keep-alive")
                .post(formBody)
                .url(url)
                .build();

        return request;
    }

    public Object call(restParam param, final Class<?> clas) {
        try {
            OkHttpClient client = createHttpClient();
            Request request = createRequest(param);
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
            Response response = client.newCall(request).execute();
            if (response != null) {
                if (response.isSuccessful()) {
                    String responseBodyString = null;
                    try {
                        //Type jsonType = new TypeToken<JsonResult<PackageTempAddItemResult>>(){}.getType();
                        //Type jsonType = TypeToken.get(clas).getType();
                        Type jsonType = TypeToken.getParameterized(JsonResult.class, clas).getType();
                        responseBodyString = response.body().string();
                        Object jsonresult = getGson().fromJson(responseBodyString, jsonType);
                        return jsonresult;
                    } catch (Exception exception) {
                        exception.printStackTrace();
                        try {//sunucu tarafinda hataya dusunce serilize hatasi aliyoruz
                            if (responseBodyString != null) {
                                Type jsType = TypeToken.getParameterized(JsonResult.class, String.class).getType();
                                Object jsresult = getGson().fromJson(responseBodyString, jsType);
                                if (jsresult != null) {
                                    return jsresult;
                                }
                            }
                        } catch (Exception e) {
                            errorMessage = e.getMessage();
                            e.printStackTrace();
                            return null;
                        }
                        errorMessage = exception.getMessage().toString();
                        exception.printStackTrace();
                        return null;
                    }
                }
                else {
                    errorMessage = response.message();
                    return null;
                }
            }
        } catch (Exception exc) {
            errorMessage = exc.getMessage().toString();
            exc.printStackTrace();
            return null;
        }
        return null;
    }

    public void execute(restParam param, final RestCallback callback, final Class<?> clas) {

        OkHttpClient client = createHttpClient();

        Request request = createRequest(param);

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onFailure(e);
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String responseBodyString = null;
                    try {
                        //Type jsonType = new TypeToken<JsonResult<PackageTempAddItemResult>>(){}.getType();
                        //Type jsonType = TypeToken.get(clas).getType();
                        Type jsonType = TypeToken.getParameterized(JsonResult.class, clas).getType();
                        responseBodyString = response.body().string();
                        Object jsonresult = getGson().fromJson(responseBodyString, jsonType);
                        callback.onResponse(jsonresult);
                    } catch (Exception exception) {
                        exception.printStackTrace();
                        try {//sunucu tarafinda hataya dusunce serilize hatasi aliyoruz
                            if (responseBodyString != null) {
                                Type jsType = TypeToken.getParameterized(JsonResult.class, String.class).getType();
                                Object jsresult = getGson().fromJson(responseBodyString, jsType);
                                if (jsresult != null) {
                                    callback.onResponse(jsresult);
                                    return;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        callback.onFailure(exception);
                    }
                } else {
                    callback.onFailure(new Exception(response.message()));
                }
            }
        });
    }

    public void execute(restParam param, final RestCallback callback, final Type jsonType) {

        OkHttpClient client = createHttpClient();

        Request request = createRequest(param);

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onFailure(e);
            }

            @Override
            public synchronized void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String responseBodyString = null;
                    try {
                        responseBodyString = response.body().string();
                        System.out.println(responseBodyString);
                        Object jsonresult = getGson().fromJson(responseBodyString, jsonType);
                        callback.onResponse(jsonresult);
                    } catch (Exception exception) {
                        exception.printStackTrace();
                        try {//sunucu tarafinda hataya dusunce serilize hatasi aliyoruz
                            if (responseBodyString != null) {
                                Type jsType = TypeToken.getParameterized(JsonResult.class, String.class).getType();
                                Object jsresult = getGson().fromJson(responseBodyString, jsType);
                                if (jsresult != null) {
                                    callback.onResponse(jsresult);
                                    return;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        callback.onFailure(exception);
                    }
                } else {
                    callback.onFailure(new Exception(response.message()));
                }
            }
        });
    }
}
