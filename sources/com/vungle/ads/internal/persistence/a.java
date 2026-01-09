package com.vungle.ads.internal.persistence;

import java.io.Serializable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f41057a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Serializable f41058b;

    public /* synthetic */ a(b bVar, Serializable serializable) {
        this.f41057a = bVar;
        this.f41058b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.a(this.f41057a, this.f41058b);
    }
}
