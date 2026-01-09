package com.inmobi.media;

import android.graphics.Point;
import android.webkit.URLUtil;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxRepresentation;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class P7 {

    /* renamed from: u  reason: collision with root package name */
    public static final /* synthetic */ int f21826u = 0;

    /* renamed from: a  reason: collision with root package name */
    public final JSONObject f21827a;

    /* renamed from: b  reason: collision with root package name */
    public final byte f21828b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f21829c;

    /* renamed from: d  reason: collision with root package name */
    public final JSONObject f21830d;

    /* renamed from: e  reason: collision with root package name */
    public final H7 f21831e;

    /* renamed from: f  reason: collision with root package name */
    public final JSONArray f21832f;

    /* renamed from: g  reason: collision with root package name */
    public P7 f21833g;

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f21834h;

    /* renamed from: i  reason: collision with root package name */
    public final HashMap f21835i;

    /* renamed from: j  reason: collision with root package name */
    public final HashMap f21836j;

    /* renamed from: k  reason: collision with root package name */
    public final HashMap f21837k;

    /* renamed from: l  reason: collision with root package name */
    public C0947jd f21838l;

    /* renamed from: m  reason: collision with root package name */
    public final AdConfig f21839m;

    /* renamed from: n  reason: collision with root package name */
    public final InterfaceC0879f5 f21840n;

    /* renamed from: o  reason: collision with root package name */
    public final int f21841o;

    /* renamed from: p  reason: collision with root package name */
    public final O7 f21842p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f21843q;

    /* renamed from: r  reason: collision with root package name */
    public C0883f9 f21844r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f21845s;

    /* renamed from: t  reason: collision with root package name */
    public final Map f21846t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P7(int i10, JSONObject pubContent, AdConfig adConfig, HashMap hashMap, C0947jd c0947jd, InterfaceC0879f5 interfaceC0879f5) {
        this(i10, pubContent, null, false, adConfig, hashMap, c0947jd, interfaceC0879f5);
        kotlin.jvm.internal.r.g(pubContent, "pubContent");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
    }

    public static int a(int i10) {
        return (int) (N3.b() * i10);
    }

    public final H7 b(int i10) {
        boolean x10;
        H7 h72 = this.f21831e;
        if (h72 != null) {
            int i11 = 0;
            while (true) {
                if (!(i11 < h72.B)) {
                    break;
                }
                try {
                    int i12 = i11 + 1;
                    D7 d72 = (D7) h72.A.get(i11);
                    kotlin.jvm.internal.r.d(d72);
                    x10 = kotlin.text.u.x(d72.f21386b, "card_scrollable", true);
                    if (x10) {
                        H7 h73 = d72 instanceof H7 ? (H7) d72 : null;
                        if (i10 >= (h73 != null ? h73.B : 0)) {
                            return null;
                        }
                        D7 d73 = (h73 == null || i10 < 0 || i10 >= h73.B) ? null : (D7) h73.A.get(i10);
                        if (d73 instanceof H7) {
                            return (H7) d73;
                        }
                        return null;
                    }
                    i11 = i12;
                } catch (IndexOutOfBoundsException e10) {
                    throw new NoSuchElementException(e10.getMessage());
                }
            }
        }
        return null;
    }

    public final ArrayList c() {
        HashMap hashMap = this.f21835i;
        return new ArrayList(hashMap != null ? hashMap.keySet() : null);
    }

    public final int d() {
        boolean x10;
        H7<D7> h72 = this.f21831e;
        if (h72 != null) {
            for (D7 d72 : h72) {
                x10 = kotlin.text.u.x(d72.f21386b, "card_scrollable", true);
                if (x10) {
                    if (d72 instanceof H7) {
                        return ((H7) d72).B;
                    }
                    return 0;
                }
            }
            return 0;
        }
        return 0;
    }

    public final JSONObject e() {
        try {
            JSONArray jSONArray = this.f21832f;
            if (jSONArray != null) {
                return jSONArray.getJSONObject(0);
            }
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting Pages - ")));
            }
        }
        return null;
    }

    public final boolean f() {
        H7 h72;
        boolean x10;
        H7 h73 = this.f21831e;
        if (h73 == null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("P7", "TAG");
                ((C0894g5) interfaceC0879f5).b("P7", "Invalid Data Model: No Root Container");
            }
        } else {
            Iterator it2 = h73.iterator();
            while (true) {
                G7 g72 = (G7) it2;
                if (!g72.hasNext()) {
                    break;
                }
                D7 d72 = (D7) g72.next();
                x10 = kotlin.text.u.x(d72.f21386b, "card_scrollable", true);
                if (x10) {
                    if (d72 instanceof H7) {
                        h72 = (H7) d72;
                    }
                }
            }
            h72 = null;
            if (h72 == null) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21840n;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("P7", "TAG");
                    ((C0894g5) interfaceC0879f52).b("P7", "No Card Scrollable in the data model");
                }
                return g();
            } else if (d() <= 0) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21840n;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("P7", "TAG");
                    ((C0894g5) interfaceC0879f53).b("P7", "Invalid Data Model: No Cards in Card Scrollable");
                }
            } else {
                return g();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g() {
        /*
            r8 = this;
            java.lang.String r0 = "VIDEO"
            java.util.List r0 = r8.n(r0)
            r1 = 1
            if (r0 == 0) goto Lbe
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L11
            goto Lbe
        L11:
            java.util.Iterator r0 = r0.iterator()
        L15:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lbe
            java.lang.Object r2 = r0.next()
            com.inmobi.media.D7 r2 = (com.inmobi.media.D7) r2
            java.lang.String r3 = r2.f21385a
            int r3 = r3.length()
            java.lang.String r4 = "TAG"
            java.lang.String r5 = "P7"
            if (r3 != 0) goto L3b
            com.inmobi.media.f5 r3 = r8.f21840n
            if (r3 == 0) goto L3b
            kotlin.jvm.internal.r.f(r5, r4)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C0894g5) r3
            java.lang.String r6 = "Video asset has invalid ID! CTA link resolution may not work"
            r3.b(r5, r6)
        L3b:
            boolean r3 = r2 instanceof com.inmobi.media.C8
            r6 = 0
            if (r3 == 0) goto L43
            com.inmobi.media.C8 r2 = (com.inmobi.media.C8) r2
            goto L44
        L43:
            r2 = r6
        L44:
            if (r2 == 0) goto L4b
            com.inmobi.media.kd r3 = r2.d()
            goto L4c
        L4b:
            r3 = r6
        L4c:
            r7 = 0
            if (r3 != 0) goto L5e
            com.inmobi.media.f5 r0 = r8.f21840n
            if (r0 == 0) goto L5d
            kotlin.jvm.internal.r.f(r5, r4)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0
            java.lang.String r1 = "No Vast XML. Discarding DataModel"
            r0.b(r5, r1)
        L5d:
            return r7
        L5e:
            com.inmobi.media.kd r3 = r2.d()
            if (r3 == 0) goto L69
            com.inmobi.media.jd r3 = (com.inmobi.media.C0947jd) r3
            java.util.ArrayList r3 = r3.f22622e
            goto L6a
        L69:
            r3 = r6
        L6a:
            if (r3 == 0) goto Laf
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L73
            goto Laf
        L73:
            com.inmobi.media.kd r3 = r2.d()
            if (r3 == 0) goto L80
            com.inmobi.media.jd r3 = (com.inmobi.media.C0947jd) r3
            java.lang.String r3 = r3.b()
            goto L81
        L80:
            r3 = r6
        L81:
            if (r3 == 0) goto L89
            int r3 = r3.length()
            if (r3 != 0) goto L15
        L89:
            com.inmobi.media.f5 r0 = r8.f21840n
            if (r0 == 0) goto L97
            kotlin.jvm.internal.r.f(r5, r4)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0
            java.lang.String r3 = "Invalid Media URL.Discarding the model"
            r0.b(r5, r3)
        L97:
            java.lang.String r0 = "[ERRORCODE]"
            java.lang.String r3 = "403"
            xj.o r0 = xj.u.a(r0, r3)
            xj.o[] r1 = new xj.o[r1]
            r1[r7] = r0
            java.util.HashMap r0 = yj.j0.i(r1)
            com.inmobi.media.f5 r1 = r8.f21840n
            java.lang.String r3 = "error"
            r2.a(r3, r0, r6, r1)
            return r7
        Laf:
            com.inmobi.media.f5 r0 = r8.f21840n
            if (r0 == 0) goto Lbd
            kotlin.jvm.internal.r.f(r5, r4)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0
            java.lang.String r1 = "No Media files. Discarding DataModel"
            r0.b(r5, r1)
        Lbd:
            return r7
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.g():boolean");
    }

    public final void h() {
        O7 o72;
        O7 o73;
        try {
            JSONObject jSONObject = this.f21827a;
            if (jSONObject == null) {
                O7 o74 = this.f21842p;
                if (o74 == null) {
                    return;
                }
                o74.f21789c = new D7((String) null, (String) null, (String) null, (E7) null, 31);
                return;
            }
            if (!jSONObject.isNull("passThroughJson") && (o73 = this.f21842p) != null) {
                o73.f21787a = jSONObject.getJSONObject("passThroughJson");
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("adContent");
            if (optJSONObject != null && (o72 = this.f21842p) != null) {
                N7 n72 = o72.f21788b;
                n72.f21756a = optJSONObject.optString(b9.h.D0, null);
                n72.f21757b = optJSONObject.optString(BoxItem.FIELD_DESCRIPTION, null);
                n72.f21759d = optJSONObject.optString("ctaText", null);
                n72.f21758c = optJSONObject.optString("iconUrl", null);
                n72.f21760e = (float) optJSONObject.optLong("rating", 0L);
                n72.f21761f = optJSONObject.optString("landingPageUrl", null);
                n72.f21762g = optJSONObject.optBoolean("isApp");
            }
            D7 d72 = new D7((String) null, (String) null, (String) null, (E7) null, 31);
            JSONObject optJSONObject2 = jSONObject.optJSONObject("onClick");
            if (optJSONObject2 != null) {
                try {
                    a(d72, optJSONObject2);
                } catch (JSONException unused) {
                    InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
                    if (interfaceC0879f5 != null) {
                        kotlin.jvm.internal.r.f("P7", "TAG");
                        ((C0894g5) interfaceC0879f5).b("P7", "JSONException in parsing click params for publisher CTA");
                    }
                }
                if (!optJSONObject2.isNull("openMode")) {
                    String string = optJSONObject2.getString("openMode");
                    kotlin.jvm.internal.r.d(string);
                    String b10 = b(string);
                    kotlin.jvm.internal.r.g(b10, "<set-?>");
                    d72.f21391g = b10;
                    String optString = optJSONObject2.optString("fallbackUrl");
                    kotlin.jvm.internal.r.f(optString, "optString(...)");
                    d72.a(optString);
                }
                d72.f21393i = optJSONObject2.optBoolean("supportLockScreen", false);
            }
            ArrayList trackers = j(jSONObject);
            if (trackers != null) {
                kotlin.jvm.internal.r.g(trackers, "trackers");
                d72.f21403s.addAll(trackers);
            }
            O7 o75 = this.f21842p;
            if (o75 == null) {
                return;
            }
            o75.f21789c = d72;
        } catch (JSONException unused2) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21840n;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("P7", "TAG");
                ((C0894g5) interfaceC0879f52).b("P7", "Exception in getting publisher values from JSON");
            }
        }
    }

    public final JSONObject i(JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            JSONObject jSONObject3 = jSONObject.isNull("assetStyle") ? null : jSONObject.getJSONObject("assetStyle");
            if (jSONObject3 == null) {
                if (jSONObject.isNull("assetStyleRef")) {
                    jSONObject2 = new JSONObject();
                } else {
                    String string = jSONObject.getString("assetStyleRef");
                    JSONObject jSONObject4 = this.f21830d;
                    JSONObject optJSONObject = jSONObject4 != null ? jSONObject4.optJSONObject(string) : null;
                    if (optJSONObject != null) {
                        return optJSONObject;
                    }
                    jSONObject2 = new JSONObject();
                }
                return jSONObject2;
            }
            return jSONObject3;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetStyle - ")));
            }
            return new JSONObject();
        }
    }

    public final ArrayList j(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject.isNull("trackers")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            jSONArray = jSONObject.getJSONArray("trackers");
            kotlin.jvm.internal.r.d(jSONArray);
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetTrackers - ")));
            }
        }
        if (AbstractC1152y2.a(jSONArray)) {
            return arrayList;
        }
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            if (!jSONObject2.isNull("trackerType")) {
                String string = jSONObject2.getString("trackerType");
                kotlin.jvm.internal.r.d(string);
                if (kotlin.jvm.internal.r.b("url_ping", k(string))) {
                    int optInt = jSONObject2.optInt("eventId", 0);
                    if (!jSONObject2.isNull("uiEvent")) {
                        String string2 = jSONObject2.getString("uiEvent");
                        kotlin.jvm.internal.r.d(string2);
                        String g10 = g(string2);
                        if (!kotlin.jvm.internal.r.b("unknown", g10)) {
                            if (!kotlin.jvm.internal.r.b("OMID_VIEWABILITY", g10)) {
                                kotlin.jvm.internal.r.d(jSONObject2);
                                C1102u8 a10 = a(optInt, g10, jSONObject2);
                                if (a10 != null) {
                                    arrayList.add(a10);
                                }
                            } else {
                                kotlin.jvm.internal.r.d(jSONObject2);
                                arrayList.addAll(o(jSONObject2));
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final String k(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("assetType");
            kotlin.jvm.internal.r.d(string);
            return string;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetType - ")));
            }
            return "";
        }
    }

    public final String l(JSONObject jSONObject) {
        boolean x10;
        boolean x11;
        boolean x12;
        try {
            x10 = kotlin.text.u.x(k(jSONObject), "ICON", true);
            if (!x10) {
                x11 = kotlin.text.u.x(k(jSONObject), "IMAGE", true);
                if (!x11) {
                    x12 = kotlin.text.u.x(k(jSONObject), "GIF", true);
                    if (!x12) {
                        return "";
                    }
                }
            }
            String string = jSONObject.getJSONArray("assetValue").getString(0);
            kotlin.jvm.internal.r.f(string, "getString(...)");
            if (string.length() > 0) {
                String string2 = jSONObject.getJSONArray("assetValue").getString(0);
                kotlin.jvm.internal.r.f(string2, "getString(...)");
                return string2;
            }
            return "";
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetUrl - ")));
                return "";
            }
            return "";
        }
    }

    public final D7 m(String str) {
        HashMap hashMap;
        D7 d72;
        if (str == null || str.length() == 0) {
            return null;
        }
        HashMap hashMap2 = this.f21836j;
        if (hashMap2 == null || (d72 = (D7) hashMap2.get(str)) == null) {
            P7 p72 = this.f21833g;
            if (p72 == null || (hashMap = p72.f21836j) == null) {
                return null;
            }
            return (D7) hashMap.get(str);
        }
        return d72;
    }

    public final List n(String assetType) {
        List j10;
        ArrayList arrayList;
        kotlin.jvm.internal.r.g(assetType, "assetType");
        HashMap hashMap = this.f21835i;
        if (hashMap == null || (arrayList = (ArrayList) hashMap.get(assetType)) == null) {
            j10 = yj.r.j();
            return j10;
        }
        return arrayList;
    }

    public final ArrayList o(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            HashMap hashMap = new HashMap();
            if (!jSONObject.isNull("macros")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("macros");
                Iterator<String> keys = jSONObject2.keys();
                kotlin.jvm.internal.r.d(keys);
                while (keys.hasNext()) {
                    String next = keys.next();
                    String string = jSONObject2.getString(next);
                    kotlin.jvm.internal.r.d(next);
                    kotlin.jvm.internal.r.d(string);
                    hashMap.put(next, string);
                }
            }
            JSONArray jSONArray = jSONObject.getJSONArray("adVerifications");
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                if (!jSONObject3.isNull("url")) {
                    String optString = jSONObject3.optString("vendor");
                    String optString2 = jSONObject3.optString("verificationParams");
                    String string2 = jSONObject3.getString("url");
                    kotlin.jvm.internal.r.d(optString);
                    kotlin.jvm.internal.r.d(string2);
                    arrayList.add(new A9(optString, optString2, string2, hashMap));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add(new C1102u8("", 0, "OMID_VIEWABILITY", hashMap));
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", Ed.a(e10, AbstractC0940j6.a("P7", "TAG", "Failed to parse OMID tracker : ")));
            }
        }
        return arrayList;
    }

    public final String p(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("dataType");
            kotlin.jvm.internal.r.d(string);
            return string;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting webViewAssetValue - ")));
            }
            return "";
        }
    }

    public final C1017o8 q(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        long optLong = jSONObject.optLong("absolute");
        long optLong2 = jSONObject.optLong("percentage");
        String optString = jSONObject.optString("reference");
        kotlin.jvm.internal.r.d(optString);
        return new C1017o8(optLong, optLong2, optString, this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P7(int i10, JSONObject pubContent, P7 p72, boolean z10, AdConfig adConfig, InterfaceC0879f5 interfaceC0879f5) {
        this(i10, pubContent, p72, z10, adConfig, p72.f21846t, null, interfaceC0879f5);
        kotlin.jvm.internal.r.g(pubContent, "pubContent");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
    }

    public final D7 a(P7 p72, D7 d72) {
        Object obj = d72.f21389e;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            return null;
        }
        String[] strArr = (String[]) new kotlin.text.h("\\|").d(str, 0).toArray(new String[0]);
        D7 m10 = p72.m(strArr[0]);
        if (m10 == null) {
            P7 p73 = p72.f21833g;
            if (p73 == null) {
                return null;
            }
            return a(p73, d72);
        } else if (kotlin.jvm.internal.r.b(m10, d72)) {
            return null;
        } else {
            if (strArr.length == 1) {
                m10.f21396l = (byte) 1;
                return m10;
            }
            m10.f21396l = M7.a(strArr[1]);
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                StringBuilder a10 = AbstractC0940j6.a("P7", "TAG", "Referenced asset ( ");
                a10.append(m10.f21386b);
                a10.append(" )");
                ((C0894g5) interfaceC0879f5).a("P7", a10.toString());
            }
            return m10;
        }
    }

    public final JSONObject c(JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            if (jSONObject.isNull(b9.h.f23614d)) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = jSONObject.getJSONObject(b9.h.f23614d);
            }
            kotlin.jvm.internal.r.d(jSONObject2);
            return jSONObject2;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetDisplayOnProperties - ")));
            }
            return new JSONObject();
        }
    }

    public final String n(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("valueType");
            kotlin.jvm.internal.r.d(string);
            return string;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetValueType - ")));
            }
            return "";
        }
    }

    public final JSONArray m(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            kotlin.jvm.internal.r.f(jSONArray, "getJSONArray(...)");
            return jSONArray;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetValue - ")));
            }
            return new JSONArray();
        }
    }

    public P7(int i10, JSONObject pubContent, P7 p72, boolean z10, AdConfig adConfig, Map map, C0947jd c0947jd, InterfaceC0879f5 interfaceC0879f5) {
        byte h10;
        HashMap hashMap;
        D7 asset;
        D7 d72;
        InterfaceC0962kd d10;
        int i11;
        HashMap hashMap2;
        this.f21841o = i10;
        this.f21833g = p72;
        this.f21839m = adConfig;
        this.f21827a = pubContent;
        this.f21828b = (byte) 0;
        this.f21829c = false;
        this.f21838l = c0947jd;
        this.f21836j = new HashMap();
        HashMap hashMap3 = new HashMap();
        this.f21837k = hashMap3;
        this.f21835i = new HashMap();
        this.f21842p = new O7();
        this.f21845s = z10;
        this.f21846t = map;
        this.f21840n = interfaceC0879f5;
        try {
            this.f21830d = pubContent.optJSONObject("styleRefs");
            if (pubContent.isNull(b9.h.f23634n)) {
                h10 = 0;
            } else {
                String string = pubContent.getString(b9.h.f23634n);
                kotlin.jvm.internal.r.f(string, "getString(...)");
                h10 = h(string);
            }
            this.f21828b = h10;
            this.f21843q = pubContent.optBoolean("shouldAutoOpenLandingPage", true);
            this.f21829c = pubContent.optBoolean("disableBackButton");
            JSONObject jSONObject = pubContent.getJSONObject("rootContainer");
            kotlin.jvm.internal.r.d(jSONObject);
            D7 a10 = a(jSONObject, "CONTAINER", "/rootContainer");
            this.f21831e = a10 instanceof H7 ? (H7) a10 : null;
            h();
            if (pubContent.has("rewards")) {
                this.f21834h = new HashMap();
            }
            C0903h.Companion.getClass();
            kotlin.jvm.internal.r.g(pubContent, "pubContent");
            if (pubContent.has("rewards")) {
                hashMap = new HashMap();
                JSONObject optJSONObject = pubContent.optJSONObject("rewards");
                if (optJSONObject != null) {
                    Iterator<String> keys = optJSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String string2 = optJSONObject.getString(next);
                        kotlin.jvm.internal.r.d(next);
                        kotlin.jvm.internal.r.d(string2);
                        hashMap.put(next, string2);
                    }
                }
            } else {
                hashMap = null;
            }
            if (hashMap != null && (hashMap2 = this.f21834h) != null) {
                hashMap2.putAll(hashMap);
            }
            a();
            b();
            for (Map.Entry entry : hashMap3.entrySet()) {
                HashMap hashMap4 = this.f21836j;
                if (hashMap4 != null && (asset = (D7) hashMap4.get(entry.getKey())) != null && 4 == asset.f21397m && (asset.f21398n != -1 || asset.f21399o != -1)) {
                    HashMap hashMap5 = this.f21836j;
                    if (hashMap5 != null && (d72 = (D7) hashMap5.get(entry.getValue())) != null && kotlin.jvm.internal.r.b("VIDEO", d72.f21387c)) {
                        C8 c82 = d72 instanceof C8 ? (C8) d72 : null;
                        if (c82 != null && (d10 = c82.d()) != null) {
                            C0947jd c0947jd2 = d10 instanceof C0947jd ? (C0947jd) d10 : null;
                            if (c0947jd2 != null) {
                                try {
                                    i11 = c0947jd2.a();
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    InterfaceC0879f5 interfaceC0879f52 = this.f21840n;
                                    if (interfaceC0879f52 != null) {
                                        kotlin.jvm.internal.r.f("P7", "TAG");
                                        ((C0894g5) interfaceC0879f52).b("P7", "ArrayIndexOutOfBoundsException in getting media duration");
                                    }
                                    i11 = 0;
                                }
                                if (i11 == 0) {
                                    asset.f21398n = 0;
                                } else {
                                    asset.f21398n = a(asset.f21398n, i11);
                                    asset.f21399o = a(asset.f21399o, i11);
                                }
                                kotlin.jvm.internal.r.g(asset, "asset");
                                ((C8) d72).f21358y.add(asset);
                            }
                        }
                    }
                }
            }
            JSONArray optJSONArray = pubContent.optJSONArray("pages");
            this.f21832f = optJSONArray == null ? new JSONArray() : optJSONArray;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21840n;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting pagesArray - ")));
            }
        }
    }

    public final byte e(JSONObject jSONObject) {
        JSONObject c10;
        try {
            c10 = c(jSONObject);
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetDisplay - ")));
            }
        }
        if (c10.isNull("type")) {
            return (byte) 2;
        }
        String string = c10.getString("type");
        kotlin.jvm.internal.r.f(string, "getString(...)");
        return f(string);
    }

    public static String k(String str) {
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String upperCase = str.toUpperCase(US);
        kotlin.jvm.internal.r.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(upperCase.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, upperCase, i10);
        int hashCode = a10.hashCode();
        if (hashCode != -1430070305) {
            if (hashCode != -158113182) {
                if (hashCode == 1110926088 && a10.equals("URL_WEBVIEW_PING")) {
                    return "webview_ping";
                }
            } else if (a10.equals("URL_PING")) {
                return "url_ping";
            }
        } else if (a10.equals("HTML_SCRIPT")) {
            return "html_script";
        }
        return "unknown";
    }

    public final String d(JSONObject jSONObject) {
        try {
            JSONObject c10 = c(jSONObject);
            String string = c10.isNull("reference") ? "" : c10.getString("reference");
            kotlin.jvm.internal.r.d(string);
            return string;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetDisplayOnReference - ")));
                return "";
            }
            return "";
        }
    }

    public static byte l(String str) {
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, str, i10);
        return (!kotlin.jvm.internal.r.b(a10, "absolute") && kotlin.jvm.internal.r.b(a10, "reference")) ? (byte) 1 : (byte) 0;
    }

    public static String c(String str) {
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String lowerCase = str.toLowerCase(US);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(lowerCase.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, lowerCase, i10);
        switch (a10.hashCode()) {
            case -938102371:
                return !a10.equals("rating") ? "CONTAINER" : "RATING";
            case -410956671:
                a10.equals("container");
                return "CONTAINER";
            case 98832:
                return !a10.equals(b9.h.G0) ? "CONTAINER" : "CTA";
            case 102340:
                return !a10.equals("gif") ? "CONTAINER" : "GIF";
            case 3226745:
                return !a10.equals(b9.h.H0) ? "CONTAINER" : "ICON";
            case 3556653:
                return !a10.equals(b9.h.K0) ? "CONTAINER" : "TEXT";
            case 100313435:
                return !a10.equals("image") ? "CONTAINER" : "IMAGE";
            case 110364485:
                return !a10.equals("timer") ? "CONTAINER" : "TIMER";
            case 112202875:
                return !a10.equals("video") ? "CONTAINER" : "VIDEO";
            case 1224424441:
                return !a10.equals(b9.h.K) ? "CONTAINER" : "WEBVIEW";
            default:
                return "CONTAINER";
        }
    }

    public static byte i(String str) {
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, str, i10);
        return (!kotlin.jvm.internal.r.b(a10, BoxRepresentation.BoxRepPropertiesMap.FIELD_PROPERTIES_PAGED) && kotlin.jvm.internal.r.b(a10, "free")) ? (byte) 1 : (byte) 0;
    }

    public final String f(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("assetId");
            kotlin.jvm.internal.r.d(string);
            return string;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetId - ")));
            }
            return String.valueOf(jSONObject.hashCode());
        }
    }

    public static String e(String str) {
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String lowerCase = str.toLowerCase(US);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(lowerCase.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, lowerCase, i10);
        return (!kotlin.jvm.internal.r.b(a10, "none") && kotlin.jvm.internal.r.b(a10, "line")) ? "line" : "none";
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ed, code lost:
        if (android.webkit.URLUtil.isValidUrl(r8) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0152, code lost:
        r1 = ((com.inmobi.media.C0947jd) r7).f22626i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0156, code lost:
        if (r1 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0158, code lost:
        r1 = r1.size();
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.b():void");
    }

    public static String d(String str) {
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String lowerCase = str.toLowerCase(US);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(lowerCase.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, lowerCase, i10);
        return (!kotlin.jvm.internal.r.b(a10, "straight") && kotlin.jvm.internal.r.b(a10, "curved")) ? "curved" : "straight";
    }

    public static byte f(String str) {
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, str, i10);
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String lowerCase = a10.toLowerCase(US);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int hashCode = lowerCase.hashCode();
        if (hashCode == -921832806) {
            return !lowerCase.equals("percentage") ? (byte) 1 : (byte) 4;
        } else if (hashCode != -284840886) {
            return (hashCode == 1728122231 && lowerCase.equals("absolute")) ? (byte) 3 : (byte) 1;
        } else {
            lowerCase.equals("unknown");
            return (byte) 1;
        }
    }

    public final void a() {
        HashMap i10;
        ArrayList arrayList;
        for (D7 d72 : n("IMAGE")) {
            Object obj = d72.f21389e;
            if (!URLUtil.isValidUrl(obj instanceof String ? (String) obj : null)) {
                D7 a10 = a(this, d72);
                if (a10 == null) {
                    InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
                    if (interfaceC0879f5 != null) {
                        StringBuilder a11 = AbstractC0940j6.a("P7", "TAG", "Could not find referenced asset for asset (");
                        a11.append(d72.f21386b);
                        a11.append(')');
                        ((C0894g5) interfaceC0879f5).b("P7", a11.toString());
                    }
                } else if (kotlin.jvm.internal.r.b(a10.f21387c, d72.f21387c)) {
                    d72.f21389e = a10.f21389e;
                } else if (kotlin.jvm.internal.r.b(a10.f21387c, "VIDEO") && a10.f21396l == 1) {
                    InterfaceC0879f5 interfaceC0879f52 = this.f21840n;
                    if (interfaceC0879f52 != null) {
                        kotlin.jvm.internal.r.f("P7", "TAG");
                        ((C0894g5) interfaceC0879f52).b("P7", "Image asset cannot reference a linear creative in a video element!");
                    }
                } else if (kotlin.jvm.internal.r.b(a10.f21387c, "VIDEO") && a10.f21396l == 2) {
                    C8 c82 = a10 instanceof C8 ? (C8) a10 : null;
                    if (c82 != null) {
                        InterfaceC0962kd d10 = c82.d();
                        C0812ad companionAd = Yc.a(c82, d72);
                        ArrayList<Zc> a12 = companionAd != null ? companionAd.a(1) : null;
                        if (a12 != null) {
                            for (Zc zc2 : a12) {
                                if (URLUtil.isValidUrl(zc2.f22216b)) {
                                    break;
                                }
                            }
                        }
                        zc2 = null;
                        if (companionAd != null && zc2 != null) {
                            if (d10 != null) {
                                kotlin.jvm.internal.r.g(companionAd, "companionAd");
                                ((C0947jd) d10).f22627j = companionAd;
                            }
                            InterfaceC0879f5 interfaceC0879f53 = this.f21840n;
                            if (interfaceC0879f53 != null) {
                                StringBuilder a13 = AbstractC0940j6.a("P7", "TAG", "Setting image asset value: ");
                                a13.append(zc2.f22216b);
                                ((C0894g5) interfaceC0879f53).a("P7", a13.toString());
                            }
                            d72.f21389e = zc2.f22216b;
                            ArrayList trackers = companionAd.a("creativeView");
                            kotlin.jvm.internal.r.g(trackers, "trackers");
                            d72.f21403s.addAll(trackers);
                            ArrayList trackers2 = c82.f21403s;
                            kotlin.jvm.internal.r.g(trackers2, "trackers");
                            kotlin.jvm.internal.r.g("error", "eventType");
                            Iterator it2 = trackers2.iterator();
                            while (it2.hasNext()) {
                                C1102u8 c1102u8 = (C1102u8) it2.next();
                                if (kotlin.jvm.internal.r.b("error", c1102u8.f23028b)) {
                                    d72.f21403s.add(c1102u8);
                                }
                            }
                        } else if (((d10 == null || (arrayList = ((C0947jd) d10).f22626i) == null) ? -1 : arrayList.size()) > 0) {
                            c82.f21406v = 8;
                            i10 = yj.m0.i(xj.u.a("[ERRORCODE]", "601"));
                            c82.a("error", i10, (C0971l7) null, this.f21840n);
                            InterfaceC0879f5 interfaceC0879f54 = this.f21840n;
                            if (interfaceC0879f54 != null) {
                                kotlin.jvm.internal.r.f("P7", "TAG");
                                ((C0894g5) interfaceC0879f54).b("P7", "Unable to find the best-fit companion ad! Returning ...");
                            }
                        }
                    }
                }
            }
        }
    }

    public final String g(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("assetName");
            kotlin.jvm.internal.r.d(string);
            return string;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetName - ")));
            }
            return "";
        }
    }

    public static String j(String str) {
        String str2;
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String lowerCase = str.toLowerCase(US);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(lowerCase.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, lowerCase, i10);
        switch (a10.hashCode()) {
            case -1178781136:
                str2 = "italic";
                if (!a10.equals("italic")) {
                    return "none";
                }
                break;
            case -1026963764:
                str2 = "underline";
                if (!a10.equals("underline")) {
                    return "none";
                }
                break;
            case -891985998:
                str2 = "strike";
                if (!a10.equals("strike")) {
                    return "none";
                }
                break;
            case 3029637:
                str2 = "bold";
                if (!a10.equals("bold")) {
                    return "none";
                }
                break;
            case 3387192:
                a10.equals("none");
                return "none";
            default:
                return "none";
        }
        return str2;
    }

    public final C0987m8 c(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) {
        JSONObject optJSONObject;
        String str;
        String str2;
        String a10;
        String str3;
        String str4;
        String str5;
        String str6;
        String a11;
        int i10;
        String a12;
        byte b10;
        String str7 = "straight";
        String str8 = "#ff000000";
        if (jSONObject.isNull("border") || (optJSONObject = jSONObject.optJSONObject("border")) == null || optJSONObject.isNull("style")) {
            str5 = "straight";
            str3 = "#ff000000";
            str4 = "none";
        } else {
            String string = optJSONObject.getString("style");
            kotlin.jvm.internal.r.f(string, "getString(...)");
            String e10 = e(string);
            if (!optJSONObject.isNull("corner")) {
                String string2 = optJSONObject.getString("corner");
                kotlin.jvm.internal.r.f(string2, "getString(...)");
                str7 = d(string2);
            }
            if (optJSONObject.isNull(b9.h.S)) {
                str = e10;
                str2 = str7;
                a10 = "#ff000000";
            } else {
                String string3 = optJSONObject.getString(b9.h.S);
                kotlin.jvm.internal.r.f(string3, "getString(...)");
                int length = string3.length() - 1;
                int i11 = 0;
                boolean z10 = false;
                while (true) {
                    str = e10;
                    if (i11 > length) {
                        str2 = str7;
                        break;
                    }
                    str2 = str7;
                    boolean z11 = kotlin.jvm.internal.r.i(string3.charAt(!z10 ? i11 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i11++;
                    } else {
                        e10 = str;
                        str7 = str2;
                        z10 = true;
                    }
                    e10 = str;
                    str7 = str2;
                }
                a10 = AbstractC0926i7.a(length, 1, string3, i11);
            }
            str3 = a10;
            str4 = str;
            str5 = str2;
        }
        if (jSONObject.isNull("backgroundColor")) {
            a11 = "#00000000";
            str6 = "#ff000000";
        } else {
            String string4 = jSONObject.getString("backgroundColor");
            kotlin.jvm.internal.r.f(string4, "getString(...)");
            int length2 = string4.length() - 1;
            boolean z12 = false;
            int i12 = 0;
            while (true) {
                if (i12 > length2) {
                    str6 = str8;
                    break;
                }
                str6 = str8;
                boolean z13 = kotlin.jvm.internal.r.i(string4.charAt(!z12 ? i12 : length2), 32) <= 0;
                if (z12) {
                    if (!z13) {
                        break;
                    }
                    length2--;
                } else if (z13) {
                    i12++;
                } else {
                    str8 = str6;
                    z12 = true;
                }
                str8 = str6;
            }
            a11 = AbstractC0926i7.a(length2, 1, string4, i12);
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(b9.h.K0);
        try {
            String string5 = jSONObject2.getString("size");
            kotlin.jvm.internal.r.f(string5, "getString(...)");
            int parseDouble = (int) Double.parseDouble(string5);
            if (!jSONObject2.isNull("length")) {
                String string6 = jSONObject2.getString("length");
                kotlin.jvm.internal.r.f(string6, "getString(...)");
                Integer.parseInt(string6);
            }
            if (jSONObject2.isNull(b9.h.S)) {
                a12 = str6;
                i10 = parseDouble;
            } else {
                String string7 = jSONObject2.getString(b9.h.S);
                kotlin.jvm.internal.r.f(string7, "getString(...)");
                int length3 = string7.length() - 1;
                boolean z14 = false;
                int i13 = 0;
                while (true) {
                    if (i13 > length3) {
                        i10 = parseDouble;
                        break;
                    }
                    i10 = parseDouble;
                    boolean z15 = kotlin.jvm.internal.r.i(string7.charAt(!z14 ? i13 : length3), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            break;
                        }
                        length3--;
                    } else if (z15) {
                        i13++;
                    } else {
                        parseDouble = i10;
                        z14 = true;
                    }
                    parseDouble = i10;
                }
                a12 = AbstractC0926i7.a(length3, 1, string7, i13);
            }
            ArrayList arrayList = new ArrayList();
            if (jSONObject2.isNull("style")) {
                arrayList.add("none");
            } else {
                int length4 = jSONObject2.getJSONArray("style").length();
                if (length4 == 0) {
                    arrayList.add("none");
                } else {
                    for (int i14 = 0; i14 < length4; i14++) {
                        String string8 = jSONObject2.getJSONArray("style").getString(i14);
                        kotlin.jvm.internal.r.f(string8, "getString(...)");
                        arrayList.add(j(string8));
                    }
                }
            }
            if (!jSONObject2.isNull("align")) {
                String string9 = jSONObject2.getString("align");
                kotlin.jvm.internal.r.f(string9, "getString(...)");
                int length5 = string9.length() - 1;
                boolean z16 = false;
                int i15 = 0;
                while (i15 <= length5) {
                    boolean z17 = kotlin.jvm.internal.r.i(string9.charAt(!z16 ? i15 : length5), 32) <= 0;
                    if (z16) {
                        if (!z17) {
                            break;
                        }
                        length5--;
                    } else if (z17) {
                        i15++;
                    } else {
                        z16 = true;
                    }
                }
                String a13 = AbstractC0926i7.a(length5, 1, string9, i15);
                int hashCode = a13.hashCode();
                if (hashCode != -1364013605) {
                    if (hashCode == 3317767) {
                        a13.equals("left");
                    } else if (hashCode == 108511772 && a13.equals("right")) {
                        b10 = 1;
                    }
                } else if (a13.equals("centre")) {
                    b10 = 2;
                }
                return new C0987m8(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, str4, str5, str3, a11, i10, b10, a12, arrayList, new C1032p8(q(jSONObject.optJSONObject("startOffset")), q(jSONObject.optJSONObject("timerDuration"))));
            }
            b10 = 0;
            return new C0987m8(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, str4, str5, str3, a11, i10, b10, a12, arrayList, new C1032p8(q(jSONObject.optJSONObject("startOffset")), q(jSONObject.optJSONObject("timerDuration"))));
        } catch (NumberFormatException e11) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("P7", "TAG");
                ((C0894g5) interfaceC0879f5).b("P7", "Failure in building text asset! Text size should be an integer");
            }
            JSONException jSONException = new JSONException(e11.getMessage());
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e11);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            throw jSONException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String g(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.g(java.lang.String):java.lang.String");
    }

    public final Point h(JSONObject jSONObject) {
        JSONObject i10;
        Point point = new Point();
        try {
            i10 = i(jSONObject);
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetPosition - ")));
            }
        }
        if (i10.isNull("geometry")) {
            return point;
        }
        JSONArray jSONArray = i10.getJSONArray("geometry");
        point.x = a(jSONArray.getInt(0));
        point.y = a(jSONArray.getInt(1));
        return point;
    }

    public static byte h(String str) {
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String lowerCase = str.toLowerCase(US);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(lowerCase.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, lowerCase, i10);
        int hashCode = a10.hashCode();
        if (hashCode == -1626174665) {
            a10.equals("unspecified");
        } else if (hashCode != 729267099) {
            if (hashCode == 1430647483 && a10.equals(b9.h.C)) {
                return (byte) 2;
            }
        } else if (a10.equals(b9.h.D)) {
            return (byte) 1;
        }
        return (byte) 0;
    }

    public static int a(int i10, int i11) {
        if (i10 == -1 || i10 == 0) {
            return i10;
        }
        if (i10 != 25) {
            if (i10 != 50) {
                if (i10 != 75) {
                    return i10 != 100 ? i11 / 4 : i11;
                }
                return (i11 * 3) / 4;
            }
            return i11 / 2;
        }
        return i11 / 4;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:251|252|(12:256|257|258|(10:263|264|265|266|(1:268)(1:275)|269|270|271|272|33)|276|266|(0)(0)|269|270|271|272|33)|282|257|258|(11:260|263|264|265|266|(0)(0)|269|270|271|272|33)|276|266|(0)(0)|269|270|271|272|33) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:297|298|(3:300|(1:302)|303)(1:358)|304|(1:306)(1:357)|(3:342|343|(1:345)(14:346|347|348|349|350|311|(1:313)|315|316|317|(4:320|(3:322|323|(2:325|326)(1:328))(4:329|(1:331)(1:334)|332|333)|327|318)|335|336|33))|308|309|310|311|(0)|315|316|317|(1:318)|335|336|33) */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x04af, code lost:
        if (r14.equals("GIF") == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x06ad, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x06ae, code lost:
        r2 = r48;
        r5 = r5;
        r7 = r7;
        r15 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x06dd, code lost:
        r28 = r7;
        r2 = r2;
        r5 = r5;
        r15 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0850, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0851, code lost:
        r2 = r2;
        r4 = r4;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0852, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0853, code lost:
        r2 = r48;
        r4 = r4;
        r5 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 31, insn: 0x0403: MOVE  (r44 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r31 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:158:0x03fe */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02d9 A[Catch: JSONException -> 0x03fd, TryCatch #3 {JSONException -> 0x03fd, blocks: (B:83:0x01cb, B:89:0x01f5, B:93:0x020a, B:95:0x0218, B:97:0x021d, B:99:0x0225, B:112:0x02cb, B:114:0x02d9, B:115:0x02e7, B:117:0x02ed, B:118:0x0301, B:120:0x0307, B:122:0x030d, B:124:0x0316, B:128:0x0327, B:133:0x0336, B:134:0x0339, B:131:0x0332, B:103:0x023d, B:105:0x0257, B:107:0x0262, B:111:0x02be, B:108:0x026a, B:110:0x0297, B:88:0x01ef, B:139:0x035b, B:142:0x0375, B:144:0x0385, B:146:0x0393, B:148:0x039c, B:150:0x03aa, B:152:0x03c8, B:154:0x03dd, B:155:0x03ed), top: B:394:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0332 A[Catch: JSONException -> 0x03fd, TryCatch #3 {JSONException -> 0x03fd, blocks: (B:83:0x01cb, B:89:0x01f5, B:93:0x020a, B:95:0x0218, B:97:0x021d, B:99:0x0225, B:112:0x02cb, B:114:0x02d9, B:115:0x02e7, B:117:0x02ed, B:118:0x0301, B:120:0x0307, B:122:0x030d, B:124:0x0316, B:128:0x0327, B:133:0x0336, B:134:0x0339, B:131:0x0332, B:103:0x023d, B:105:0x0257, B:107:0x0262, B:111:0x02be, B:108:0x026a, B:110:0x0297, B:88:0x01ef, B:139:0x035b, B:142:0x0375, B:144:0x0385, B:146:0x0393, B:148:0x039c, B:150:0x03aa, B:152:0x03c8, B:154:0x03dd, B:155:0x03ed), top: B:394:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0336 A[Catch: JSONException -> 0x03fd, TryCatch #3 {JSONException -> 0x03fd, blocks: (B:83:0x01cb, B:89:0x01f5, B:93:0x020a, B:95:0x0218, B:97:0x021d, B:99:0x0225, B:112:0x02cb, B:114:0x02d9, B:115:0x02e7, B:117:0x02ed, B:118:0x0301, B:120:0x0307, B:122:0x030d, B:124:0x0316, B:128:0x0327, B:133:0x0336, B:134:0x0339, B:131:0x0332, B:103:0x023d, B:105:0x0257, B:107:0x0262, B:111:0x02be, B:108:0x026a, B:110:0x0297, B:88:0x01ef, B:139:0x035b, B:142:0x0375, B:144:0x0385, B:146:0x0393, B:148:0x039c, B:150:0x03aa, B:152:0x03c8, B:154:0x03dd, B:155:0x03ed), top: B:394:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x035b A[Catch: JSONException -> 0x03fd, TryCatch #3 {JSONException -> 0x03fd, blocks: (B:83:0x01cb, B:89:0x01f5, B:93:0x020a, B:95:0x0218, B:97:0x021d, B:99:0x0225, B:112:0x02cb, B:114:0x02d9, B:115:0x02e7, B:117:0x02ed, B:118:0x0301, B:120:0x0307, B:122:0x030d, B:124:0x0316, B:128:0x0327, B:133:0x0336, B:134:0x0339, B:131:0x0332, B:103:0x023d, B:105:0x0257, B:107:0x0262, B:111:0x02be, B:108:0x026a, B:110:0x0297, B:88:0x01ef, B:139:0x035b, B:142:0x0375, B:144:0x0385, B:146:0x0393, B:148:0x039c, B:150:0x03aa, B:152:0x03c8, B:154:0x03dd, B:155:0x03ed), top: B:394:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0421 A[Catch: JSONException -> 0x0490, TRY_LEAVE, TryCatch #25 {JSONException -> 0x0490, blocks: (B:160:0x0416, B:164:0x0421, B:174:0x0466), top: B:394:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05ae A[Catch: JSONException -> 0x05c6, TryCatch #1 {JSONException -> 0x05c6, blocks: (B:222:0x05a3, B:224:0x05ae, B:226:0x05b6, B:228:0x05bd, B:229:0x05c0, B:211:0x054c, B:218:0x0576, B:220:0x057c, B:221:0x0590), top: B:390:0x0501 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05bd A[Catch: JSONException -> 0x05c6, TryCatch #1 {JSONException -> 0x05c6, blocks: (B:222:0x05a3, B:224:0x05ae, B:226:0x05b6, B:228:0x05bd, B:229:0x05c0, B:211:0x054c, B:218:0x0576, B:220:0x057c, B:221:0x0590), top: B:390:0x0501 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0691 A[Catch: JSONException -> 0x06ad, TryCatch #11 {JSONException -> 0x06ad, blocks: (B:259:0x066c, B:261:0x0684, B:263:0x0691, B:265:0x069b, B:260:0x0672), top: B:407:0x0651 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06b8 A[Catch: JSONException -> 0x06db, TryCatch #15 {JSONException -> 0x06db, blocks: (B:267:0x069f, B:272:0x06b8, B:275:0x06d3), top: B:394:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07b6 A[Catch: JSONException -> 0x0852, TRY_LEAVE, TryCatch #17 {JSONException -> 0x0852, blocks: (B:313:0x07a8, B:315:0x07b6, B:312:0x0799), top: B:418:0x0799 }] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x07cb A[Catch: JSONException -> 0x0850, TryCatch #24 {JSONException -> 0x0850, blocks: (B:317:0x07bb, B:318:0x07c5, B:320:0x07cb, B:322:0x07f9), top: B:428:0x07bb }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0867 A[Catch: JSONException -> 0x0874, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0874, blocks: (B:343:0x0863, B:345:0x0867, B:325:0x0801, B:331:0x083e, B:326:0x0822, B:328:0x0832, B:330:0x0839, B:332:0x0847), top: B:394:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0182  */
    /* JADX WARN: Type inference failed for: r0v93, types: [com.inmobi.media.kd] */
    /* JADX WARN: Type inference failed for: r1v39, types: [com.inmobi.media.E7] */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.graphics.Point] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v129 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v131 */
    /* JADX WARN: Type inference failed for: r2v134 */
    /* JADX WARN: Type inference failed for: r2v135 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.inmobi.media.P7] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v83 */
    /* JADX WARN: Type inference failed for: r4v85 */
    /* JADX WARN: Type inference failed for: r4v86 */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Point] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v100 */
    /* JADX WARN: Type inference failed for: r5v101 */
    /* JADX WARN: Type inference failed for: r5v102 */
    /* JADX WARN: Type inference failed for: r5v103 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v29, types: [android.graphics.Point] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r5v84 */
    /* JADX WARN: Type inference failed for: r5v85 */
    /* JADX WARN: Type inference failed for: r5v86 */
    /* JADX WARN: Type inference failed for: r5v87 */
    /* JADX WARN: Type inference failed for: r5v88 */
    /* JADX WARN: Type inference failed for: r5v89 */
    /* JADX WARN: Type inference failed for: r5v93 */
    /* JADX WARN: Type inference failed for: r5v94 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.inmobi.media.D7 a(org.json.JSONObject r49, java.lang.String r50, java.lang.String r51) {
        /*
            Method dump skipped, instructions count: 2352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.a(org.json.JSONObject, java.lang.String, java.lang.String):com.inmobi.media.D7");
    }

    public final void b(D7 d72, JSONObject jSONObject) {
        String str;
        String str2 = "";
        boolean z10 = false;
        if (jSONObject.isNull("assetOnclick")) {
            str = "";
        } else {
            JSONObject optJSONObject = jSONObject.optJSONObject("assetOnclick");
            if (optJSONObject != null && !optJSONObject.isNull("itemUrl")) {
                str = jSONObject.getJSONObject("assetOnclick").getString("itemUrl");
                kotlin.jvm.internal.r.f(str, "getString(...)");
                z10 = true;
            } else {
                InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
                if (interfaceC0879f5 != null) {
                    kotlin.jvm.internal.r.f("P7", "TAG");
                    ((C0894g5) interfaceC0879f5).b("P7", "Missing itemUrl on asset " + jSONObject);
                }
                str = "";
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("assetOnclick");
            if (optJSONObject2 == null || !optJSONObject2.isNull("action")) {
                str2 = jSONObject.getJSONObject("assetOnclick").getString("action");
                kotlin.jvm.internal.r.f(str2, "getString(...)");
                z10 = true;
            }
        }
        d72.b(str);
        kotlin.jvm.internal.r.g(str2, "<set-?>");
        d72.f21392h = str2;
        d72.f21390f = z10;
    }

    public final Point b(JSONObject jSONObject, Point point) {
        try {
            JSONObject i10 = i(jSONObject);
            if (i10.isNull("finalGeometry")) {
                return point;
            }
            JSONArray jSONArray = i10.getJSONArray("finalGeometry");
            Point point2 = new Point();
            point2.x = a(jSONArray.getInt(0));
            point2.y = a(jSONArray.getInt(1));
            return point2;
        } catch (JSONException unused) {
            return point;
        }
    }

    public final Point b(JSONObject jSONObject) {
        JSONObject i10;
        Point point = new Point();
        try {
            i10 = i(jSONObject);
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetDimensions - ")));
            }
        }
        if (i10.isNull("geometry")) {
            return point;
        }
        JSONArray jSONArray = i10.getJSONArray("geometry");
        point.x = a(jSONArray.getInt(2));
        point.y = a(jSONArray.getInt(3));
        return point;
    }

    public static String b(String str) {
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String upperCase = str.toUpperCase(US);
        kotlin.jvm.internal.r.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(upperCase.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, upperCase, i10);
        switch (a10.hashCode()) {
            case -2084521848:
                if (a10.equals("DOWNLOAD")) {
                    return a10;
                }
                break;
            case -1038134325:
                if (a10.equals("EXTERNAL")) {
                    return a10;
                }
                break;
            case 69805756:
                if (a10.equals("INAPP")) {
                    return a10;
                }
                break;
            case 1411860198:
                if (a10.equals("DEEPLINK")) {
                    return a10;
                }
                break;
            case 1568475786:
                if (a10.equals("EMBEDDED")) {
                    return a10;
                }
                break;
        }
        return "EXTERNAL";
    }

    public final K7 b(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) {
        JSONObject optJSONObject;
        String str;
        String str2;
        String a10;
        String str3;
        String str4;
        String str5;
        String str6;
        String a11;
        int i10;
        String a12;
        String str7 = "straight";
        String str8 = "#ff000000";
        if (jSONObject.isNull("border") || (optJSONObject = jSONObject.optJSONObject("border")) == null || optJSONObject.isNull("style")) {
            str5 = "straight";
            str3 = "#ff000000";
            str4 = "none";
        } else {
            String string = optJSONObject.getString("style");
            kotlin.jvm.internal.r.f(string, "getString(...)");
            String e10 = e(string);
            if (!optJSONObject.isNull("corner")) {
                String string2 = optJSONObject.getString("corner");
                kotlin.jvm.internal.r.f(string2, "getString(...)");
                str7 = d(string2);
            }
            if (optJSONObject.isNull(b9.h.S)) {
                str = e10;
                str2 = str7;
                a10 = "#ff000000";
            } else {
                String string3 = optJSONObject.getString(b9.h.S);
                kotlin.jvm.internal.r.f(string3, "getString(...)");
                int length = string3.length() - 1;
                int i11 = 0;
                boolean z10 = false;
                while (true) {
                    str = e10;
                    if (i11 > length) {
                        str2 = str7;
                        break;
                    }
                    str2 = str7;
                    boolean z11 = kotlin.jvm.internal.r.i(string3.charAt(!z10 ? i11 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i11++;
                    } else {
                        e10 = str;
                        str7 = str2;
                        z10 = true;
                    }
                    e10 = str;
                    str7 = str2;
                }
                a10 = AbstractC0926i7.a(length, 1, string3, i11);
            }
            str3 = a10;
            str4 = str;
            str5 = str2;
        }
        if (jSONObject.isNull("backgroundColor")) {
            a11 = "#00000000";
            str6 = "#ff000000";
        } else {
            String string4 = jSONObject.getString("backgroundColor");
            kotlin.jvm.internal.r.f(string4, "getString(...)");
            int length2 = string4.length() - 1;
            boolean z12 = false;
            int i12 = 0;
            while (true) {
                if (i12 > length2) {
                    str6 = str8;
                    break;
                }
                str6 = str8;
                boolean z13 = kotlin.jvm.internal.r.i(string4.charAt(!z12 ? i12 : length2), 32) <= 0;
                if (z12) {
                    if (!z13) {
                        break;
                    }
                    length2--;
                } else if (z13) {
                    i12++;
                } else {
                    str8 = str6;
                    z12 = true;
                }
                str8 = str6;
            }
            a11 = AbstractC0926i7.a(length2, 1, string4, i12);
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(b9.h.K0);
        try {
            String string5 = jSONObject2.getString("size");
            kotlin.jvm.internal.r.f(string5, "getString(...)");
            int parseDouble = (int) Double.parseDouble(string5);
            if (jSONObject2.isNull(b9.h.S)) {
                a12 = str6;
                i10 = parseDouble;
            } else {
                String string6 = jSONObject2.getString(b9.h.S);
                kotlin.jvm.internal.r.f(string6, "getString(...)");
                int length3 = string6.length() - 1;
                boolean z14 = false;
                int i13 = 0;
                while (true) {
                    if (i13 > length3) {
                        i10 = parseDouble;
                        break;
                    }
                    i10 = parseDouble;
                    boolean z15 = kotlin.jvm.internal.r.i(string6.charAt(!z14 ? i13 : length3), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            break;
                        }
                        length3--;
                    } else if (z15) {
                        i13++;
                    } else {
                        parseDouble = i10;
                        z14 = true;
                    }
                    parseDouble = i10;
                }
                a12 = AbstractC0926i7.a(length3, 1, string6, i13);
            }
            ArrayList arrayList = new ArrayList();
            if (jSONObject2.isNull("style")) {
                arrayList.add("none");
            } else {
                int length4 = jSONObject2.getJSONArray("style").length();
                if (length4 == 0) {
                    arrayList.add("none");
                } else {
                    for (int i14 = 0; i14 < length4; i14++) {
                        String string7 = jSONObject2.getJSONArray("style").getString(i14);
                        kotlin.jvm.internal.r.f(string7, "getString(...)");
                        arrayList.add(j(string7));
                    }
                }
            }
            return new K7(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, str4, str5, str3, a11, i10, a12, arrayList, new C1032p8(q(jSONObject.optJSONObject("startOffset")), q(jSONObject.optJSONObject("timerDuration"))));
        } catch (NumberFormatException e11) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("P7", "TAG");
                ((C0894g5) interfaceC0879f5).b("P7", "Failure in building text asset! Text size should be an integer");
            }
            JSONException jSONException = new JSONException(e11.getMessage());
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e11);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            throw jSONException;
        }
    }

    public final void a(D7 d72, JSONObject jSONObject) {
        String string;
        boolean z10;
        boolean z11 = true;
        String str = "";
        if (jSONObject.isNull("itemUrl")) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("P7", "TAG");
                ((C0894g5) interfaceC0879f5).b("P7", "Missing itemUrl on publisher onClick");
            }
            z10 = false;
            string = "";
        } else {
            string = jSONObject.getString("itemUrl");
            kotlin.jvm.internal.r.f(string, "getString(...)");
            z10 = true;
        }
        if (jSONObject.isNull("action")) {
            z11 = z10;
        } else {
            str = jSONObject.getString("action");
            kotlin.jvm.internal.r.f(str, "getString(...)");
        }
        d72.b(string);
        String optString = jSONObject.optString("fallbackUrl");
        kotlin.jvm.internal.r.f(optString, "optString(...)");
        d72.a(optString);
        kotlin.jvm.internal.r.g(str, "<set-?>");
        d72.f21392h = str;
        d72.f21390f = z11;
        d72.f21405u = jSONObject.optString("appBundleId");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0087 A[Catch: JSONException -> 0x00eb, TRY_LEAVE, TryCatch #2 {JSONException -> 0x00eb, blocks: (B:5:0x0012, B:10:0x0027, B:11:0x002b, B:13:0x0030, B:16:0x003a, B:19:0x0044, B:22:0x004e, B:25:0x0058, B:37:0x0080, B:40:0x0087, B:41:0x008b, B:46:0x00a0, B:48:0x00a4, B:49:0x00ae, B:28:0x0062, B:31:0x006c, B:34:0x0076, B:51:0x00c0, B:56:0x00cc, B:58:0x00d0, B:7:0x001a), top: B:69:0x0012, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.String r8, org.json.JSONObject r9) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.a(java.lang.String, org.json.JSONObject):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0166, code lost:
        if (r11.equals("load") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x016f, code lost:
        if (r11.equals("client_fill") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x017d, code lost:
        if (r11.equals("complete") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0187, code lost:
        if (r11.equals("unmute") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0190, code lost:
        if (r11.equals("resume") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x019a, code lost:
        if (r11.equals("thirdQuartile") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01a3, code lost:
        if (r11.equals("midpoint") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01a6, code lost:
        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007b, code lost:
        if (r10 == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x015d, code lost:
        if (r11.equals("mute") == false) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.inmobi.media.C1102u8 a(int r18, java.lang.String r19, org.json.JSONObject r20) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.a(int, java.lang.String, org.json.JSONObject):com.inmobi.media.u8");
    }

    public final InterfaceC0962kd a(JSONObject jSONObject, String str, D7 d72) {
        boolean x10;
        AdConfig.VastVideoConfig vastVideo;
        x10 = kotlin.text.u.x(k(jSONObject), "VIDEO", true);
        if (x10) {
            try {
                if (jSONObject.isNull("assetValue")) {
                    return null;
                }
                if (d72 instanceof C8) {
                    Object obj = ((C8) d72).f21389e;
                    if (obj instanceof InterfaceC0962kd) {
                        return (InterfaceC0962kd) obj;
                    }
                    return null;
                }
                AdConfig adConfig = this.f21839m;
                if (adConfig == null || (vastVideo = adConfig.getVastVideo()) == null) {
                    return null;
                }
                return new C0872ed(vastVideo, this.f21840n).a(str);
            } catch (JSONException e10) {
                InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting videoDescriptor - ")));
                }
            }
        }
        return null;
    }

    public final Point a(JSONObject jSONObject, Point point) {
        try {
            JSONObject i10 = i(jSONObject);
            if (i10.isNull("finalGeometry")) {
                return point;
            }
            JSONArray jSONArray = i10.getJSONArray("finalGeometry");
            Point point2 = new Point();
            point2.x = a(jSONArray.getInt(2));
            point2.y = a(jSONArray.getInt(3));
            return point2;
        } catch (JSONException unused) {
            return point;
        }
    }

    public final int a(JSONObject jSONObject, boolean z10) {
        try {
            JSONObject c10 = c(jSONObject);
            String str = z10 ? "delay" : "hideAfterDelay";
            if (c10.isNull(str)) {
                return -1;
            }
            int i10 = c10.getInt(str);
            if (3 != e(jSONObject)) {
                if (4 != e(jSONObject)) {
                    return -1;
                }
                if (i10 != 0) {
                    if (1 > i10 || i10 >= 101) {
                        return -1;
                    }
                    int[] iArr = {25, 50, 75, 100};
                    double d10 = Double.MAX_VALUE;
                    int i11 = -1;
                    for (int i12 = 0; i12 < 4; i12++) {
                        int i13 = i10 - iArr[i12];
                        double d11 = i13 * i13;
                        if (d11 < d10) {
                            i11 = i12;
                            d10 = d11;
                        }
                    }
                    return iArr[i11];
                }
            }
            return i10;
        } catch (JSONException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21840n;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("P7", D0.a(e10, AbstractC0940j6.a("P7", "TAG", "Exception while getting assetDisplayOnDelay - ")));
                return -1;
            }
            return -1;
        }
    }

    public static byte a(String str) {
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String upperCase = str.toUpperCase(US);
        kotlin.jvm.internal.r.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(upperCase.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String a10 = AbstractC0926i7.a(length, 1, upperCase, i10);
        return (!kotlin.jvm.internal.r.b(a10, "NONE") && kotlin.jvm.internal.r.b(a10, "EXIT")) ? (byte) 1 : (byte) 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x013f, code lost:
        if (r6.equals("aspectFill") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0146, code lost:
        if (r6.equals("fill") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x014f, code lost:
        if (r6.equals("aspectFit") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0152, code lost:
        r25 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.inmobi.media.E7 a(android.graphics.Point r32, android.graphics.Point r33, android.graphics.Point r34, android.graphics.Point r35, org.json.JSONObject r36) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.a(android.graphics.Point, android.graphics.Point, android.graphics.Point, android.graphics.Point, org.json.JSONObject):com.inmobi.media.E7");
    }

    public final C1032p8 a(JSONObject jSONObject) {
        return new C1032p8(q(jSONObject.optJSONObject("startOffset")), q(jSONObject.optJSONObject("timerDuration")));
    }
}
