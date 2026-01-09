package com.google.firebase.firestore.remote;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.grpc.b;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Task f19209a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b.a f19210b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Task f19211c;

    public /* synthetic */ l(Task task, b.a aVar, Task task2) {
        this.f19209a = task;
        this.f19210b = aVar;
        this.f19211c = task2;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        m.b(this.f19209a, this.f19210b, this.f19211c, task);
    }
}
