package com.apm.insight.k;

import android.content.Context;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.n;
import com.apm.insight.runtime.q;
/* compiled from: LaunchScanner.java */
/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private Context f9068a;

    private h(Context context) {
        this.f9068a = context;
    }

    public static boolean a() {
        return b.a().c() || !com.apm.insight.l.a.c(com.apm.insight.e.g());
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            com.apm.insight.b.f.a(this.f9068a).a().f();
        } catch (Throwable unused) {
        }
        try {
            if (com.apm.insight.l.a.c(this.f9068a)) {
                b.a().a(com.apm.insight.l.k.b(this.f9068a));
            } else {
                NativeImpl.j();
            }
        } catch (Throwable th2) {
            try {
                com.apm.insight.a.b(th2);
                q.a().a(com.apm.insight.e.a().b(), com.apm.insight.entity.b.b());
                if (n.a().a() == null) {
                }
            } finally {
                q.a().a(com.apm.insight.e.a().b(), com.apm.insight.entity.b.b());
                if (n.a().a() != null) {
                    com.apm.insight.j.d.a(n.a().a(), this.f9068a).a();
                }
            }
        }
    }

    public static void a(Context context) {
        n.a().a(new h(context), 0L);
    }
}
