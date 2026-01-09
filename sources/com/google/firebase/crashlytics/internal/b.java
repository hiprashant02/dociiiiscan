package com.google.firebase.crashlytics.internal;

import ad.a;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements a.InterfaceC0002a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f18538a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18539b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f18540c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ StaticSessionData f18541d;

    public /* synthetic */ b(String str, String str2, long j10, StaticSessionData staticSessionData) {
        this.f18538a = str;
        this.f18539b = str2;
        this.f18540c = j10;
        this.f18541d = staticSessionData;
    }

    @Override // ad.a.InterfaceC0002a
    public final void a(ad.b bVar) {
        CrashlyticsNativeComponentDeferredProxy.lambda$prepareNativeSession$1(this.f18538a, this.f18539b, this.f18540c, this.f18541d, bVar);
    }
}
