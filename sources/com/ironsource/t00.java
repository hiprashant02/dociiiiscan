package com.ironsource;

import com.ironsource.s7;
import com.ironsource.tf;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class t00 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s7.c f27695a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ tf.a f27696b;

    public /* synthetic */ t00(s7.c cVar, tf.a aVar) {
        this.f27695a = cVar;
        this.f27696b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7.c.a(this.f27695a, this.f27696b);
    }
}
