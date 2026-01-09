package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.ironsource.b9;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.u5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1099u5 {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f23011a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Object f23012b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static boolean f23013c;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f23014d;

    /* renamed from: e  reason: collision with root package name */
    public static JSONObject f23015e;

    /* renamed from: f  reason: collision with root package name */
    public static JSONObject f23016f;

    public static final void a(JSONObject jSONObject) {
        synchronized (f23012b) {
            Objects.toString(f23016f);
            Objects.toString(jSONObject);
            f23016f = jSONObject;
            f23014d = true;
            Context d10 = Kb.d();
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d10, "unified_id_info_store");
                JSONObject jSONObject2 = f23016f;
                if (jSONObject2 == null) {
                    a10.a("publisher_provided_unified_id");
                } else {
                    C0865e6.a(a10, "publisher_provided_unified_id", String.valueOf(jSONObject2), false, 4, (Object) null);
                    xj.e0 e0Var = xj.e0.f54843a;
                }
            }
        }
    }

    public static final JSONObject b() {
        synchronized (f23011a) {
            if (f23013c) {
                return f23015e;
            }
            f23013c = true;
            Context d10 = Kb.d();
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d10, "unified_id_info_store");
                kotlin.jvm.internal.r.g("ufids", b9.h.W);
                String string = a10.f22432a.getString("ufids", null);
                if (string != null) {
                    try {
                        f23015e = new JSONObject(string);
                    } catch (JSONException unused) {
                    }
                    return f23015e;
                }
            }
            return null;
        }
    }

    public static final JSONObject a() {
        synchronized (f23012b) {
            if (f23014d) {
                Objects.toString(f23016f);
                return f23016f;
            }
            f23014d = true;
            Context d10 = Kb.d();
            String str = null;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d10, "unified_id_info_store");
                kotlin.jvm.internal.r.g("publisher_provided_unified_id", b9.h.W);
                str = a10.f22432a.getString("publisher_provided_unified_id", null);
            }
            try {
                f23016f = new JSONObject(str);
            } catch (NullPointerException | JSONException unused) {
            }
            Objects.toString(f23016f);
            return f23016f;
        }
    }

    public static final void b(JSONObject jSONObject) {
        synchronized (f23011a) {
            f23015e = jSONObject;
            f23013c = true;
            Context d10 = Kb.d();
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d10, "unified_id_info_store");
                JSONObject jSONObject2 = f23015e;
                if (jSONObject2 == null) {
                    a10.a("ufids");
                } else {
                    C0865e6.a(a10, "ufids", String.valueOf(jSONObject2), false, 4, (Object) null);
                }
                SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(d10).edit();
                JSONObject jSONObject3 = f23015e;
                if (jSONObject3 == null) {
                    edit.remove("InMobi_unifiedId");
                } else {
                    edit.putString("InMobi_unifiedId", String.valueOf(jSONObject3));
                }
                edit.apply();
            }
        }
    }
}
