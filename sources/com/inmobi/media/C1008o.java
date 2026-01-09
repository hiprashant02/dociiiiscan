package com.inmobi.media;

import android.content.Context;
/* renamed from: com.inmobi.media.o  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1008o extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f22777a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0993n f22778b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1008o(Context context, C0993n c0993n) {
        super(0);
        this.f22777a = context;
        this.f22778b = c0993n;
    }

    @Override // jk.a
    public final Object invoke() {
        this.f22777a.unregisterReceiver(this.f22778b);
        return xj.e0.f54843a;
    }
}
