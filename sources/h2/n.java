package h2;

import android.content.Context;
import kotlin.jvm.internal.r;
/* compiled from: Trackers.kt */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    private final h<Boolean> f44127a;

    /* renamed from: b  reason: collision with root package name */
    private final c f44128b;

    /* renamed from: c  reason: collision with root package name */
    private final h<f2.c> f44129c;

    /* renamed from: d  reason: collision with root package name */
    private final h<Boolean> f44130d;

    public n(Context context, k2.b taskExecutor, h<Boolean> batteryChargingTracker, c batteryNotLowTracker, h<f2.c> networkStateTracker, h<Boolean> storageNotLowTracker) {
        r.g(context, "context");
        r.g(taskExecutor, "taskExecutor");
        r.g(batteryChargingTracker, "batteryChargingTracker");
        r.g(batteryNotLowTracker, "batteryNotLowTracker");
        r.g(networkStateTracker, "networkStateTracker");
        r.g(storageNotLowTracker, "storageNotLowTracker");
        this.f44127a = batteryChargingTracker;
        this.f44128b = batteryNotLowTracker;
        this.f44129c = networkStateTracker;
        this.f44130d = storageNotLowTracker;
    }

    public final h<Boolean> a() {
        return this.f44127a;
    }

    public final c b() {
        return this.f44128b;
    }

    public final h<f2.c> c() {
        return this.f44129c;
    }

    public final h<Boolean> d() {
        return this.f44130d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ n(android.content.Context r8, k2.b r9, h2.h r10, h2.c r11, h2.h r12, h2.h r13, int r14, kotlin.jvm.internal.j r15) {
        /*
            r7 = this;
            r0 = r14 & 4
            java.lang.String r1 = "context.applicationContext"
            if (r0 == 0) goto L14
            h2.a r0 = new h2.a
            android.content.Context r3 = r8.getApplicationContext()
            kotlin.jvm.internal.r.f(r3, r1)
            r0.<init>(r3, r9)
            r3 = r0
            goto L15
        L14:
            r3 = r10
        L15:
            r0 = r14 & 8
            if (r0 == 0) goto L27
            h2.c r0 = new h2.c
            android.content.Context r4 = r8.getApplicationContext()
            kotlin.jvm.internal.r.f(r4, r1)
            r0.<init>(r4, r9)
            r4 = r0
            goto L28
        L27:
            r4 = r11
        L28:
            r0 = r14 & 16
            if (r0 == 0) goto L39
            android.content.Context r0 = r8.getApplicationContext()
            kotlin.jvm.internal.r.f(r0, r1)
            h2.h r0 = h2.k.a(r0, r9)
            r5 = r0
            goto L3a
        L39:
            r5 = r12
        L3a:
            r0 = r14 & 32
            if (r0 == 0) goto L4c
            h2.l r0 = new h2.l
            android.content.Context r6 = r8.getApplicationContext()
            kotlin.jvm.internal.r.f(r6, r1)
            r0.<init>(r6, r9)
            r6 = r0
            goto L4d
        L4c:
            r6 = r13
        L4d:
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.n.<init>(android.content.Context, k2.b, h2.h, h2.c, h2.h, h2.h, int, kotlin.jvm.internal.j):void");
    }
}
