package com.ironsource;

import android.content.Context;
import com.ironsource.yr;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class x20 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f28331a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ lr f28332b;

    public /* synthetic */ x20(Context context, lr lrVar) {
        this.f28331a = context;
        this.f28332b = lrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yr.b.a(this.f28331a, this.f28332b);
    }
}
