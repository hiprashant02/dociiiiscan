package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzhl;
import com.google.android.gms.internal.play_billing.zzr;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class r implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    private final Object f8627a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private boolean f8628b = false;

    /* renamed from: c  reason: collision with root package name */
    private s2.c f8629c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ b f8630d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ r(b bVar, s2.c cVar, s2.n nVar) {
        this.f8630d = bVar;
        this.f8629c = cVar;
    }

    private final void d(d dVar) {
        synchronized (this.f8627a) {
            s2.c cVar = this.f8629c;
            if (cVar != null) {
                cVar.onBillingSetupFinished(dVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ java.lang.Object a() {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.r.a():java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        this.f8630d.f8466a = 0;
        this.f8630d.f8472g = null;
        d dVar = u.f8645n;
        this.f8630d.R(s.a(24, 6, dVar));
        d(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        synchronized (this.f8627a) {
            this.f8629c = null;
            this.f8628b = true;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Handler L;
        Future Q;
        d N;
        zzb.zzj("BillingClient", "Billing service connected.");
        this.f8630d.f8472g = zzr.zzu(iBinder);
        Callable callable = new Callable() { // from class: com.android.billingclient.api.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                r.this.a();
                return null;
            }
        };
        Runnable runnable = new Runnable() { // from class: com.android.billingclient.api.q
            @Override // java.lang.Runnable
            public final void run() {
                r.this.b();
            }
        };
        b bVar = this.f8630d;
        L = bVar.L();
        Q = bVar.Q(callable, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, runnable, L);
        if (Q == null) {
            b bVar2 = this.f8630d;
            N = bVar2.N();
            bVar2.R(s.a(25, 6, N));
            d(N);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        t tVar;
        zzb.zzk("BillingClient", "Billing service disconnected.");
        tVar = this.f8630d.f8471f;
        tVar.c(zzhl.zzz());
        this.f8630d.f8472g = null;
        this.f8630d.f8466a = 0;
        synchronized (this.f8627a) {
            s2.c cVar = this.f8629c;
            if (cVar != null) {
                cVar.onBillingServiceDisconnected();
            }
        }
    }
}
