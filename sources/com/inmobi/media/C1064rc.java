package com.inmobi.media;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.rc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1064rc {

    /* renamed from: a  reason: collision with root package name */
    public final S0 f22898a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22899b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22900c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22901d;

    /* renamed from: e  reason: collision with root package name */
    public String f22902e;

    public C1064rc(S0 s02, String str, String str2, String markupType) {
        kotlin.jvm.internal.r.g(markupType, "markupType");
        this.f22898a = s02;
        this.f22899b = str;
        this.f22900c = str2;
        this.f22901d = markupType;
    }

    public final LinkedHashMap a() {
        Boolean bool;
        String m10;
        String q10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        S0 s02 = this.f22898a;
        if (s02 != null && (q10 = s02.f21943a.q()) != null) {
            linkedHashMap.put("adType", q10);
        }
        S0 s03 = this.f22898a;
        if (s03 != null) {
            linkedHashMap.put("plId", Long.valueOf(s03.f21943a.I().l()));
        }
        S0 s04 = this.f22898a;
        if (s04 != null && (m10 = s04.f21943a.I().m()) != null) {
            linkedHashMap.put("plType", m10);
        }
        S0 s05 = this.f22898a;
        String str = null;
        if (s05 != null) {
            C1136x0 y10 = s05.f21943a.y();
            if (y10 != null) {
                bool = y10.o();
            } else {
                bool = null;
            }
            if (bool != null) {
                linkedHashMap.put("isRewarded", bool);
            }
        }
        String str2 = this.f22900c;
        if (str2 != null) {
            linkedHashMap.put(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, str2);
        }
        String str3 = this.f22899b;
        if (str3 != null) {
            linkedHashMap.put("creativeType", str3);
        }
        linkedHashMap.put("markupType", this.f22901d);
        String str4 = this.f22902e;
        if (str4 != null) {
            str = str4;
        } else {
            kotlin.jvm.internal.r.x("triggerSource");
        }
        linkedHashMap.put("trigger", str);
        S0 s06 = this.f22898a;
        if (s06 != null && s06.a().length() > 0) {
            linkedHashMap.put("metadataBlob", this.f22898a.a());
        }
        return linkedHashMap;
    }

    public final void b() {
        C1078sc c1078sc;
        AtomicBoolean atomicBoolean;
        S0 s02 = this.f22898a;
        if (s02 != null && (c1078sc = s02.f21944b) != null && (atomicBoolean = c1078sc.f22924a) != null && atomicBoolean.getAndSet(true)) {
            return;
        }
        a().put("networkType", E3.q());
        a().put("errorCode", (short) 2180);
        LinkedHashMap a10 = a();
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("AdImpressionSuccessful", a10, EnumC0991mc.f22736a);
    }

    public final void c() {
        C1078sc c1078sc;
        AtomicBoolean atomicBoolean;
        S0 s02 = this.f22898a;
        if (s02 != null && (c1078sc = s02.f21944b) != null && (atomicBoolean = c1078sc.f22924a) != null && atomicBoolean.getAndSet(true)) {
            return;
        }
        a().put("networkType", E3.q());
        a().put("errorCode", (short) 2177);
        LinkedHashMap a10 = a();
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("AdImpressionSuccessful", a10, EnumC0991mc.f22736a);
    }

    public final void d() {
        C1078sc c1078sc;
        AtomicBoolean atomicBoolean;
        S0 s02 = this.f22898a;
        if (s02 != null && (c1078sc = s02.f21944b) != null && (atomicBoolean = c1078sc.f22924a) != null && atomicBoolean.getAndSet(true)) {
            return;
        }
        a().put("networkType", E3.q());
        a().put("errorCode", (short) 0);
        LinkedHashMap a10 = a();
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("AdImpressionSuccessful", a10, EnumC0991mc.f22736a);
    }
}
