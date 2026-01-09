package com.ironsource;

import androidx.lifecycle.Lifecycle;
import com.ironsource.v3;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Lifecycle.Event f23234a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v3.a f23235b;

    public /* synthetic */ a10(Lifecycle.Event event, v3.a aVar) {
        this.f23234a = event;
        this.f23235b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v3.a.a(this.f23234a, this.f23235b);
    }
}
