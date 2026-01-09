package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
/* renamed from: com.inmobi.media.f6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0880f6 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0895g6 f22448a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0880f6(C0895g6 c0895g6) {
        super(1);
        this.f22448a = c0895g6;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        C0816b2 it2 = (C0816b2) obj;
        kotlin.jvm.internal.r.g(it2, "it");
        int i10 = it2.f22260a;
        if (i10 != 1 && i10 != 2) {
            switch (i10) {
                case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
                case 151:
                case 152:
                    Map map = it2.f22262c;
                    if (map != null && map.containsKey("data")) {
                        Object obj2 = it2.f22262c.get("data");
                        kotlin.jvm.internal.r.e(obj2, "null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
                        this.f22448a.b((C1141x5) obj2);
                        break;
                    }
                    break;
            }
        } else {
            C0895g6 c0895g6 = this.f22448a;
            C0893g4 c0893g4 = c0895g6.f22487b;
            if (c0893g4 != null) {
                ScheduledExecutorService scheduledExecutorService = c0893g4.f22482h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                c0893g4.f22482h = null;
                c0893g4.f22479e.set(false);
                c0893g4.f22480f.set(true);
                c0893g4.f22481g.clear();
                c0893g4.f22483i = null;
            }
            c0895g6.f22487b = null;
            Kb.f().a(c0895g6.f22489d);
        }
        return xj.e0.f54843a;
    }
}
