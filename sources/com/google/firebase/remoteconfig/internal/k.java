package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Date;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigFetchHandler f19773a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Date f19774b;

    public /* synthetic */ k(ConfigFetchHandler configFetchHandler, Date date) {
        this.f19773a = configFetchHandler;
        this.f19774b = date;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task x10;
        x10 = this.f19773a.x(this.f19774b, task);
        return x10;
    }
}
