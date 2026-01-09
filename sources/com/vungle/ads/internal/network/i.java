package com.vungle.ads.internal.network;

import okhttp3.Interceptor;
import okhttp3.Response;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class i implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f41052a;

    public /* synthetic */ i(j jVar) {
        this.f41052a = jVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        return j.a(this.f41052a, chain);
    }
}
