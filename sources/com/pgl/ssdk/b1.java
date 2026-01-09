package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.ge;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class b1 {

    /* renamed from: a  reason: collision with root package name */
    public static int f40455a = 504;

    /* renamed from: b  reason: collision with root package name */
    public static String f40456b = null;

    /* renamed from: c  reason: collision with root package name */
    public static String f40457c = "";

    /* renamed from: d  reason: collision with root package name */
    static boolean f40458d;

    /* renamed from: e  reason: collision with root package name */
    private static long f40459e;

    /* renamed from: f  reason: collision with root package name */
    private static Context f40460f;

    public static void a(Context context, String str) {
        a(context, str, null);
    }

    public static synchronized String b() {
        String str;
        synchronized (b1.class) {
            if (TextUtils.isEmpty(f40457c)) {
                f40457c = (String) com.pgl.ssdk.ces.a.meta(303, f40460f, null);
            }
            str = f40457c;
        }
        return str;
    }

    public static void c() {
        Context context = f40460f;
        if (context != null) {
            f40455a = 102;
            o0.b(new c1(context, null));
            com.pgl.ssdk.ces.b.h().a();
            x.a();
        }
    }

    public static void a(Context context, String str, d1 d1Var) {
        if (f40460f == null) {
            f40460f = context;
        }
        int i10 = f40455a;
        if (i10 == 102 || i10 == 202 || i10 == 200) {
            return;
        }
        f40459e = System.currentTimeMillis();
        f40458d = false;
        f40456b = str;
        f40455a = 102;
        o0.b(new c1(context, d1Var));
    }

    public static synchronized Object a(byte[] bArr) {
        synchronized (b1.class) {
            if (bArr != null) {
                return com.pgl.ssdk.ces.a.meta(302, f40460f, bArr);
            }
            return null;
        }
    }

    public static String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ge.E, "Android");
            jSONObject.put("version", "6.5.0.0.overseas-rc.1");
            String str = f40457c;
            if (str != null && str.length() > 0) {
                jSONObject.put("token_id", f40457c);
            } else {
                jSONObject.put("token_id", b());
            }
            jSONObject.put("code", f40455a);
            return Base64.encodeToString(jSONObject.toString().getBytes(), 2);
        } catch (Throwable unused) {
            r0.a("getGrilock Error");
            return "";
        }
    }
}
