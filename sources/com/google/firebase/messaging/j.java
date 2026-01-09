package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f19540a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f19541b;

    public /* synthetic */ j(Context context, Intent intent) {
        this.f19540a = context;
        this.f19541b = intent;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return m.a(this.f19540a, this.f19541b);
    }
}
