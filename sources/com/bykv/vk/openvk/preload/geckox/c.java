package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxRepresentation;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.a.a.a;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.microsoft.identity.client.internal.MsalUtils;
import java.io.File;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
/* compiled from: GeckoHubUtil.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static File f10449a;

    /* renamed from: b  reason: collision with root package name */
    private static Context f10450b;

    /* renamed from: c  reason: collision with root package name */
    private static String f10451c;

    /* renamed from: g  reason: collision with root package name */
    private static final Set<String> f10452g = new HashSet(Arrays.asList("js", "css", "html", "ico", "jpeg", BoxRepresentation.TYPE_JPG, BoxRepresentation.TYPE_PNG, "gif", "woff", "svg", "ttf", "woff2", "webp", "otf", "sfnt"));

    /* renamed from: d  reason: collision with root package name */
    private Map.Entry<String, JSONObject> f10453d;

    /* renamed from: e  reason: collision with root package name */
    private Map.Entry<String, JSONObject> f10454e;

    /* renamed from: f  reason: collision with root package name */
    private INetWork f10455f;

    /* compiled from: GeckoHubUtil.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static c f10456a = new c((byte) 0);
    }

    /* synthetic */ c(byte b10) {
        this();
    }

    public static c a(Context context) {
        f10450b = context;
        if (f10449a == null) {
            f10449a = new File(f10450b.getCacheDir() + File.separator + "gecko");
        }
        return a.f10456a;
    }

    private static String b(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(MsalUtils.QUERY_STRING_SYMBOL);
        return indexOf == -1 ? str : str.substring(0, indexOf);
    }

    private void c(String str) {
        try {
            if (this.f10455f != null && !TextUtils.isEmpty(str)) {
                this.f10455f.syncDoGet(str);
            }
        } catch (Throwable unused) {
        }
    }

    private c() {
    }

    public static com.bykv.vk.openvk.preload.falconx.loader.a b() {
        try {
            return new com.bykv.vk.openvk.preload.falconx.loader.a(f10450b, "cca47107bfcbdb211d88f3385aeede40", f10449a);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static c a() {
        return a.f10456a;
    }

    public static void a(String str) {
        f10451c = str;
    }

    public final void a(String str, IStatisticMonitor iStatisticMonitor, Set<String> set, INetWork iNetWork) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b bVar = new b(new b.a(f10450b).b("cca47107bfcbdb211d88f3385aeede40").a("cca47107bfcbdb211d88f3385aeede40").b().b(str).a("9999999.0.0").a(new a.C0167a().a().a(com.bykv.vk.openvk.preload.geckox.a.a.b.f10399b).b()).a(f10449a).a().c(f10451c).a(iStatisticMonitor).a(iNetWork), (byte) 0);
        this.f10455f = iNetWork;
        com.bykv.vk.openvk.preload.geckox.a a10 = com.bykv.vk.openvk.preload.geckox.a.a(bVar);
        HashMap hashMap = new HashMap();
        LinkedList linkedList = new LinkedList();
        for (String str2 : set) {
            linkedList.add(new CheckRequestBodyModel.TargetChannel(str2));
        }
        hashMap.put("cca47107bfcbdb211d88f3385aeede40", linkedList);
        a10.a(hashMap);
    }

    private JSONObject a(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                Map.Entry<String, JSONObject> entry = this.f10453d;
                if (entry == null || !str.equals(entry.getKey())) {
                    com.bykv.vk.openvk.preload.falconx.loader.a aVar = new com.bykv.vk.openvk.preload.falconx.loader.a(f10450b, "cca47107bfcbdb211d88f3385aeede40", f10449a);
                    String a10 = com.bykv.vk.openvk.preload.geckox.utils.b.a(aVar.getInputStream(str + "/manifest.json"));
                    if (TextUtils.isEmpty(a10)) {
                        return null;
                    }
                    this.f10453d = new AbstractMap.SimpleEntry(str, new JSONObject(a10));
                }
                Map.Entry<String, JSONObject> entry2 = this.f10454e;
                if (entry2 == null || !str.equals(entry2.getKey())) {
                    com.bykv.vk.openvk.preload.falconx.loader.a aVar2 = new com.bykv.vk.openvk.preload.falconx.loader.a(f10450b, "cca47107bfcbdb211d88f3385aeede40", f10449a);
                    String a11 = com.bykv.vk.openvk.preload.geckox.utils.b.a(aVar2.getInputStream(str + "/md5_url_map.json"));
                    if (TextUtils.isEmpty(a11)) {
                        return null;
                    }
                    this.f10454e = new AbstractMap.SimpleEntry(str, new JSONObject(a11));
                }
                JSONObject value = this.f10453d.getValue();
                JSONObject value2 = this.f10454e.getValue();
                String a12 = a(str2, value2);
                if (value.has(a12)) {
                    JSONObject jSONObject = value.getJSONObject(a12);
                    a(value, a12, str2);
                    return jSONObject;
                }
                String b10 = b(str2);
                if (b10 == null) {
                    return null;
                }
                String a13 = a(b10, value2);
                if (value.has(a13)) {
                    JSONObject jSONObject2 = value.getJSONObject(a13);
                    a(value, a13, str2);
                    return jSONObject2;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static String a(String str, JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject(str).getString("md5");
        } catch (Throwable unused) {
            return "";
        }
    }

    private void a(JSONObject jSONObject, String str, String str2) {
        try {
            if ("once".equals(jSONObject.getJSONObject(str).optJSONObject("cacheStrategy").optString("hitStrategy"))) {
                jSONObject.remove(str);
                c(str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(ILoader iLoader) {
        if (iLoader != null) {
            try {
                iLoader.release();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006e, code lost:
        return new com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel(1, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel a(com.bykv.vk.openvk.preload.falconx.loader.ILoader r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.c.a(com.bykv.vk.openvk.preload.falconx.loader.ILoader, java.lang.String, java.lang.String):com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel");
    }

    public static int a(ILoader iLoader, String str) {
        if (iLoader == null || str == null) {
            return 0;
        }
        try {
            com.bykv.vk.openvk.preload.falconx.loader.a aVar = new com.bykv.vk.openvk.preload.falconx.loader.a(f10450b, "cca47107bfcbdb211d88f3385aeede40", f10449a);
            return aVar.a(str + File.separator);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
