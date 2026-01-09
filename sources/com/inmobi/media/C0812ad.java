package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.ad  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0812ad {

    /* renamed from: h  reason: collision with root package name */
    public static final List f22242h;

    /* renamed from: a  reason: collision with root package name */
    public final int f22243a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22244b;

    /* renamed from: d  reason: collision with root package name */
    public final String f22246d;

    /* renamed from: g  reason: collision with root package name */
    public boolean f22249g;

    /* renamed from: c  reason: collision with root package name */
    public String f22245c = null;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f22247e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f22248f = new ArrayList();

    static {
        List m10;
        m10 = yj.r.m("image/jpeg", "image/png", "image/jpg");
        f22242h = m10;
    }

    public C0812ad(int i10, int i11, String str) {
        this.f22243a = i10;
        this.f22244b = i11;
        this.f22246d = str;
    }

    public final ArrayList a(int i10) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.f22247e.iterator();
        while (it2.hasNext()) {
            Zc zc2 = (Zc) it2.next();
            if (zc2.f22215a == i10) {
                arrayList.add(zc2);
            }
        }
        return arrayList;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f22246d;
            if (str != null) {
                jSONObject.put("id", str);
            }
            jSONObject.put("width", this.f22243a);
            jSONObject.put("height", this.f22244b);
            jSONObject.put("clickThroughUrl", this.f22245c);
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = this.f22247e.iterator();
            while (it2.hasNext()) {
                jSONArray.put(((Zc) it2.next()).toString());
            }
            jSONObject.put("resources", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it3 = this.f22248f.iterator();
            while (it3.hasNext()) {
                jSONArray2.put(((C1102u8) it3.next()).toString());
            }
            jSONObject.put("trackers", jSONArray2);
            String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e10) {
            kotlin.jvm.internal.r.f("ad", "TAG");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return "";
        }
    }

    public final ArrayList a(String trackerEventType) {
        kotlin.jvm.internal.r.g(trackerEventType, "trackerEventType");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.f22248f.iterator();
        while (it2.hasNext()) {
            C1102u8 c1102u8 = (C1102u8) it2.next();
            if (kotlin.jvm.internal.r.b(c1102u8.f23028b, trackerEventType)) {
                arrayList.add(c1102u8);
            }
        }
        return arrayList;
    }
}
