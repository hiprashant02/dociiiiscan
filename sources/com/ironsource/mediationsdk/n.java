package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eq;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.t5;
import com.ironsource.tg;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class n {

    /* renamed from: f  reason: collision with root package name */
    private static final n f25826f = new n();

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Long> f25827a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Boolean> f25828b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private int f25829c;

    /* renamed from: d  reason: collision with root package name */
    private int f25830d;

    /* renamed from: e  reason: collision with root package name */
    private int f25831e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSource.AD_UNIT f25832a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f25833b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f25834c;

        a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError, String str) {
            this.f25832a = ad_unit;
            this.f25833b = ironSourceError;
            this.f25834c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("onAdLoadFailed - invokeCallback after delaying");
            n.this.a(this.f25832a, this.f25833b);
            n.this.f25828b.put(this.f25834c, Boolean.FALSE);
        }
    }

    private n() {
    }

    private int a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return this.f25830d;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return this.f25829c;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return this.f25831e;
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.warning("ad unit not supported - " + ad_unit);
        return 0;
    }

    public synchronized void b(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError) {
        if (b(ad_unit)) {
            return;
        }
        String ad_unit2 = ad_unit.toString();
        if (!this.f25827a.containsKey(ad_unit2)) {
            a(ad_unit, ironSourceError);
            return;
        }
        long a10 = a(ad_unit) * 1000;
        long currentTimeMillis = System.currentTimeMillis() - this.f25827a.get(ad_unit2).longValue();
        if (currentTimeMillis > a10) {
            a(ad_unit, ironSourceError);
            return;
        }
        this.f25828b.put(ad_unit2, Boolean.TRUE);
        long j10 = a10 - currentTimeMillis;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("delaying callback by " + j10);
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(ad_unit, ironSourceError, ad_unit2), j10);
    }

    public static synchronized n a() {
        n nVar;
        synchronized (n.class) {
            nVar = f25826f;
        }
        return nVar;
    }

    public synchronized boolean b(IronSource.AD_UNIT ad_unit) {
        if (this.f25828b.containsKey(ad_unit.toString())) {
            return this.f25828b.get(ad_unit.toString()).booleanValue();
        }
        return false;
    }

    public void a(IronSource.AD_UNIT ad_unit, int i10) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            this.f25830d = i10;
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            this.f25829c = i10;
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            this.f25831e = i10;
        } else {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.warning("ad unit not supported - " + ad_unit);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError) {
        this.f25827a.put(ad_unit.toString(), Long.valueOf(System.currentTimeMillis()));
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            eq.a().a(ironSourceError);
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            tg.a().a(ironSourceError);
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            t5.a().a(ironSourceError);
        } else {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.warning("ad unit not supported - " + ad_unit);
        }
    }
}
