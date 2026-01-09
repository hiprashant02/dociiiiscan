package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a0 implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f19465a;

    public /* synthetic */ a0(b0 b0Var) {
        this.f19465a = b0Var;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return b0.a(this.f19465a, task);
    }
}
