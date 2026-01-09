package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class Da extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public static final Da f21413a = new Da();

    public Da() {
        super(1);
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
                        C1141x5 incident = (C1141x5) obj2;
                        B6 b62 = Ea.f21467a;
                        kotlin.jvm.internal.r.g(incident, "incident");
                        if (!(incident instanceof C0907h3) && !(incident instanceof zd)) {
                            if (Ea.f21471e.getANRConfig().getAppExitReason().getReportToLogs() && (incident instanceof C0815b1)) {
                                new E5(Ea.f21471e.getANRConfig().getAppExitReason().getIncompleteLogThresholdTime()).a(incident.f21953a, incident.a(), ((C0815b1) incident).f22258g, incident.f21954b);
                                break;
                            }
                        } else {
                            Iterator it3 = AbstractC0939j5.a().iterator();
                            while (it3.hasNext()) {
                                C1119vb c1119vb = (C1119vb) it3.next();
                                B6 logLevel = B6.f21329c;
                                String message = "TYPE - " + incident.f21953a + ", TIMESTAMP - " + incident.f21954b + ", PAYLOAD - " + incident.a();
                                c1119vb.getClass();
                                kotlin.jvm.internal.r.g(logLevel, "logLevel");
                                kotlin.jvm.internal.r.g("LOGGER CRASH", "tag");
                                kotlin.jvm.internal.r.g(message, "message");
                                c1119vb.f23055a.a(logLevel, "LOGGER CRASH", message);
                                if (incident instanceof C0907h3) {
                                    c1119vb.f23055a.b();
                                }
                            }
                            break;
                        }
                    }
                    break;
            }
        } else {
            B6 b63 = Ea.f21467a;
            Iterator it4 = AbstractC0939j5.a().iterator();
            while (it4.hasNext()) {
                C1119vb c1119vb2 = (C1119vb) it4.next();
                B6 logLevel2 = B6.f21329c;
                String message2 = "SYSTEM SHUTDOWN RECEIVED - " + i10;
                c1119vb2.getClass();
                kotlin.jvm.internal.r.g(logLevel2, "logLevel");
                kotlin.jvm.internal.r.g("LOGGER CRASH", "tag");
                kotlin.jvm.internal.r.g(message2, "message");
                c1119vb2.f23055a.a(logLevel2, "LOGGER CRASH", message2);
                c1119vb2.f23055a.b();
            }
            AtomicBoolean atomicBoolean = Ea.f21469c;
            atomicBoolean.set(false);
            C0911h7 f10 = Kb.f();
            Da da2 = Ea.f21473g;
            f10.a(da2);
            Ea.f21468b = null;
            atomicBoolean.set(false);
            Kb.f().a(da2);
            Ea.f21468b = null;
        }
        return xj.e0.f54843a;
    }
}
