package com.vungle.ads.internal.executor;

import com.vungle.ads.internal.executor.i;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class h implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Callable f41008a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ jk.a f41009b;

    public /* synthetic */ h(Callable callable, jk.a aVar) {
        this.f41008a = callable;
        this.f41009b = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object m37getWrappedCallableWithFallback$lambda0;
        m37getWrappedCallableWithFallback$lambda0 = i.a.m37getWrappedCallableWithFallback$lambda0(this.f41008a, this.f41009b);
        return m37getWrappedCallableWithFallback$lambda0;
    }
}
