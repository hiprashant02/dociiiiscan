package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class J {

    /* renamed from: a  reason: collision with root package name */
    public static final String f21585a = C0903h.class.getSimpleName();

    public static void a(C0903h ad2, JSONObject adJson, String str, long j10, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(adJson, "adJson");
        ad2.a();
        long optLong = adJson.optLong("expiry", TimeUnit.MILLISECONDS.toSeconds(j10));
        ad2.a(adJson, str, optLong <= 0 ? -1L : TimeUnit.SECONDS.toMillis(optLong));
        if (kotlin.jvm.internal.r.b("inmobiJson", ad2.u())) {
            try {
                JSONObject jSONObject = adJson.getJSONObject("pubContent");
                if (interfaceC0879f5 != null) {
                    String TAG = f21585a;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    String jSONObject2 = jSONObject.toString();
                    kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
                    ((C0894g5) interfaceC0879f5).a(TAG, jSONObject2);
                }
                if (jSONObject.isNull("rootContainer")) {
                    if (interfaceC0879f5 != null) {
                        String TAG2 = f21585a;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        ((C0894g5) interfaceC0879f5).b(TAG2, "Missing key (rootContainer) in the ad markup");
                        return;
                    }
                    return;
                }
                JSONObject jSONObject3 = jSONObject.getJSONObject("rootContainer");
                JSONArray jSONArray = new JSONArray();
                kotlin.jvm.internal.r.d(jSONObject3);
                Iterator it2 = b(jSONObject3, interfaceC0879f5).iterator();
                while (it2.hasNext()) {
                    a(jSONArray, (String) it2.next(), (byte) 2);
                }
                Iterator it3 = a(jSONObject3, interfaceC0879f5).iterator();
                while (it3.hasNext()) {
                    a(jSONArray, (String) it3.next(), (byte) 1);
                }
                boolean d10 = d(jSONObject3, interfaceC0879f5);
                ad2.a(jSONArray);
                ad2.a(d10);
            } catch (Exception e10) {
                kotlin.jvm.internal.r.f(f21585a, "TAG");
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        }
    }

    public static ArrayList b(JSONObject jSONObject, InterfaceC0879f5 interfaceC0879f5) {
        JSONArray jSONArray;
        boolean x10;
        boolean x11;
        ArrayList arrayList = new ArrayList();
        try {
            jSONArray = jSONObject.getJSONArray("assetValue");
            kotlin.jvm.internal.r.d(jSONArray);
        } catch (JSONException e10) {
            if (interfaceC0879f5 != null) {
                String str = f21585a;
                StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "Error getting getImageAssetUrls (");
                a10.append(e10.getMessage());
                a10.append(')');
                ((C0894g5) interfaceC0879f5).b(str, a10.toString());
            }
        }
        if (AbstractC1152y2.a(jSONArray)) {
            return arrayList;
        }
        String string = jSONObject.getString("assetType");
        x10 = kotlin.text.u.x("image", string, true);
        if (!x10) {
            x11 = kotlin.text.u.x("container", string, true);
            if (x11) {
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    kotlin.jvm.internal.r.d(jSONObject2);
                    arrayList.addAll(b(jSONObject2, interfaceC0879f5));
                }
            }
        } else if (!jSONObject.isNull("preload") && jSONObject.getBoolean("preload")) {
            String string2 = jSONArray.getString(0);
            kotlin.jvm.internal.r.f(string2, "getString(...)");
            arrayList.add(string2);
        }
        return arrayList;
    }

    public static String c(JSONObject jSONObject, InterfaceC0879f5 interfaceC0879f5) {
        boolean x10;
        boolean x11;
        String str;
        String str2;
        int i10;
        boolean z10;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            kotlin.jvm.internal.r.d(jSONArray);
            if (AbstractC1152y2.a(jSONArray)) {
                return "";
            }
            String string = jSONObject.getString("assetType");
            x10 = kotlin.text.u.x("video", string, true);
            if (!x10) {
                x11 = kotlin.text.u.x("container", string, true);
                if (!x11) {
                    str = "";
                } else {
                    int length = jSONArray.length();
                    str2 = "";
                    for (int i11 = 0; i11 < length; i11++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        kotlin.jvm.internal.r.d(jSONObject2);
                        str2 = c(jSONObject2, interfaceC0879f5);
                        int length2 = str2.length() - 1;
                        int i12 = 0;
                        boolean z11 = false;
                        while (i12 <= length2) {
                            if (!z11) {
                                i10 = i12;
                            } else {
                                i10 = length2;
                            }
                            if (kotlin.jvm.internal.r.i(str2.charAt(i10), 32) <= 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z11) {
                                if (!z10) {
                                    z11 = true;
                                } else {
                                    i12++;
                                }
                            } else if (!z10) {
                                break;
                            } else {
                                length2--;
                            }
                        }
                        if (str2.subSequence(i12, length2 + 1).toString().length() > 0) {
                            break;
                        }
                    }
                    kotlin.jvm.internal.r.d(str2);
                    return str2;
                }
            } else {
                str = jSONArray.getString(0);
            }
            str2 = str;
            kotlin.jvm.internal.r.d(str2);
            return str2;
        } catch (JSONException e10) {
            if (interfaceC0879f5 != null) {
                String str3 = f21585a;
                StringBuilder a10 = AbstractC0940j6.a(str3, "TAG", "Error getting VAST video XML (");
                a10.append(e10.getMessage());
                a10.append(')');
                ((C0894g5) interfaceC0879f5).b(str3, a10.toString());
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return "";
        }
    }

    public static boolean d(JSONObject jSONObject, InterfaceC0879f5 interfaceC0879f5) {
        boolean x10;
        boolean x11;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            kotlin.jvm.internal.r.d(jSONArray);
            if (AbstractC1152y2.a(jSONArray)) {
                return false;
            }
            String string = jSONObject.getString("assetType");
            x10 = kotlin.text.u.x(b9.h.K, string, true);
            if (!x10) {
                x11 = kotlin.text.u.x("container", string, true);
                if (!x11) {
                    return false;
                }
                int length = jSONArray.length();
                boolean z10 = false;
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    kotlin.jvm.internal.r.d(jSONObject2);
                    z10 = d(jSONObject2, interfaceC0879f5);
                    if (z10) {
                        break;
                    }
                }
                return z10;
            } else if (jSONObject.isNull("preload") || !jSONObject.getBoolean("preload")) {
                return false;
            } else {
                return true;
            }
        } catch (JSONException e10) {
            if (interfaceC0879f5 != null) {
                String str = f21585a;
                StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "Error getting preload webview flag (");
                a10.append(e10.getMessage());
                a10.append(')');
                ((C0894g5) interfaceC0879f5).b(str, a10.toString());
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f1 A[Catch: JSONException -> 0x0210, TryCatch #3 {JSONException -> 0x0210, blocks: (B:98:0x01e6, B:100:0x01f1, B:102:0x01fb), top: B:145:0x01e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0247 A[Catch: JSONException -> 0x0266, TryCatch #1 {JSONException -> 0x0266, blocks: (B:114:0x023c, B:116:0x0247, B:118:0x0251), top: B:141:0x023c }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.inmobi.media.C0903h a(com.inmobi.media.C0903h r20, com.inmobi.commons.core.configs.AdConfig r21, com.inmobi.media.InterfaceC0879f5 r22) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.J.a(com.inmobi.media.h, com.inmobi.commons.core.configs.AdConfig, com.inmobi.media.f5):com.inmobi.media.h");
    }

    public static void a(JSONArray jSONArray, String str, byte b10) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", (int) b10);
        jSONObject.put("url", str);
        jSONArray.put(jSONObject);
    }

    public static ArrayList a(JSONObject jSONObject, InterfaceC0879f5 interfaceC0879f5) {
        JSONArray jSONArray;
        boolean x10;
        boolean x11;
        ArrayList arrayList = new ArrayList();
        try {
            jSONArray = jSONObject.getJSONArray("assetValue");
            kotlin.jvm.internal.r.d(jSONArray);
        } catch (JSONException e10) {
            if (interfaceC0879f5 != null) {
                String str = f21585a;
                StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "Error getting getGifAssetUrls (");
                a10.append(e10.getMessage());
                a10.append(')');
                ((C0894g5) interfaceC0879f5).b(str, a10.toString());
            }
        }
        if (AbstractC1152y2.a(jSONArray)) {
            return arrayList;
        }
        String string = jSONObject.getString("assetType");
        x10 = kotlin.text.u.x("gif", string, true);
        if (!x10) {
            x11 = kotlin.text.u.x("container", string, true);
            if (x11) {
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    kotlin.jvm.internal.r.d(jSONObject2);
                    arrayList.addAll(a(jSONObject2, interfaceC0879f5));
                }
            }
        } else {
            String string2 = jSONArray.getString(0);
            kotlin.jvm.internal.r.f(string2, "getString(...)");
            arrayList.add(string2);
        }
        return arrayList;
    }
}
