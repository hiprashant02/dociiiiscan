package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ironsource.b9;
import com.ironsource.da;
import com.ironsource.fh;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class jk {

    /* renamed from: b  reason: collision with root package name */
    private static final String f24948b = "jk";

    /* renamed from: c  reason: collision with root package name */
    private static final String f24949c = "supersonic_shared_preferen";

    /* renamed from: d  reason: collision with root package name */
    private static final String f24950d = "version";

    /* renamed from: e  reason: collision with root package name */
    private static final String f24951e = "back_button_state";

    /* renamed from: f  reason: collision with root package name */
    private static final String f24952f = "search_keys";

    /* renamed from: g  reason: collision with root package name */
    private static final String f24953g = "^\\d+_\\d+$";

    /* renamed from: h  reason: collision with root package name */
    private static jk f24954h;

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f24955a;

    private jk(Context context) {
        this.f24955a = context.getSharedPreferences("supersonic_shared_preferen", 0);
    }

    public static synchronized jk a(Context context) {
        jk jkVar;
        synchronized (jk.class) {
            if (f24954h == null) {
                f24954h = new jk(context);
            }
            jkVar = f24954h;
        }
        return jkVar;
    }

    public static synchronized jk e() {
        jk jkVar;
        synchronized (jk.class) {
            jkVar = f24954h;
        }
        return jkVar;
    }

    public fh.a b() {
        int parseInt = Integer.parseInt(this.f24955a.getString(f24951e, "2"));
        return parseInt == 0 ? fh.a.None : parseInt == 1 ? fh.a.Device : parseInt == 2 ? fh.a.Controller : fh.a.Controller;
    }

    public String c() {
        return this.f24955a.getString(f24950d, "-1");
    }

    public List<String> d() {
        String string = this.f24955a.getString(f24952f, null);
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            gr grVar = new gr(string);
            if (grVar.a(b9.h.R)) {
                try {
                    arrayList.addAll(grVar.a((JSONArray) grVar.b(b9.h.R)));
                } catch (JSONException e10) {
                    o9.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }
        return arrayList;
    }

    private boolean b(String str) {
        return str.matches(f24953g);
    }

    public String a(String str) {
        String string = this.f24955a.getString(str, null);
        return string != null ? string : "{}";
    }

    public void c(String str) {
        SharedPreferences.Editor edit = this.f24955a.edit();
        edit.putString(f24951e, str);
        edit.apply();
    }

    public void d(String str) {
        if (c().equalsIgnoreCase(str)) {
            return;
        }
        SharedPreferences.Editor edit = this.f24955a.edit();
        edit.putString(f24950d, str);
        edit.apply();
    }

    public void e(String str) {
        SharedPreferences.Editor edit = this.f24955a.edit();
        edit.putString(f24952f, str);
        edit.apply();
    }

    public ArrayList<String> a() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = (String[]) this.f24955a.getAll().keySet().toArray(new String[0]);
        SharedPreferences.Editor edit = this.f24955a.edit();
        for (String str : strArr) {
            if (b(str)) {
                arrayList.add(str);
                edit.remove(str);
            }
        }
        edit.apply();
        return arrayList;
    }

    public void a(String str, String str2) {
        SharedPreferences.Editor edit = this.f24955a.edit();
        edit.putString(str, str2);
        edit.apply();
    }

    public boolean a(String str, String str2, String str3) {
        String string = this.f24955a.getString("ssaUserData", null);
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.isNull(str2)) {
                return false;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
            if (jSONObject2.isNull(str3)) {
                return false;
            }
            jSONObject2.getJSONObject(str3).put(da.a.f23979d, str);
            SharedPreferences.Editor edit = this.f24955a.edit();
            edit.putString("ssaUserData", jSONObject.toString());
            edit.apply();
            return true;
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return false;
        }
    }
}
