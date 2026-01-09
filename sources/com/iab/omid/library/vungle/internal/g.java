package com.iab.omid.library.vungle.internal;

import android.content.Context;
/* loaded from: classes2.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    private static g f21127b = new g();

    /* renamed from: a  reason: collision with root package name */
    private Context f21128a;

    private g() {
    }

    public static g b() {
        return f21127b;
    }

    public Context a() {
        return this.f21128a;
    }

    public void a(Context context) {
        this.f21128a = context != null ? context.getApplicationContext() : null;
    }
}
