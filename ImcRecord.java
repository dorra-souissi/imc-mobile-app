package com.example.imcapp;

import org.json.JSONException;
import org.json.JSONObject;

public class ImcRecord {
    public String name, photoUri, date;
    public float height, weight, bmi;

    public ImcRecord(String name, String photoUri, float height, float weight, float bmi, String date) {
        this.name = name; this.photoUri = photoUri; this.height = height;
        this.weight = weight; this.bmi = bmi; this.date = date;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("name", name); o.put("photoUri", photoUri); o.put("height", height);
        o.put("weight", weight); o.put("bmi", bmi); o.put("date", date);
        return o;
    }

    public static ImcRecord fromJson(JSONObject o) throws JSONException {
        return new ImcRecord(o.optString("name"), o.optString("photoUri"),
                (float)o.optDouble("height"), (float)o.optDouble("weight"),
                (float)o.optDouble("bmi"), o.optString("date"));
    }
}
