package com.iab.omid.library.inmobi.internal;

import android.content.Context;
/* loaded from: classes2.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    private static g f20857b = new g();

    /* renamed from: a  reason: collision with root package name */
    private Context f20858a;

    private g() {
    }

    public static g b() {
        return f20857b;
    }

    public Context a() {
        return this.f20858a;
    }

    public void a(Context context) {
        this.f20858a = context != null ? context.getApplicationContext() : null;
    }
}
