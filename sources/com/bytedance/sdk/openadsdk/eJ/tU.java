package com.bytedance.sdk.openadsdk.eJ;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private SharedPreferences Ry;
    private final Context tU;
    private final String zJ;

    public tU(Context context, String str) {
        this.tU = context;
        this.zJ = str;
    }

    private SharedPreferences tU() {
        Context context;
        SharedPreferences sharedPreferences = this.Ry;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (TextUtils.isEmpty(this.zJ) || (context = this.tU) == null) {
            return null;
        }
        try {
            this.Ry = context.getSharedPreferences(this.zJ, 0);
        } catch (Throwable th2) {
            Log.e("SPUnit", th2.getMessage());
        }
        return this.Ry;
    }

    public void Ry(JSONObject jSONObject) {
        try {
            SharedPreferences tU = tU();
            if (tU != null) {
                SharedPreferences.Editor edit = tU.edit();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.isEmpty(next)) {
                        Object obj = jSONObject.get(next);
                        if (obj instanceof Integer) {
                            edit.putInt(next, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            edit.putLong(next, ((Long) obj).longValue());
                        } else if (obj instanceof String) {
                            edit.putString(next, (String) obj);
                        } else if (obj instanceof Boolean) {
                            edit.putBoolean(next, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Float) {
                            edit.putFloat(next, ((Float) obj).floatValue());
                        } else if (obj instanceof Double) {
                            edit.putFloat(next, Double.valueOf(((Double) obj).doubleValue()).floatValue());
                        }
                    }
                }
                edit.apply();
            }
        } catch (Throwable th2) {
            Log.e("SPUnit", th2.getMessage());
        }
    }

    public long tU(String str, long j10) {
        try {
            SharedPreferences tU = tU();
            if (tU != null && tU.contains(str)) {
                return tU.getLong(str, j10);
            }
            return j10;
        } catch (Throwable th2) {
            Log.i("SPUnit", this.zJ + th2.getMessage());
            return j10;
        }
    }

    public void Ry(String str, long j10) {
        try {
            SharedPreferences tU = tU();
            if (tU != null) {
                SharedPreferences.Editor edit = tU.edit();
                edit.putLong(str, j10);
                edit.apply();
            }
        } catch (Throwable th2) {
            Log.e("SPUnit", th2.getMessage());
        }
    }

    public int Ry(String str, int i10) {
        try {
            SharedPreferences tU = tU();
            if (tU != null && tU.contains(str)) {
                return tU.getInt(str, i10);
            }
            return i10;
        } catch (Throwable th2) {
            Log.i("SPUnit", this.zJ + th2.getMessage());
            return i10;
        }
    }

    public String Ry(String str, String str2) {
        try {
            SharedPreferences tU = tU();
            if (tU != null && tU.contains(str)) {
                return tU.getString(str, str2);
            }
            return str2;
        } catch (Throwable th2) {
            Log.i("SPUnit", this.zJ + th2.getMessage());
            return str2;
        }
    }

    public boolean Ry(String str, boolean z10) {
        try {
            SharedPreferences tU = tU();
            if (tU != null && tU.contains(str)) {
                return tU.getBoolean(str, z10);
            }
            return z10;
        } catch (Throwable th2) {
            Log.i("SPUnit", this.zJ + th2.getMessage());
            return z10;
        }
    }

    public void Ry() {
        SharedPreferences tU = tU();
        if (tU != null) {
            SharedPreferences.Editor edit = tU.edit();
            edit.clear();
            edit.commit();
        }
    }
}
