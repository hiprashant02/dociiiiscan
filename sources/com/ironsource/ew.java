package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o2;
import com.ironsource.q7;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes4.dex */
public class ew<Smash extends q7<?>> {

    /* renamed from: d  reason: collision with root package name */
    q7<?> f24275d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f24276e;

    /* renamed from: f  reason: collision with root package name */
    private final int f24277f;

    /* renamed from: h  reason: collision with root package name */
    fw f24279h;

    /* renamed from: a  reason: collision with root package name */
    ConcurrentHashMap<String, CopyOnWriteArrayList<Smash>> f24272a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private String f24273b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f24274c = "";

    /* renamed from: g  reason: collision with root package name */
    private final Timer f24278g = new Timer();

    /* renamed from: i  reason: collision with root package name */
    private final int f24280i = 5;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f24281a;

        a(String str) {
            this.f24281a = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("removing waterfall with id " + this.f24281a + " from memory");
                ew.this.f24272a.remove(this.f24281a);
                ironLog.verbose("waterfall size is currently " + ew.this.f24272a.size());
            } finally {
                cancel();
            }
        }
    }

    public ew(List<String> list, int i10, fw fwVar) {
        this.f24276e = list;
        this.f24277f = i10;
        this.f24279h = fwVar;
    }

    private void a() {
        for (Smash smash : b()) {
            if (!smash.equals(this.f24275d)) {
                smash.M();
            }
        }
    }

    private synchronized boolean e() {
        boolean z10;
        q7<?> q7Var = this.f24275d;
        if (q7Var != null && q7Var.C()) {
            if (this.f24275d.h().equals(this.f24274c)) {
                z10 = true;
            }
        }
        z10 = false;
        return z10;
    }

    public List<Smash> b() {
        CopyOnWriteArrayList<Smash> copyOnWriteArrayList = this.f24272a.get(this.f24273b);
        return copyOnWriteArrayList == null ? new CopyOnWriteArrayList() : copyOnWriteArrayList;
    }

    public String c() {
        return this.f24273b;
    }

    public q7<?> d() {
        return this.f24275d;
    }

    public void a(o2.a aVar, CopyOnWriteArrayList<Smash> copyOnWriteArrayList, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("updating new waterfall with id " + str);
        a();
        if (aVar == o2.a.AUTOMATIC_LOAD_WHILE_SHOW || aVar == o2.a.MANUAL_WITH_LOAD_ON_SHOW) {
            this.f24272a.put(str, copyOnWriteArrayList);
            if (!TextUtils.isEmpty(this.f24274c)) {
                if (e()) {
                    ironLog.verbose("ad from previous waterfall " + this.f24274c + " is still showing - the current waterfall " + this.f24273b + " will be deleted instead");
                    String str2 = this.f24273b;
                    this.f24273b = this.f24274c;
                    this.f24274c = str2;
                }
                this.f24278g.schedule(new a(this.f24274c), this.f24277f);
            }
        } else {
            this.f24272a.clear();
            this.f24272a.put(str, copyOnWriteArrayList);
        }
        this.f24274c = this.f24273b;
        this.f24273b = str;
        if (this.f24272a.size() > 5) {
            this.f24279h.a(this.f24272a.size());
        }
    }

    public synchronized void b(q7<?> q7Var) {
        IronLog.INTERNAL.verbose();
        this.f24275d = q7Var;
    }

    public synchronized void a(q7<?> q7Var) {
        IronLog.INTERNAL.verbose();
        q7<?> q7Var2 = this.f24275d;
        if (q7Var2 != null && !q7Var2.equals(q7Var)) {
            this.f24275d.M();
        }
    }

    public boolean a(AdapterBaseInterface adapterBaseInterface, IronSource.AD_UNIT ad_unit, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null && (adapterBaseInterface instanceof AdapterSettingsInterface) && ((AdapterSettingsInterface) adapterBaseInterface).isUsingActivityBeforeImpression(ad_unit)) {
            ironLog.verbose(str + " - is using activity before impression and activity is null");
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0038, code lost:
        if (r0.f24276e.contains(r3) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
        if (r0.f24275d.n().equals(r3) == false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0049 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:29:0x0049, B:6:0x0008, B:8:0x000d, B:11:0x0012, B:13:0x0016, B:16:0x001d, B:18:0x0021, B:21:0x002e, B:23:0x0032, B:25:0x003a), top: B:35:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean a(com.ironsource.o2.a r1, java.lang.String r2, java.lang.String r3, com.ironsource.mediationsdk.LoadWhileShowSupportState r4, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface r5, com.ironsource.mediationsdk.IronSource.AD_UNIT r6) {
        /*
            r0 = this;
            monitor-enter(r0)
            boolean r5 = r0.a(r5, r6, r2)     // Catch: java.lang.Throwable -> L61
            if (r5 == 0) goto L8
            goto L46
        L8:
            com.ironsource.o2$a r5 = com.ironsource.o2.a.AUTOMATIC_LOAD_WHILE_SHOW     // Catch: java.lang.Throwable -> L61
            r6 = 1
            if (r1 == r5) goto L12
            com.ironsource.o2$a r5 = com.ironsource.o2.a.MANUAL_WITH_LOAD_ON_SHOW     // Catch: java.lang.Throwable -> L61
            if (r1 == r5) goto L12
            goto L47
        L12:
            com.ironsource.q7<?> r1 = r0.f24275d     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto L47
            boolean r1 = r1.C()     // Catch: java.lang.Throwable -> L61
            if (r1 != 0) goto L1d
            goto L47
        L1d:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r1 = com.ironsource.mediationsdk.LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK     // Catch: java.lang.Throwable -> L61
            if (r4 != r1) goto L2e
            com.ironsource.q7<?> r1 = r0.f24275d     // Catch: java.lang.Throwable -> L61
            java.lang.String r1 = r1.c()     // Catch: java.lang.Throwable -> L61
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto L2e
            goto L46
        L2e:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r1 = com.ironsource.mediationsdk.LoadWhileShowSupportState.NONE     // Catch: java.lang.Throwable -> L61
            if (r4 == r1) goto L3a
            java.util.List<java.lang.String> r1 = r0.f24276e     // Catch: java.lang.Throwable -> L61
            boolean r1 = r1.contains(r3)     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto L47
        L3a:
            com.ironsource.q7<?> r1 = r0.f24275d     // Catch: java.lang.Throwable -> L61
            java.lang.String r1 = r1.n()     // Catch: java.lang.Throwable -> L61
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto L47
        L46:
            r6 = 0
        L47:
            if (r6 != 0) goto L5f
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r3.<init>()     // Catch: java.lang.Throwable -> L61
            r3.append(r2)     // Catch: java.lang.Throwable -> L61
            java.lang.String r2 = " will not be added to the auction request"
            r3.append(r2)     // Catch: java.lang.Throwable -> L61
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L61
            r1.verbose(r2)     // Catch: java.lang.Throwable -> L61
        L5f:
            monitor-exit(r0)
            return r6
        L61:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ew.a(com.ironsource.o2$a, java.lang.String, java.lang.String, com.ironsource.mediationsdk.LoadWhileShowSupportState, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface, com.ironsource.mediationsdk.IronSource$AD_UNIT):boolean");
    }
}
