package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.hc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0916hc extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public static final C0916hc f22539a = new C0916hc();

    public C0916hc() {
        super(1);
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        Object obj2;
        C0907h3 c0907h3;
        boolean Q;
        Object obj3;
        Object obj4;
        C0816b2 it2 = (C0816b2) obj;
        kotlin.jvm.internal.r.g(it2, "it");
        int i10 = it2.f22260a;
        zd zdVar = null;
        C0815b1 c0815b1 = null;
        if (i10 != 1 && i10 != 2) {
            switch (i10) {
                case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
                    C1051qc c1051qc = C0931ic.f22588i;
                    if (c1051qc != null) {
                        Map map = it2.f22262c;
                        if (map != null) {
                            obj2 = map.get("data");
                        } else {
                            obj2 = null;
                        }
                        if (obj2 instanceof C0907h3) {
                            c0907h3 = (C0907h3) obj2;
                        } else {
                            c0907h3 = null;
                        }
                        c1051qc.a("CrashEventOccurred", c0907h3);
                        if (c0907h3 != null && kotlin.jvm.internal.r.b(new JSONObject(c0907h3.a()).optString("name", ""), "OutOfMemoryError")) {
                            StackTraceElement[] stackTraceElementArr = c0907h3.f22519g;
                            if (stackTraceElementArr == null) {
                                kotlin.jvm.internal.r.x("stackTrace");
                                stackTraceElementArr = null;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            E3 e32 = E3.f21428a;
                            linkedHashMap.put("manufacturer", e32.l());
                            linkedHashMap.put("modelName", e32.n());
                            linkedHashMap.put("osVersion", e32.s());
                            B3 a10 = e32.a();
                            linkedHashMap.put("maxHeapSize", Long.valueOf(a10.f21322a));
                            linkedHashMap.put("freeHeapSize", Long.valueOf(a10.f21323b));
                            linkedHashMap.put("currentHeapSize", Long.valueOf(a10.f21324c));
                            linkedHashMap.put("activeThreads", Integer.valueOf(Thread.activeCount()));
                            Set<Thread> keySet = Thread.getAllStackTraces().keySet();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj5 : keySet) {
                                String name = ((Thread) obj5).getName();
                                kotlin.jvm.internal.r.f(name, "getName(...)");
                                Q = kotlin.text.x.Q(name, "TIM-", false, 2, null);
                                if (Q) {
                                    arrayList.add(obj5);
                                }
                            }
                            linkedHashMap.put("inmobiThreadCount", Integer.valueOf(arrayList.size()));
                            linkedHashMap.put("isSdkInvolved", Boolean.valueOf(Xc.b(stackTraceElementArr)));
                            C0931ic.b("OutOfMemoryEvent", linkedHashMap, EnumC0991mc.f22736a);
                            break;
                        }
                    }
                    break;
                case 151:
                    C1051qc c1051qc2 = C0931ic.f22588i;
                    if (c1051qc2 != null) {
                        Map map2 = it2.f22262c;
                        if (map2 != null) {
                            obj3 = map2.get("data");
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof zd) {
                            zdVar = (zd) obj3;
                        }
                        if (zdVar != null && Xc.a(zdVar) && !E3.f21428a.z()) {
                            c1051qc2.a("MainThreadBlockedEvent", zdVar);
                            break;
                        }
                    }
                    break;
                case 152:
                    C1051qc c1051qc3 = C0931ic.f22588i;
                    if (c1051qc3 != null) {
                        Map map3 = it2.f22262c;
                        if (map3 != null) {
                            obj4 = map3.get("data");
                        } else {
                            obj4 = null;
                        }
                        if (obj4 instanceof C0815b1) {
                            c0815b1 = (C0815b1) obj4;
                        }
                        c1051qc3.a(c0815b1);
                        break;
                    }
                    break;
                default:
                    C0931ic c0931ic = C0931ic.f22580a;
                    break;
            }
        } else {
            C0931ic.f22583d.set(false);
            C0893g4 c0893g4 = C0931ic.f22585f;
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
            C0931ic.f22585f = null;
            C0931ic.f22588i = null;
            Kb.f().a(C0931ic.f22587h);
        }
        return xj.e0.f54843a;
    }
}
