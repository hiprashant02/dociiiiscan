package com.ironsource;

import android.content.Context;
/* loaded from: classes4.dex */
public final class bb {

    /* renamed from: a  reason: collision with root package name */
    public static final bb f23708a = new bb();

    private bb() {
    }

    public final int a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return a(context, context.getResources().getDisplayMetrics().heightPixels);
    }

    public final int b(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return a(context, context.getResources().getDisplayMetrics().widthPixels);
    }

    private final int a(Context context, int i10) {
        int b10;
        b10 = lk.c.b(i10 / context.getResources().getDisplayMetrics().density);
        return b10;
    }
}
