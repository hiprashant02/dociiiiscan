package com.inmobi.media;

import java.util.Map;
/* renamed from: com.inmobi.media.n6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1000n6 extends kotlin.jvm.internal.s implements jk.p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1015o6 f22768a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1000n6(C1015o6 c1015o6) {
        super(2);
        this.f22768a = c1015o6;
    }

    @Override // jk.p
    public final Object invoke(Object obj, Object obj2) {
        String trackerName = (String) obj;
        Map macros = (Map) obj2;
        kotlin.jvm.internal.r.g(trackerName, "trackerName");
        kotlin.jvm.internal.r.g(macros, "macros");
        Ra ra2 = this.f22768a.f22795d;
        if (ra2 != null) {
            kotlin.jvm.internal.r.g(trackerName, "trackerName");
            kotlin.jvm.internal.r.g(macros, "macros");
            Ya ya2 = ra2.f21940a;
            if (!ya2.f22129e) {
                ya2.a(trackerName, macros);
            }
        }
        return xj.e0.f54843a;
    }
}
