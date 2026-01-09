package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0 implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f19586a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f19587b;

    public /* synthetic */ q0(r0 r0Var, String str) {
        this.f19586a = r0Var;
        this.f19587b = str;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return r0.a(this.f19586a, this.f19587b, task);
    }
}
