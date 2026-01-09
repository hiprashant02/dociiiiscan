package com.inmobi.media;

import android.content.Context;
import com.ironsource.b9;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class U9 {

    /* renamed from: a  reason: collision with root package name */
    public final C0865e6 f21997a;

    public U9(Context context, String sharePrefFile) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(sharePrefFile, "sharePrefFile");
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        this.f21997a = AbstractC0850d6.a(context, sharePrefFile);
    }

    public final void a(String key, String value) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(value, "value");
        C0865e6.a(this.f21997a, key, value, false, 4, (Object) null);
    }

    public final void b(String key, String value) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(value, "value");
        C0865e6.a(this.f21997a, key, value, false, 4, (Object) null);
        a(System.currentTimeMillis() / 1000);
    }

    public final boolean c(String key) {
        kotlin.jvm.internal.r.g(key, "key");
        return this.f21997a.a(key);
    }

    public final void a(String key, boolean z10) {
        kotlin.jvm.internal.r.g(key, "key");
        C0865e6.a(this.f21997a, key, z10, false, 4, (Object) null);
    }

    public final String a(String key) {
        kotlin.jvm.internal.r.g(key, "key");
        C0865e6 c0865e6 = this.f21997a;
        c0865e6.getClass();
        kotlin.jvm.internal.r.g(key, "key");
        return c0865e6.f22432a.getString(key, null);
    }

    public final long b() {
        C0865e6 c0865e6 = this.f21997a;
        c0865e6.getClass();
        kotlin.jvm.internal.r.g("last_ts", b9.h.W);
        return c0865e6.f22432a.getLong("last_ts", 0L);
    }

    public final void a(long j10) {
        C0865e6.a(this.f21997a, "last_ts", j10, false, 4, (Object) null);
    }

    public final boolean b(String key) {
        kotlin.jvm.internal.r.g(key, "key");
        C0865e6 c0865e6 = this.f21997a;
        c0865e6.getClass();
        kotlin.jvm.internal.r.g(key, "key");
        return c0865e6.f22432a.contains(key);
    }

    public final void a() {
        this.f21997a.b();
    }
}
