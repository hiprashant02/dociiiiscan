package com.inmobi.media;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes4.dex */
public final class C8 extends D7 {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public int D;
    public int E;
    public HashMap F;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f21357x;

    /* renamed from: y  reason: collision with root package name */
    public final ArrayList f21358y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f21359z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8(String assetId, String assetName, B8 assetStyle, InterfaceC0962kd interfaceC0962kd, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, ArrayList arrayList, boolean z15) {
        super(assetId, assetName, "VIDEO", assetStyle, 16);
        kotlin.jvm.internal.r.g(assetId, "assetId");
        kotlin.jvm.internal.r.g(assetName, "assetName");
        kotlin.jvm.internal.r.g(assetStyle, "assetStyle");
        this.f21357x = z15;
        this.f21389e = interfaceC0962kd;
        kotlin.jvm.internal.r.g("EXTERNAL", "<set-?>");
        this.f21391g = "EXTERNAL";
        this.f21359z = z10;
        this.A = z11;
        this.B = z12;
        this.C = z13;
        this.f21358y = new ArrayList();
        Map map = null;
        this.f21400p = interfaceC0962kd != null ? ((C0947jd) interfaceC0962kd).f22628k : null;
        ArrayList<C1102u8> trackers = interfaceC0962kd != null ? ((C0947jd) interfaceC0962kd).f22625h : null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1102u8 c1102u8 = (C1102u8) it2.next();
                if (kotlin.jvm.internal.r.b("OMID_VIEWABILITY", c1102u8.f23028b)) {
                    map = c1102u8.f23029c;
                    if (!TextUtils.isEmpty(c1102u8.f23030d) && kotlin.jvm.internal.k0.j(trackers)) {
                        trackers.add(c1102u8);
                    }
                } else if (kotlin.jvm.internal.k0.j(trackers)) {
                    trackers.add(c1102u8);
                }
            }
        }
        if (trackers != null) {
            for (C1102u8 c1102u82 : trackers) {
                if (kotlin.jvm.internal.r.b("OMID_VIEWABILITY", c1102u82.f23028b)) {
                    c1102u82.f23029c = map;
                }
            }
        }
        if (trackers != null && !trackers.isEmpty()) {
            kotlin.jvm.internal.r.g(trackers, "trackers");
            this.f21403s.addAll(trackers);
        }
        HashMap hashMap = this.f21404t;
        hashMap.put("placementType", (byte) 0);
        hashMap.put("lastVisibleTimestamp", Integer.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        hashMap.put("visible", bool);
        hashMap.put("seekPosition", 0);
        hashMap.put("didStartPlaying", bool);
        hashMap.put("didPause", bool);
        hashMap.put("didCompleteQ1", bool);
        hashMap.put("didCompleteQ2", bool);
        hashMap.put("didCompleteQ3", bool);
        hashMap.put("didCompleteQ4", bool);
        hashMap.put("didRequestFullScreen", bool);
        hashMap.put("isFullScreen", bool);
        hashMap.put("didImpressionFire", bool);
        hashMap.put("mapViewabilityParams", new HashMap());
        hashMap.put("didSignalVideoCompleted", bool);
        hashMap.put("shouldAutoPlay", Boolean.valueOf(z14));
        hashMap.put("lastMediaVolume", 0);
        hashMap.put("currentMediaVolume", 0);
        hashMap.put("didQ4Fire", bool);
    }

    public final void a(HashMap hashMap) {
        this.F = new HashMap(hashMap);
    }

    public final int b() {
        return this.D;
    }

    public final boolean c() {
        if (this.f21357x) {
            return this.f21359z && !Kb.o();
        }
        return this.f21359z;
    }

    public final void d(int i10) {
        this.E = i10;
    }

    public final void a(C8 source) {
        HashMap hashMap;
        kotlin.jvm.internal.r.g(source, "source");
        this.f21404t.putAll(source.f21404t);
        HashMap hashMap2 = source.F;
        if (hashMap2 != null && (hashMap = this.F) != null) {
            hashMap.putAll(hashMap2);
        }
        ArrayList trackers = source.f21403s;
        kotlin.jvm.internal.r.g(trackers, "trackers");
        this.f21403s.addAll(trackers);
    }

    public final InterfaceC0962kd d() {
        Object obj = this.f21389e;
        if (obj instanceof InterfaceC0962kd) {
            return (InterfaceC0962kd) obj;
        }
        return null;
    }

    public final void c(int i10) {
        this.D = i10;
    }
}
