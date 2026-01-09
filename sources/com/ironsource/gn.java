package com.ironsource;

import android.text.TextUtils;
import com.ironsource.e2;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.p1;
import java.util.Arrays;
/* loaded from: classes4.dex */
public final class gn extends p1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn(o1 adTools, hn adUnitData, in listener) {
        super(adTools, adUnitData, listener, null, 8, null);
        String str;
        String format;
        int b10;
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(listener, "listener");
        Placement g10 = g();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("placement = " + g10);
        if (g10 != null && !TextUtils.isEmpty(g10.getPlacementName())) {
            format = null;
            b10 = 510;
        } else {
            kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
            Object[] objArr = new Object[1];
            if (g10 == null) {
                str = "placement is null";
            } else {
                str = "placement name is empty";
            }
            objArr[0] = str;
            format = String.format("can't load native ad - %s", Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.r.f(format, "format(format, *args)");
            b10 = a2.b(adUnitData.b().a());
        }
        if (format != null) {
            IronLog.API.error(a(format));
            a(b10, format);
        }
    }

    public static final a0 a(gn this$0, b0 adInstanceData, h0 adInstancePayload) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adInstanceData, "adInstanceData");
        kotlin.jvm.internal.r.g(adInstancePayload, "adInstancePayload");
        return new ym(new w2(this$0.f(), e2.b.PROVIDER), adInstanceData, adInstancePayload, new p1.a());
    }

    @Override // com.ironsource.p1
    protected d0 a() {
        return new iy(this);
    }
}
