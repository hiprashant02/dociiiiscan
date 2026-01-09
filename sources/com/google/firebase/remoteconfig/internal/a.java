package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f19724a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f19725b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Task f19726c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f19727d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f19728e;

    public /* synthetic */ a(b bVar, Task task, Task task2, long j10, int i10) {
        this.f19724a = bVar;
        this.f19725b = task;
        this.f19726c = task2;
        this.f19727d = j10;
        this.f19728e = i10;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return b.a(this.f19724a, this.f19725b, this.f19726c, this.f19727d, this.f19728e, task);
    }
}
