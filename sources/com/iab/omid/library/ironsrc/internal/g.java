package com.iab.omid.library.ironsrc.internal;

import android.content.Context;
/* loaded from: classes2.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    private static g f20992b = new g();

    /* renamed from: a  reason: collision with root package name */
    private Context f20993a;

    private g() {
    }

    public static g b() {
        return f20992b;
    }

    public Context a() {
        return this.f20993a;
    }

    public void a(Context context) {
        this.f20993a = context != null ? context.getApplicationContext() : null;
    }
}
