package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
/* loaded from: classes2.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    private static g f20728b = new g();

    /* renamed from: a  reason: collision with root package name */
    private Context f20729a;

    private g() {
    }

    public static g b() {
        return f20728b;
    }

    public Context a() {
        return this.f20729a;
    }

    public void a(Context context) {
        this.f20729a = context != null ? context.getApplicationContext() : null;
    }
}
