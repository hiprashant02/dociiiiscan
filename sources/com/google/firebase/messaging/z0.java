package com.google.firebase.messaging;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class z0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f19664a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScheduledExecutorService f19665b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f19666c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ g0 f19667d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ b0 f19668e;

    public /* synthetic */ z0(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, g0 g0Var, b0 b0Var) {
        this.f19664a = context;
        this.f19665b = scheduledExecutorService;
        this.f19666c = firebaseMessaging;
        this.f19667d = g0Var;
        this.f19668e = b0Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        a1 j10;
        j10 = a1.j(this.f19664a, this.f19665b, this.f19666c, this.f19667d, this.f19668e);
        return j10;
    }
}
