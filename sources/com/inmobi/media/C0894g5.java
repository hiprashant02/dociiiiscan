package com.inmobi.media;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
/* renamed from: com.inmobi.media.g5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0894g5 implements InterfaceC0879f5 {

    /* renamed from: a  reason: collision with root package name */
    public Ca f22484a;

    /* renamed from: b  reason: collision with root package name */
    public final C0856dc f22485b;

    public C0894g5(Context context, double d10, B6 logLevel, boolean z10, boolean z11, int i10, long j10, boolean z12) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(logLevel, "logLevel");
        if (!z11) {
            this.f22485b = new C0856dc();
        }
        if (!z10) {
            Ca logger = new Ca(context, d10, logLevel, j10, i10, z12);
            this.f22484a = logger;
            CopyOnWriteArrayList copyOnWriteArrayList = K6.f21617a;
            kotlin.jvm.internal.r.d(logger);
            kotlin.jvm.internal.r.g(logger, "logger");
            Objects.toString(logger);
            K6.f21617a.add(new WeakReference(logger));
        }
    }

    public final void a(String tag, String message) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(message, "message");
        Ca ca2 = this.f22484a;
        if (ca2 != null) {
            ca2.a(B6.f21328b, tag, message);
        }
        if (this.f22485b != null) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
        }
    }

    public final void b(String tag, String message) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(message, "message");
        Ca ca2 = this.f22484a;
        if (ca2 != null) {
            ca2.a(B6.f21329c, tag, message);
        }
        if (this.f22485b != null) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
        }
    }

    public final void c(String tag, String message) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(message, "message");
        Ca ca2 = this.f22484a;
        if (ca2 != null) {
            ca2.a(B6.f21327a, tag, message);
        }
        if (this.f22485b != null) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
        }
    }

    public final void d(String tag, String message) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(message, "message");
        Ca ca2 = this.f22484a;
        if (ca2 != null) {
            ca2.a(B6.f21330d, tag, message);
        }
        if (this.f22485b != null) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g("STATE_CHANGE: " + message, "message");
        }
    }

    public final void e(String key, String value) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(value, "value");
        Ca ca2 = this.f22484a;
        if (ca2 != null) {
            kotlin.jvm.internal.r.g(key, "key");
            kotlin.jvm.internal.r.g(value, "value");
            Objects.toString(ca2.f21368i);
            if (!ca2.f21368i.get()) {
                ca2.f21367h.put(key, value);
            }
        }
    }

    public final void a(String tag, String message, Exception error) {
        String b10;
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(message, "message");
        kotlin.jvm.internal.r.g(error, "error");
        Ca ca2 = this.f22484a;
        if (ca2 != null) {
            B6 b62 = B6.f21329c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(message);
            sb2.append("\nError: ");
            b10 = xj.f.b(error);
            sb2.append(b10);
            ca2.a(b62, tag, sb2.toString());
        }
        if (this.f22485b != null) {
            kotlin.jvm.internal.r.g(tag, "tag");
            kotlin.jvm.internal.r.g(message, "message");
            kotlin.jvm.internal.r.g(error, "error");
        }
    }

    public final void b() {
        Ca ca2 = this.f22484a;
        if (ca2 != null) {
            ca2.a();
        }
    }

    public final void a(boolean z10) {
        Ca ca2 = this.f22484a;
        if (ca2 != null) {
            Objects.toString(ca2.f21368i);
            if (!ca2.f21368i.get()) {
                ca2.f21363d = z10;
            }
        }
        if (z10) {
            return;
        }
        Ca ca3 = this.f22484a;
        if (ca3 == null || !ca3.f21365f.a()) {
            CopyOnWriteArrayList copyOnWriteArrayList = K6.f21617a;
            J6.a(this.f22484a);
            this.f22484a = null;
        }
    }

    public final void a() {
        Ca ca2 = this.f22484a;
        if (ca2 != null) {
            ca2.b();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = K6.f21617a;
        J6.a(this.f22484a);
    }
}
