package com.inmobi.media;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import com.inmobi.media.C0800a1;
import com.ironsource.b9;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* renamed from: com.inmobi.media.a1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0800a1 extends AbstractC1167z3 {

    /* renamed from: b  reason: collision with root package name */
    public final Context f22219b;

    /* renamed from: c  reason: collision with root package name */
    public final long f22220c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22221d;

    /* renamed from: e  reason: collision with root package name */
    public final ActivityManager f22222e;

    /* renamed from: f  reason: collision with root package name */
    public final C0865e6 f22223f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0800a1(Context context, A3 listener, long j10, int i10) {
        super(listener);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f22219b = context;
        this.f22220c = j10;
        this.f22221d = i10;
        Object systemService = context.getSystemService("activity");
        kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        this.f22222e = (ActivityManager) systemService;
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        this.f22223f = AbstractC0850d6.a(context, "appClose");
    }

    public static final void a(C0800a1 this$0, ApplicationExitInfo applicationExitInfo) {
        int reason;
        String description;
        InputStream traceInputStream;
        boolean K;
        boolean Q;
        String sb2;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        A3 a32 = this$0.f23153a;
        reason = applicationExitInfo.getReason();
        description = applicationExitInfo.getDescription();
        traceInputStream = applicationExitInfo.getTraceInputStream();
        int i10 = this$0.f22221d;
        kotlin.jvm.internal.r.g("\"main\"", "startMarker");
        kotlin.jvm.internal.r.g("ZygoteInit.java", "endMarker");
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        if (traceInputStream != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(traceInputStream));
                int i11 = i10;
                boolean z10 = false;
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        if (i10 > 0 && !z10) {
                            sb4.append(readLine);
                            sb4.append("\n");
                            i10--;
                        }
                        int i12 = i10;
                        boolean z11 = z10;
                        K = kotlin.text.u.K(readLine, "\"main\"", false, 2, null);
                        if (K) {
                            kotlin.text.q.m(sb4);
                            z10 = true;
                        } else {
                            z10 = z11;
                        }
                        if (z10) {
                            i11--;
                            sb3.append(readLine);
                            sb3.append("\n");
                        }
                        Q = kotlin.text.x.Q(readLine, "ZygoteInit.java", false, 2, null);
                        if (Q || i11 <= 0) {
                            break;
                        }
                        i10 = i12;
                    } else {
                        break;
                    }
                }
                bufferedReader.close();
            } catch (IOException e10) {
                Log.e("CommonExt", "Error reading from input stream", e10);
            }
        }
        if (sb3.length() == 0) {
            sb2 = sb4.toString();
            kotlin.jvm.internal.r.f(sb2, "toString(...)");
        } else {
            sb2 = sb3.toString();
            kotlin.jvm.internal.r.f(sb2, "toString(...)");
        }
        a32.a(new C0815b1(description, reason, sb2));
    }

    @Override // com.inmobi.media.AbstractC1167z3
    public final void b() {
    }

    @Override // com.inmobi.media.AbstractC1167z3
    public final void a() {
        Runnable runnable = new Runnable() { // from class: af.s4
            @Override // java.lang.Runnable
            public final void run() {
                C0800a1.a(C0800a1.this);
            }
        };
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        kotlin.jvm.internal.r.g(runnable, "runnable");
        Xc.f22080a.execute(runnable);
    }

    public static final void a(final C0800a1 this$0) {
        List<Object> historicalProcessExitReasons;
        long timestamp;
        long timestamp2;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        historicalProcessExitReasons = this$0.f22222e.getHistoricalProcessExitReasons(this$0.f22219b.getPackageName(), 0, 10);
        kotlin.jvm.internal.r.f(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
        C0865e6 c0865e6 = this$0.f22223f;
        c0865e6.getClass();
        kotlin.jvm.internal.r.g("exitReasonTimestamp", b9.h.W);
        long j10 = c0865e6.f22432a.getLong("exitReasonTimestamp", 0L);
        long j11 = j10;
        for (Object obj : historicalProcessExitReasons) {
            final ApplicationExitInfo a10 = j2.g.a(obj);
            timestamp = a10.getTimestamp();
            if (timestamp > j10) {
                long j12 = this$0.f22220c;
                Runnable runnable = new Runnable() { // from class: af.t4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0800a1.a(C0800a1.this, a10);
                    }
                };
                ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
                kotlin.jvm.internal.r.g(runnable, "runnable");
                Xc.f22080a.schedule(runnable, j12, TimeUnit.MILLISECONDS);
                timestamp2 = a10.getTimestamp();
                if (timestamp2 > j11) {
                    j11 = a10.getTimestamp();
                }
            }
        }
        C0865e6.a(this$0.f22223f, "exitReasonTimestamp", j11, false, 4, (Object) null);
    }
}
