package com.apm.insight.b;

import android.os.SystemClock;
import com.apm.insight.runtime.n;
import com.inmobi.commons.core.configs.TelemetryConfig;
/* compiled from: ANRThread.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b  reason: collision with root package name */
    private static long f8783b;

    /* renamed from: a  reason: collision with root package name */
    private final b f8784a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f8785c = false;

    /* renamed from: d  reason: collision with root package name */
    private final Runnable f8786d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar) {
        Runnable runnable = new Runnable() { // from class: com.apm.insight.b.c.1
            @Override // java.lang.Runnable
            public final void run() {
                if (c.this.f8785c) {
                    return;
                }
                c.this.f8784a.d();
                long unused = c.f8783b = SystemClock.uptimeMillis();
                if (com.apm.insight.runtime.j.a().b()) {
                    n.a().a(c.this.f8786d, 500L);
                } else {
                    n.a().a(c.this.f8786d, 500L);
                }
                com.apm.insight.runtime.b.a(c.f8783b);
            }
        };
        this.f8786d = runnable;
        this.f8784a = bVar;
        n.a().a(runnable, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
    }

    public static boolean c() {
        return SystemClock.uptimeMillis() - f8783b <= 15000;
    }

    public final void b() {
        this.f8785c = true;
    }

    public final void a() {
        if (this.f8785c) {
            return;
        }
        n.a().a(this.f8786d, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
    }
}
