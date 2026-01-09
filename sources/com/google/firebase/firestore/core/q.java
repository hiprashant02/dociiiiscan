package com.google.firebase.firestore.core;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.util.AsyncQueue;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements xc.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f18792a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f18793b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f18794c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AsyncQueue f18795d;

    public /* synthetic */ q(x xVar, AtomicBoolean atomicBoolean, TaskCompletionSource taskCompletionSource, AsyncQueue asyncQueue) {
        this.f18792a = xVar;
        this.f18793b = atomicBoolean;
        this.f18794c = taskCompletionSource;
        this.f18795d = asyncQueue;
    }

    @Override // xc.l
    public final void a(Object obj) {
        this.f18792a.q(this.f18793b, this.f18794c, this.f18795d, (qc.j) obj);
    }
}
