package com.inmobi.media;

import android.util.SparseArray;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.Map;
/* loaded from: classes4.dex */
public final class Na extends kotlin.jvm.internal.s implements jk.p {

    /* renamed from: a  reason: collision with root package name */
    public static final Na f21768a = new Na();

    public Na() {
        super(2);
    }

    @Override // jk.p
    public final Object invoke(Object obj, Object obj2) {
        String trackerName = (String) obj;
        Map macros = (Map) obj2;
        kotlin.jvm.internal.r.g(trackerName, "trackerName");
        kotlin.jvm.internal.r.g(macros, "macros");
        SparseArray sparseArray = InMobiAdActivity.f21270k;
        kotlin.jvm.internal.r.g(trackerName, "trackerName");
        kotlin.jvm.internal.r.g(macros, "macros");
        Ya ya2 = InMobiAdActivity.f21271l;
        if (ya2 != null) {
            ya2.a(trackerName, macros);
        }
        return xj.e0.f54843a;
    }
}
