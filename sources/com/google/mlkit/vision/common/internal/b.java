package com.google.mlkit.vision.common.internal;

import java.util.concurrent.Callable;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MobileVisionBase f20291a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ xd.a f20292b;

    public /* synthetic */ b(MobileVisionBase mobileVisionBase, xd.a aVar) {
        this.f20291a = mobileVisionBase;
        this.f20292b = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f20291a.c(this.f20292b);
    }
}
