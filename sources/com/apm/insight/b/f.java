package com.apm.insight.b;

import android.content.Context;
/* compiled from: CrashANRHandler.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static volatile f f8798a;

    /* renamed from: c  reason: collision with root package name */
    private static g f8799c;

    /* renamed from: b  reason: collision with root package name */
    private final b f8800b;

    private f(Context context) {
        this.f8800b = new b(context);
        g gVar = new g();
        f8799c = gVar;
        gVar.a();
    }

    public static f a(Context context) {
        if (f8798a == null) {
            synchronized (f.class) {
                if (f8798a == null) {
                    f8798a = new f(context);
                }
            }
        }
        return f8798a;
    }

    public static g b() {
        return f8799c;
    }

    public final void c() {
        this.f8800b.a();
    }

    public final void d() {
        this.f8800b.b();
    }

    public final b a() {
        return this.f8800b;
    }
}
