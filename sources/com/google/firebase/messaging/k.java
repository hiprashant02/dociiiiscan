package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f19542a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f19543b;

    public /* synthetic */ k(Context context, Intent intent) {
        this.f19542a = context;
        this.f19543b = intent;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task h10;
        h10 = m.h(this.f19542a, this.f19543b, task);
        return h10;
    }
}
