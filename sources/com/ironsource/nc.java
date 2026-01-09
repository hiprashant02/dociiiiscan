package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class nc {

    /* renamed from: e  reason: collision with root package name */
    public static final int f26322e = -1;

    /* renamed from: a  reason: collision with root package name */
    private Runnable f26323a = new a();

    /* renamed from: b  reason: collision with root package name */
    private int f26324b;

    /* renamed from: c  reason: collision with root package name */
    private p f26325c;

    /* renamed from: d  reason: collision with root package name */
    private yl f26326d;

    /* loaded from: classes4.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("loaded ads are expired");
            if (nc.this.f26325c != null) {
                nc.this.f26325c.a();
            }
        }
    }

    public nc(int i10, p pVar) {
        this.f26325c = pVar;
        this.f26324b = i10;
    }

    public boolean b() {
        if (this.f26324b > 0) {
            return true;
        }
        return false;
    }

    public void a() {
        if (!b() || this.f26326d == null) {
            return;
        }
        IronLog.INTERNAL.verbose("canceling expiration timer");
        this.f26326d.e();
        this.f26326d = null;
    }

    public void a(long j10) {
        if (b()) {
            long millis = TimeUnit.MINUTES.toMillis(this.f26324b) - Math.max(j10, 0L);
            if (millis <= 0) {
                IronLog.INTERNAL.verbose("no delay - onAdExpired called");
                this.f26325c.a();
                return;
            }
            a();
            this.f26326d = new yl(millis, this.f26323a, true);
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, (int) millis);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("loaded ads will expire on: " + calendar.getTime() + " in " + String.format(Locale.getDefault(), "%.2f", Double.valueOf((millis / 1000.0d) / 60.0d)) + " minutes");
        }
    }
}
