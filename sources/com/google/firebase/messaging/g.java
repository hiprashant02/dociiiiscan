package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f19512a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f19513b;

    public /* synthetic */ g(i iVar, Intent intent) {
        this.f19512a = iVar;
        this.f19513b = intent;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        this.f19512a.h(this.f19513b, task);
    }
}
