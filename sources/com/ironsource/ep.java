package com.ironsource;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ep {

    /* renamed from: a  reason: collision with root package name */
    public static final String f24210a = "com.google.market";

    /* renamed from: b  reason: collision with root package name */
    public static final String f24211b = "com.android.vending";

    /* renamed from: c  reason: collision with root package name */
    public static final String f24212c = "isInstalled";

    /* renamed from: d  reason: collision with root package name */
    private static final String f24213d = "ep";

    /* renamed from: e  reason: collision with root package name */
    private static final ArrayList<String> f24214e = new a();

    /* loaded from: classes4.dex */
    class a extends ArrayList<String> {
        a() {
            add(ep.f24210a);
            add("com.android.vending");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b extends JSONObject {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f24215a;

        b(boolean z10) {
            this.f24215a = z10;
            put("isInstalled", z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public enum c {
        GOOGLE_PLAY(2, new String[]{"com.android.vending"}),
        GOOGLE_MARKET(4, new String[]{ep.f24210a}),
        SAMSUNG(5, new String[]{"com.sec.android.app.samsungapps"}),
        AMAZON(6, new String[]{"com.amazon.venezia"}),
        HUAWEI(7, new String[]{"com.huawei.appmarket"});
        

        /* renamed from: h  reason: collision with root package name */
        private static final Map<String, c> f24221h = new HashMap();

        /* renamed from: a  reason: collision with root package name */
        private final int f24223a;

        /* renamed from: b  reason: collision with root package name */
        private final String[] f24224b;

        static {
            c[] values;
            for (c cVar : values()) {
                for (String str : cVar.d()) {
                    f24221h.put(str, cVar);
                }
            }
        }

        c(int i10, String[] strArr) {
            this.f24223a = i10;
            this.f24224b = strArr;
        }

        static /* synthetic */ ArrayList a() {
            return b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int c() {
            return this.f24223a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String[] d() {
            return this.f24224b;
        }

        private static ArrayList<String> b() {
            return new ArrayList<>(f24221h.keySet());
        }
    }

    private static JSONObject a(Context context) {
        return a(context, f24214e);
    }

    private static ArrayList<String> b(Context context) {
        List<ApplicationInfo> o10 = nm.S().f().o(context);
        ArrayList<String> arrayList = new ArrayList<>();
        for (ApplicationInfo applicationInfo : o10) {
            if (applicationInfo != null) {
                arrayList.add(applicationInfo.packageName.toLowerCase(Locale.getDefault()));
            }
        }
        return arrayList;
    }

    public static Integer c(Context context) {
        JSONObject a10 = a(context, c.a());
        int i10 = 0;
        for (c cVar : c.values()) {
            String[] d10 = cVar.d();
            int length = d10.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                JSONObject optJSONObject = a10.optJSONObject(d10[i11]);
                if (optJSONObject != null && optJSONObject.optBoolean("isInstalled")) {
                    i10 = (int) (i10 + Math.pow(2.0d, cVar.c() - 1));
                    break;
                }
                i11++;
            }
        }
        return Integer.valueOf(i10);
    }

    public static boolean d(Context context) {
        JSONObject a10 = a(context);
        Iterator<String> keys = a10.keys();
        while (keys.hasNext()) {
            JSONObject optJSONObject = a10.optJSONObject(keys.next());
            if (optJSONObject != null && optJSONObject.optBoolean("isInstalled")) {
                return true;
            }
        }
        return false;
    }

    private static JSONObject a(Context context, ArrayList<String> arrayList) {
        JSONObject jSONObject = new JSONObject();
        try {
            ArrayList<String> b10 = b(context);
            Iterator<String> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                jSONObject.put(next, a(b10.contains(next.trim().toLowerCase(Locale.getDefault()))));
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            Log.d(f24213d, "Error while extracting packages installation data");
        }
        return jSONObject;
    }

    private static JSONObject a(boolean z10) {
        return new b(z10);
    }
}
