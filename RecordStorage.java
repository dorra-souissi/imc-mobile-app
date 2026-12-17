package com.example.imcapp;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONException;
import java.util.ArrayList;

public class RecordStorage {
    private static final String PREF = "imc_storage", KEY = "records";
    public static ArrayList<ImcRecord> getAll(Context c) {
        ArrayList<ImcRecord> list = new ArrayList<>();
        String raw = c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY, "[]");
        try {
            JSONArray a = new JSONArray(raw);
            for (int i=0; i<a.length(); i++) list.add(ImcRecord.fromJson(a.getJSONObject(i)));
        } catch (JSONException e) { e.printStackTrace(); }
        return list;
    }
    public static void add(Context c, ImcRecord r) {
        ArrayList<ImcRecord> list = getAll(c); list.add(r); save(c, list);
    }
    public static void delete(Context c, int position) {
        ArrayList<ImcRecord> list = getAll(c);
        if (position >= 0 && position < list.size()) { list.remove(position); save(c, list); }
    }
    private static void save(Context c, ArrayList<ImcRecord> list) {
        JSONArray a = new JSONArray();
        try { for (ImcRecord r : list) a.put(r.toJson()); }
        catch (JSONException e) { e.printStackTrace(); }
        SharedPreferences p = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        p.edit().putString(KEY, a.toString()).apply();
    }
}
