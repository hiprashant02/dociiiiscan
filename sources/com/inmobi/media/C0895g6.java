package com.inmobi.media;

import com.google.android.gms.measurement.AppMeasurement;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.media.C0895g6;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.g6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0895g6 implements O9 {

    /* renamed from: a  reason: collision with root package name */
    public CrashConfig f22486a;

    /* renamed from: b  reason: collision with root package name */
    public C0893g4 f22487b;

    /* renamed from: c  reason: collision with root package name */
    public final C1155y5 f22488c;

    /* renamed from: d  reason: collision with root package name */
    public final C0880f6 f22489d;

    public C0895g6(CrashConfig crashConfig) {
        kotlin.jvm.internal.r.g(crashConfig, "crashConfig");
        this.f22486a = crashConfig;
        this.f22488c = new C1155y5(crashConfig);
        this.f22489d = new C0880f6(this);
    }

    public final void a(C1141x5 c1141x5) {
        C1113v5 c10 = Db.c();
        long eventTTL = this.f22486a.getEventTTL();
        c10.getClass();
        c10.a("ts<?", new String[]{String.valueOf(System.currentTimeMillis() - (eventTTL * 1000))});
        kotlin.jvm.internal.r.f("e4", "TAG");
        C1113v5 c11 = Db.c();
        c11.getClass();
        int a10 = (R1.a((R1) c11) + 1) - this.f22486a.getMaxEventsToPersist();
        if (a10 > 0) {
            Db.c().a(a10);
        }
        Db.c().a(c1141x5);
    }

    public final void b(C1141x5 incident) {
        kotlin.jvm.internal.r.g(incident, "incident");
        if (Xc.a(incident)) {
            CrashConfig.ANRConfig aNRConfig = this.f22486a.getANRConfig();
            if ((incident instanceof C0815b1) && E3.f21428a.z() && aNRConfig.getAppExitReason().getUseForReporting() && this.f22488c.f23124d.a()) {
                kotlin.jvm.internal.r.g("ANREvent", "<set-?>");
                incident.f21953a = "ANREvent";
                a(incident);
            } else if ((incident instanceof zd) && aNRConfig.getWatchdog().getUseForReporting() && this.f22488c.f23123c.a()) {
                a(incident);
            } else if (!(incident instanceof C0907h3)) {
                return;
            } else {
                if (this.f22486a.getCrashConfig().getEnabled() && this.f22488c.f23121a.a()) {
                    a(incident);
                }
            }
            Runnable runnable = new Runnable() { // from class: af.r5
                @Override // java.lang.Runnable
                public final void run() {
                    C0895g6.b(C0895g6.this);
                }
            };
            kotlin.jvm.internal.r.g(runnable, "runnable");
            Xc.f22080a.execute(runnable);
        }
    }

    public final void c() {
        Runnable runnable = new Runnable() { // from class: af.t5
            @Override // java.lang.Runnable
            public final void run() {
                C0895g6.a(C0895g6.this);
            }
        };
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        kotlin.jvm.internal.r.g(runnable, "runnable");
        Xc.f22080a.execute(runnable);
        Kb.f().a(new int[]{2, 1, 152, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 151}, this.f22489d);
    }

    public static final void a(C0895g6 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f22487b = new C0893g4(Db.c(), this$0, this$0.f22486a.getEventConfig(), null);
        C1113v5 c10 = Db.c();
        c10.getClass();
        if (R1.a((R1) c10) > 0) {
            this$0.b();
        }
    }

    public final void a(final C0846d2 incident) {
        kotlin.jvm.internal.r.g(incident, "incident");
        if (this.f22486a.getCatchConfig().getEnabled() && this.f22488c.f23122b.a()) {
            Runnable runnable = new Runnable() { // from class: af.s5
                @Override // java.lang.Runnable
                public final void run() {
                    C0895g6.a(C0895g6.this, incident);
                }
            };
            ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
            kotlin.jvm.internal.r.g(runnable, "runnable");
            Xc.f22080a.execute(runnable);
        }
    }

    public static final void a(C0895g6 this$0, C0846d2 incident) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(incident, "$incident");
        this$0.a((C1141x5) incident);
        this$0.b();
    }

    public static final void b(C0895g6 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.b();
    }

    @Override // com.inmobi.media.O9
    public final C0878f4 a() {
        int a10;
        String str;
        int p10 = E3.f21428a.p();
        int i10 = 1;
        if (p10 == 0) {
            a10 = this.f22486a.getMobileConfig().a();
        } else if (p10 != 1) {
            a10 = this.f22486a.getMobileConfig().a();
        } else {
            a10 = this.f22486a.getWifiConfig().a();
        }
        ArrayList b10 = Db.c().b(a10);
        if (b10.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = b10.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((C1141x5) it2.next()).f21955c));
        }
        try {
            HashMap hashMap = new HashMap(E3.f21428a.a(false));
            hashMap.put("im-accid", Kb.b());
            hashMap.put("version", "2.0.0");
            hashMap.put("component", AppMeasurement.CRASH_ORIGIN);
            hashMap.put("mk-version", Lb.a());
            hashMap.putAll(C0830c1.f22297e);
            hashMap.put("tp", Lb.d());
            String f10 = Lb.f();
            if (f10 == null) {
                f10 = "";
            }
            hashMap.put("tpVer", f10);
            JSONObject jSONObject = new JSONObject(hashMap);
            JSONArray jSONArray = new JSONArray();
            Iterator it3 = b10.iterator();
            while (it3.hasNext()) {
                C1141x5 c1141x5 = (C1141x5) it3.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("eventId", c1141x5.f23106e);
                jSONObject2.put("eventType", c1141x5.f21953a);
                String a11 = c1141x5.a();
                int length = a11.length() - i10;
                int i11 = 0;
                boolean z10 = false;
                while (i11 <= length) {
                    boolean z11 = kotlin.jvm.internal.r.i(a11.charAt(!z10 ? i11 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i11++;
                    } else {
                        z10 = true;
                    }
                }
                if (a11.subSequence(i11, length + 1).toString().length() > 0) {
                    jSONObject2.put("crash_report", c1141x5.a());
                }
                jSONObject2.put("ts", c1141x5.f21954b);
                jSONArray.put(jSONObject2);
                i10 = 1;
            }
            jSONObject.put(AppMeasurement.CRASH_ORIGIN, jSONArray);
            str = jSONObject.toString();
        } catch (JSONException unused) {
            str = null;
        }
        if (str != null) {
            return new C0878f4(arrayList, str);
        }
        return null;
    }

    public final void b() {
        xj.e0 e0Var;
        C0848d4 eventConfig = this.f22486a.getEventConfig();
        eventConfig.f22382k = this.f22486a.getUrl();
        C0893g4 c0893g4 = this.f22487b;
        if (c0893g4 != null) {
            kotlin.jvm.internal.r.g(eventConfig, "eventConfig");
            c0893g4.f22483i = eventConfig;
            e0Var = xj.e0.f54843a;
        } else {
            e0Var = null;
        }
        if (e0Var == null) {
            this.f22487b = new C0893g4(Db.c(), this, eventConfig, null);
        }
        C0893g4 c0893g42 = this.f22487b;
        if (c0893g42 != null) {
            C0848d4 c0848d4 = c0893g42.f22483i;
            if (c0893g42.f22480f.get() || c0848d4 == null) {
                return;
            }
            c0893g42.a(c0848d4.f22374c, false);
        }
    }
}
