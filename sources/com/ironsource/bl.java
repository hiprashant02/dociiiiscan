package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes4.dex */
public class bl {

    /* renamed from: i  reason: collision with root package name */
    private static final String f23732i = "WaterfallLifeCycleHolder";

    /* renamed from: d  reason: collision with root package name */
    private com.ironsource.mediationsdk.r f23736d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f23737e;

    /* renamed from: f  reason: collision with root package name */
    private final int f23738f;

    /* renamed from: a  reason: collision with root package name */
    ConcurrentHashMap<String, CopyOnWriteArrayList<com.ironsource.mediationsdk.r>> f23733a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private String f23734b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f23735c = "";

    /* renamed from: g  reason: collision with root package name */
    private final Timer f23739g = new Timer();

    /* renamed from: h  reason: collision with root package name */
    ConcurrentHashMap<String, AdInfo> f23740h = new ConcurrentHashMap<>();

    /* loaded from: classes4.dex */
    class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f23741a;

        a(String str) {
            this.f23741a = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("removing waterfall with id " + this.f23741a + " from memory");
                bl.this.f23733a.remove(this.f23741a);
                ironLog.verbose("waterfall size is currently " + bl.this.f23733a.size());
                ironLog.verbose("removing adInfo with id " + this.f23741a + " from memory");
                bl.this.f23740h.remove(this.f23741a);
                ironLog.verbose("adInfo size is currently " + bl.this.f23740h.size());
            } finally {
                cancel();
            }
        }
    }

    public bl(List<String> list, int i10) {
        this.f23737e = list;
        this.f23738f = i10;
    }

    private void b() {
        Iterator<com.ironsource.mediationsdk.r> it2 = c().iterator();
        while (it2.hasNext()) {
            com.ironsource.mediationsdk.r next = it2.next();
            if (!next.equals(this.f23736d)) {
                next.q();
            }
        }
    }

    public AdInfo a(String str) {
        if (this.f23740h.containsKey(str)) {
            return this.f23740h.get(str);
        }
        return null;
    }

    public CopyOnWriteArrayList<com.ironsource.mediationsdk.r> c() {
        CopyOnWriteArrayList<com.ironsource.mediationsdk.r> copyOnWriteArrayList = this.f23733a.get(this.f23734b);
        if (copyOnWriteArrayList == null) {
            return new CopyOnWriteArrayList<>();
        }
        return copyOnWriteArrayList;
    }

    public String d() {
        return this.f23734b;
    }

    public int e() {
        return this.f23733a.size();
    }

    public com.ironsource.mediationsdk.r f() {
        return this.f23736d;
    }

    public synchronized boolean g() {
        boolean z10;
        com.ironsource.mediationsdk.r rVar = this.f23736d;
        if (rVar != null) {
            if (rVar.u().equals(this.f23735c)) {
                z10 = true;
            }
        }
        z10 = false;
        return z10;
    }

    public synchronized void a(com.ironsource.mediationsdk.r rVar) {
        IronLog.INTERNAL.verbose();
        com.ironsource.mediationsdk.r rVar2 = this.f23736d;
        if (rVar2 != null && !rVar2.equals(rVar)) {
            this.f23736d.q();
        }
        this.f23736d = rVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        if (r5.f23737e.contains(r6.j()) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        if (r5.f23736d.j().equals(r6.j()) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean b(com.ironsource.mediationsdk.r r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.ironsource.mediationsdk.logger.IronLog r0 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch: java.lang.Throwable -> L74
            r0.verbose()     // Catch: java.lang.Throwable -> L74
            r1 = 1
            if (r6 == 0) goto L53
            boolean r2 = r6.o()     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L10
            goto L53
        L10:
            com.ironsource.mediationsdk.r r2 = r5.f23736d     // Catch: java.lang.Throwable -> L74
            r3 = 0
            if (r2 != 0) goto L16
            goto L54
        L16:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r2 = r6.w()     // Catch: java.lang.Throwable -> L74
            com.ironsource.mediationsdk.LoadWhileShowSupportState r4 = com.ironsource.mediationsdk.LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK     // Catch: java.lang.Throwable -> L74
            if (r2 != r4) goto L2f
            com.ironsource.mediationsdk.r r2 = r5.f23736d     // Catch: java.lang.Throwable -> L74
            java.lang.String r2 = r2.c()     // Catch: java.lang.Throwable -> L74
            java.lang.String r4 = r6.c()     // Catch: java.lang.Throwable -> L74
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L2f
            goto L53
        L2f:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r2 = r6.w()     // Catch: java.lang.Throwable -> L74
            com.ironsource.mediationsdk.LoadWhileShowSupportState r4 = com.ironsource.mediationsdk.LoadWhileShowSupportState.NONE     // Catch: java.lang.Throwable -> L74
            if (r2 == r4) goto L43
            java.util.List<java.lang.String> r2 = r5.f23737e     // Catch: java.lang.Throwable -> L74
            java.lang.String r4 = r6.j()     // Catch: java.lang.Throwable -> L74
            boolean r2 = r2.contains(r4)     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L54
        L43:
            com.ironsource.mediationsdk.r r2 = r5.f23736d     // Catch: java.lang.Throwable -> L74
            java.lang.String r2 = r2.j()     // Catch: java.lang.Throwable -> L74
            java.lang.String r4 = r6.j()     // Catch: java.lang.Throwable -> L74
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L54
        L53:
            r3 = r1
        L54:
            if (r3 == 0) goto L70
            if (r6 == 0) goto L70
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r2.<init>()     // Catch: java.lang.Throwable -> L74
            java.lang.String r6 = r6.c()     // Catch: java.lang.Throwable -> L74
            r2.append(r6)     // Catch: java.lang.Throwable -> L74
            java.lang.String r6 = " will not be added to the auction request"
            r2.append(r6)     // Catch: java.lang.Throwable -> L74
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L74
            r0.verbose(r6)     // Catch: java.lang.Throwable -> L74
        L70:
            r6 = r3 ^ 1
            monitor-exit(r5)
            return r6
        L74:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.bl.b(com.ironsource.mediationsdk.r):boolean");
    }

    public void a(String str, ImpressionData impressionData, bm bmVar) {
        if (TextUtils.isEmpty(str) || impressionData == null) {
            return;
        }
        this.f23740h.put(str, new AdInfo(impressionData, bmVar));
    }

    public void a(CopyOnWriteArrayList<com.ironsource.mediationsdk.r> copyOnWriteArrayList, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("updating new waterfall with id " + str);
        b();
        this.f23733a.put(str, copyOnWriteArrayList);
        if (!TextUtils.isEmpty(this.f23735c)) {
            if (g()) {
                ironLog.verbose("ad from previous waterfall " + this.f23735c + " is still showing - the current waterfall " + this.f23734b + " will be deleted instead");
                String str2 = this.f23734b;
                this.f23734b = this.f23735c;
                this.f23735c = str2;
            }
            this.f23739g.schedule(new a(this.f23735c), this.f23738f);
        }
        this.f23735c = this.f23734b;
        this.f23734b = str;
    }

    public boolean a() {
        return this.f23733a.size() > 5;
    }
}
